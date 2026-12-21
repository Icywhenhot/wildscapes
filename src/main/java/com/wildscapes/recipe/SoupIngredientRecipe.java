package com.wildscapes.recipe;

import java.util.List;

import com.wildscapes.item.SoupContents;
import com.wildscapes.item.WildscapesItems;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.ItemStack;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.level.Level;

public record SoupIngredientRecipe(ResourceLocation id, Ingredient ingredient, MobEffect effect, int duration, int maxLevel)
        implements Recipe<SimpleContainer> {
    public MobEffectInstance instance(int amplifier) {
        return new MobEffectInstance(effect, effect.isInstantenous() ? 1 : duration,
                Math.min(amplifier, maxLevel - 1));
    }

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public boolean matches(SimpleContainer input, Level level) {
        return ingredient.test(input.getItem(0));
    }

    @Override
    public ItemStack assemble(SimpleContainer input, RegistryAccess registries) {
        return soup();
    }

    public ItemStack soup() {
        ItemStack soup = new ItemStack(WildscapesItems.MAGIC_SOUP.get());
        new SoupContents(List.of(instance(0))).write(soup);
        return soup;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public String getGroup() {
        return "";
    }

    @Override
    public RecipeSerializer<SoupIngredientRecipe> getSerializer() {
        return WildscapesRecipes.SOUP_INGREDIENT_SERIALIZER.get();
    }

    @Override
    public RecipeType<SoupIngredientRecipe> getType() {
        return WildscapesRecipes.SOUP_INGREDIENT.get();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        return soup();
    }
    public static final class Serializer implements RecipeSerializer<SoupIngredientRecipe> {
        @Override
        public SoupIngredientRecipe fromJson(ResourceLocation id, JsonObject json) {
            Ingredient ingredient = Ingredient.fromJson(json.get("ingredient"), false);
            ResourceLocation effectId = new ResourceLocation(GsonHelper.getAsString(json, "effect"));
            MobEffect effect = BuiltInRegistries.MOB_EFFECT.getOptional(effectId)
                    .orElseThrow(() -> new JsonSyntaxException("unknown soup effect " + effectId));
            int duration = GsonHelper.getAsInt(json, "duration", 300);
            int maxLevel = GsonHelper.getAsInt(json, "max_level", 1);
            if (duration < 1 || maxLevel < 1 || maxLevel > 256) {
                throw new JsonSyntaxException("invalid soup effect duration or level");
            }
            return new SoupIngredientRecipe(id, ingredient, effect, duration, maxLevel);
        }

        @Override
        public SoupIngredientRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            Ingredient ingredient = Ingredient.fromNetwork(buf);
            MobEffect effect = buf.readById(BuiltInRegistries.MOB_EFFECT);
            return new SoupIngredientRecipe(id, ingredient, effect, buf.readVarInt(), buf.readVarInt());
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, SoupIngredientRecipe recipe) {
            recipe.ingredient.toNetwork(buf);
            buf.writeId(BuiltInRegistries.MOB_EFFECT, recipe.effect);
            buf.writeVarInt(recipe.duration);
            buf.writeVarInt(recipe.maxLevel);
        }
    }
}
