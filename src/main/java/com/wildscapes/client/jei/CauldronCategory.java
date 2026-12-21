package com.wildscapes.client.jei;

import com.wildscapes.Wildscapes;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

final class CauldronCategory implements IRecipeCategory<CauldronPage> {
    static final RecipeType<CauldronPage> TYPE = new RecipeType<>(new ResourceLocation(Wildscapes.MODID, "cauldron"), CauldronPage.class);

    private final IGuiHelper gui;
    private final IDrawable background;
    private final IDrawable icon;

    CauldronCategory(IGuiHelper gui) {
        this.gui = gui;
        background = gui.createBlankDrawable(142, 40);
        icon = gui.createDrawableItemStack(new ItemStack(Items.CAULDRON));
    }

    @Override
    public RecipeType<CauldronPage> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("wildscapes.jei.cauldron");
    }

    @Override
    public IDrawable getBackground() {
        return background;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CauldronPage page, IFocusGroup focuses) {
        builder.addSlot(mezz.jei.api.recipe.RecipeIngredientRole.INPUT, 1, 5).setBackground(gui.getSlotDrawable(), -1, -1).addIngredients(page.base())
                .addTooltipCallback((slot, tip) -> tip.add(Component.translatable("wildscapes.jei.cauldron.base")));
        for (int i = 0; i < page.ingredients().size(); i++) {
            builder.addSlot(mezz.jei.api.recipe.RecipeIngredientRole.INPUT, 24 + i * 18, 5).setBackground(gui.getSlotDrawable(), -1, -1)
                    .addIngredients(page.ingredients().get(i));
        }
        page.container().ifPresent(vessel -> builder.addSlot(mezz.jei.api.recipe.RecipeIngredientRole.INPUT, 89, 23)
                .setBackground(gui.getSlotDrawable(), -1, -1).addIngredients(vessel)
                .addTooltipCallback((slot, tip) -> tip.add(Component.translatable("wildscapes.jei.cauldron.container"))));
        builder.addSlot(mezz.jei.api.recipe.RecipeIngredientRole.OUTPUT, 120, 12).setBackground(gui.getSlotDrawable(), -1, -1).addItemStack(page.result());
    }

    @Override
    public void draw(CauldronPage page, mezz.jei.api.gui.ingredient.IRecipeSlotsView slots, GuiGraphics graphics,
            double mouseX, double mouseY) {
        gui.getRecipeArrow().draw(graphics, 85, 4);
        graphics.drawString(Minecraft.getInstance().font,
                Component.translatable("wildscapes.jei.cauldron.time", page.time() / 20), 1, 28, 0xFF808080, false);
    }

    @Override
    public ResourceLocation getRegistryName(CauldronPage page) {
        return page.id();
    }
}
