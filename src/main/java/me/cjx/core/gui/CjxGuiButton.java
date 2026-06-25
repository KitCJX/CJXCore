package me.cjx.core.gui;

import org.bukkit.inventory.ItemStack;

final class CjxGuiButton {
    private final ItemStack item;
    private final CjxGuiAction action;

    CjxGuiButton(ItemStack item, CjxGuiAction action) {
        this.item = item.clone();
        this.action = action;
    }

    ItemStack item() {
        return item.clone();
    }

    CjxGuiAction action() {
        return action;
    }
}
