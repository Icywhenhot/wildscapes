package com.wildscapes.recipe;

import java.util.List;

import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;

public final class CauldronInput extends SimpleContainer {
    private final ItemStack base;
    private final List<ItemStack> added;

    public CauldronInput(ItemStack base, List<ItemStack> added) {
        super(added.size() + 1);
        this.base = base;
        this.added = added;
        setItem(0, base);
        for (int i = 0; i < added.size(); i++) {
            setItem(i + 1, added.get(i));
        }
    }

    public ItemStack base() {
        return base;
    }

    public List<ItemStack> added() {
        return added;
    }
}
