package com.wildscapes.block;

import java.util.List;
import java.util.Optional;

import com.wildscapes.recipe.CauldronBrewRecipe;
import com.wildscapes.recipe.CauldronInput;
import com.wildscapes.recipe.SoupIngredientRecipe;
import com.wildscapes.recipe.WildscapesRecipes;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.level.Level;

public final class CauldronSoups {
    private CauldronSoups() {}

    public static final Item BASE_INGREDIENT = Items.NETHER_WART;

    public static final int MAX_EFFECTS = 3;

    public static Optional<SoupIngredientRecipe> soupFor(Level level, ItemStack stack) {
        return WildscapesRecipes.byType(level, WildscapesRecipes.SOUP_INGREDIENT.get()).stream()
                .filter(soup -> soup.matches(new SimpleContainer(stack), level)).findFirst();
    }

    public static Optional<CauldronBrewRecipe> brewFor(Level level, CauldronInput input) {
        return WildscapesRecipes.byType(level, WildscapesRecipes.CAULDRON_BREWING.get()).stream()
                .filter(brew -> brew.matches(input, level)).findFirst();
    }

    public static Optional<CauldronBrewRecipe> brewStartingWith(Level level, CauldronInput input) {
        return WildscapesRecipes.byType(level, WildscapesRecipes.CAULDRON_BREWING.get()).stream()
                .filter(brew -> brew.leadsHere(input)).findFirst();
    }

    public static boolean isBase(Level level, ItemStack stack) {
        return stack.is(BASE_INGREDIENT) || WildscapesRecipes.byType(level, WildscapesRecipes.CAULDRON_BREWING.get())
                .stream().anyMatch(brew -> brew.base().test(stack));
    }

    public static boolean isIngredient(Level level, ItemStack stack) {
        return soupFor(level, stack).isPresent()
                || WildscapesRecipes.byType(level, WildscapesRecipes.CAULDRON_BREWING.get()).stream()
                        .anyMatch(brew -> brew.ingredients().stream().anyMatch(i -> i.test(stack)));
    }

    public static int maxAmplifier(Level level, MobEffect effect) {
        return WildscapesRecipes.byType(level, WildscapesRecipes.SOUP_INGREDIENT.get()).stream()
                .filter(soup -> soup.effect().equals(effect))
                .mapToInt(soup -> soup.maxLevel() - 1).max().orElse(0);
    }

    public static int colorOf(List<MobEffectInstance> effects) {
        if (effects.isEmpty()) {
            return 0x8B5A2B;
        }
        int r = 0;
        int g = 0;
        int b = 0;
        int total = 0;
        for (MobEffectInstance effect : effects) {
            int color = effect.getEffect().getColor();
            int amplifier = effect.getAmplifier() + 1;
            r += ((color >> 16) & 0xFF) * amplifier;
            g += ((color >> 8) & 0xFF) * amplifier;
            b += (color & 0xFF) * amplifier;
            total += amplifier;
        }
        if (total == 0) {
            return 0x8B5A2B;
        }
        return ((r / total) << 16) | ((g / total) << 8) | (b / total);
    }
}
