package me.cjx.core.gui;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class CjxGuiHolder implements InventoryHolder {
    private final CjxGui gui;
    private Inventory inventory;

    CjxGuiHolder(CjxGui gui) {
        this.gui = gui;
    }

    CjxGui gui() {
        return gui;
    }

    void inventory(Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
