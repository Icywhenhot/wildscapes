package com.wildscapes.recipe;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.wildscapes.block.CauldronSoups;

import net.minecraft.world.item.ItemStack;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.level.Level;

public record CauldronBrewRecipe(ResourceLocation id, Ingredient base, List<Ingredient> ingredients, Optional<Ingredient> container,
        int time, ItemStack result) implements Recipe<CauldronInput> {
    public static final int MAX_INGREDIENTS = 3;

    @Override
    public ResourceLocation getId() {
        return id;
    }

    @Override
    public boolean matches(CauldronInput input, Level level) {
        return input.added().size() == ingredients.size() && leadsHere(input);
    }

    public boolean leadsHere(CauldronInput input) {
        return base.test(input.base()) && fits(input.added(), 0, new ArrayList<>(ingredients));
    }

    private static boolean fits(List<ItemStack> added, int at, List<Ingredient> left) {
        if (at == added.size()) {
            return true;
        }
        for (int i = 0; i < left.size(); i++) {
            if (left.get(i).test(added.get(at))) {
                Ingredient used = left.remove(i);
                if (fits(added, at + 1, left)) {
                    return true;
                }
                left.add(i, used);
            }
        }
        return false;
    }

    @Override
    public ItemStack assemble(CauldronInput input, RegistryAccess registries) {
        return result.copy();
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
    public RecipeSerializer<CauldronBrewRecipe> getSerializer() {
        return WildscapesRecipes.CAULDRON_BREWING_SERIALIZER.get();
    }

    @Override
    public RecipeType<CauldronBrewRecipe> getType() {
        return WildscapesRecipes.CAULDRON_BREWING.get();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return false;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        return result.copy();
    }
    public static final class Serializer implements RecipeSerializer<CauldronBrewRecipe> {
        @Override
        public CauldronBrewRecipe fromJson(ResourceLocation id, JsonObject json) {
            Ingredient base = json.has("base") ? Ingredient.fromJson(json.get("base"), false)
                    : Ingredient.of(CauldronSoups.BASE_INGREDIENT);
            var list = GsonHelper.getAsJsonArray(json, "ingredients");
            if (list.isEmpty() || list.size() > MAX_INGREDIENTS) {
                throw new JsonSyntaxException("a cauldron brew needs one to three ingredients");
            }
            List<Ingredient> ingredients = new ArrayList<>();
            list.forEach(value -> ingredients.add(Ingredient.fromJson(value, false)));
            Optional<Ingredient> container = json.has("container")
                    ? Optional.of(Ingredient.fromJson(json.get("container"), false)) : Optional.empty();
            int time = GsonHelper.getAsInt(json, "time", 600);
            if (time < 1) {
                throw new JsonSyntaxException("invalid cauldron brew time");
            }
            ItemStack result = ShapedRecipe.itemStackFromJson(GsonHelper.getAsJsonObject(json, "result"));
            return new CauldronBrewRecipe(id, base, ingredients, container, time, result);
        }

        @Override
        public CauldronBrewRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            Ingredient base = Ingredient.fromNetwork(buf);
            int count = buf.readVarInt();
            if (count < 1 || count > MAX_INGREDIENTS) {
                throw new IllegalArgumentException("invalid cauldron brew ingredients");
            }
            List<Ingredient> ingredients = new ArrayList<>(count);
            for (int i = 0; i < count; i++) {
                ingredients.add(Ingredient.fromNetwork(buf));
            }
            Optional<Ingredient> container = buf.readOptional(Ingredient::fromNetwork);
            return new CauldronBrewRecipe(id, base, ingredients, container, buf.readVarInt(), buf.readItem());
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, CauldronBrewRecipe recipe) {
            recipe.base.toNetwork(buf);
            buf.writeVarInt(recipe.ingredients.size());
            recipe.ingredients.forEach(ingredient -> ingredient.toNetwork(buf));
            buf.writeOptional(recipe.container, (out, ingredient) -> ingredient.toNetwork(out));
            buf.writeVarInt(recipe.time);
            buf.writeItem(recipe.result);
        }
    }
}
