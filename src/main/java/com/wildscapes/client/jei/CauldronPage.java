package com.wildscapes.client.jei;

import java.util.List;
import java.util.Optional;

import com.wildscapes.block.CauldronSoups;
import com.wildscapes.block.entity.CauldronBlockEntity;
import com.wildscapes.recipe.CauldronBrewRecipe;
import com.wildscapes.recipe.SoupIngredientRecipe;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

record CauldronPage(ResourceLocation id, Ingredient base, List<Ingredient> ingredients, Optional<Ingredient> container,
        int time, ItemStack result) {
    static CauldronPage brew(CauldronBrewRecipe brew) {
        return new CauldronPage(brew.getId(), brew.base(), brew.ingredients(), brew.container(),
                brew.time(), brew.result().copy());
    }

    static CauldronPage soup(SoupIngredientRecipe soup) {
        return new CauldronPage(soup.getId(), Ingredient.of(CauldronSoups.BASE_INGREDIENT),
                List.of(soup.ingredient()), Optional.of(Ingredient.of(Items.BOWL)), CauldronBlockEntity.MIX_DURATION,
                soup.soup());
    }
}
