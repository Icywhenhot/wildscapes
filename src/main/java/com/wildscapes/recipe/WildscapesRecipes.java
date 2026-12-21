package com.wildscapes.recipe;

import java.util.List;

import com.wildscapes.Wildscapes;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.core.registries.Registries;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraft.world.Container;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;

public final class WildscapesRecipes {
    private WildscapesRecipes() {}

    private static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, Wildscapes.MODID);
    private static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, Wildscapes.MODID);

    public static final RegistryObject<RecipeType<SoupIngredientRecipe>> SOUP_INGREDIENT =
            TYPES.register("soup_ingredient", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "wildscapes:soup_ingredient";
                }
            });

    public static final RegistryObject<RecipeType<CauldronBrewRecipe>> CAULDRON_BREWING =
            TYPES.register("cauldron_brewing", () -> new RecipeType<>() {
                @Override
                public String toString() {
                    return "wildscapes:cauldron_brewing";
                }
            });

    public static final RegistryObject<RecipeSerializer<SoupIngredientRecipe>> SOUP_INGREDIENT_SERIALIZER =
            SERIALIZERS.register("soup_ingredient", SoupIngredientRecipe.Serializer::new);
    public static final RegistryObject<RecipeSerializer<CauldronBrewRecipe>> CAULDRON_BREWING_SERIALIZER =
            SERIALIZERS.register("cauldron_brewing", CauldronBrewRecipe.Serializer::new);

    public static void register(IEventBus bus) {
        TYPES.register(bus);
        SERIALIZERS.register(bus);
    }

    public static <I extends Container, T extends Recipe<I>> List<T> byType(Level level, RecipeType<T> type) {
        return level == null ? List.of() : level.getRecipeManager().getAllRecipesFor(type);
    }
}
