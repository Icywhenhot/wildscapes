package com.wildscapes.client.jei;

import java.util.List;
import java.util.stream.Stream;

import com.wildscapes.Wildscapes;
import com.wildscapes.item.WildscapesItems;
import com.wildscapes.recipe.WildscapesRecipes;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import net.minecraft.client.Minecraft;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;

@JeiPlugin
public final class WildscapesJeiPlugin implements IModPlugin {
    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(Wildscapes.MODID, "jei");
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new CauldronCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        var level = Minecraft.getInstance().level;
        List<CauldronPage> pages = Stream.concat(
                WildscapesRecipes.byType(level, WildscapesRecipes.CAULDRON_BREWING.get()).stream().map(CauldronPage::brew),
                WildscapesRecipes.byType(level, WildscapesRecipes.SOUP_INGREDIENT.get()).stream().map(CauldronPage::soup)).toList();
        registration.addRecipes(CauldronCategory.TYPE, pages);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new net.minecraft.world.item.ItemStack(Items.CAULDRON), CauldronCategory.TYPE);
        registration.addRecipeCatalyst(new net.minecraft.world.item.ItemStack(WildscapesItems.LADLE.get()), CauldronCategory.TYPE);
    }
}
