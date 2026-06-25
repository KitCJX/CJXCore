package me.cjx.core.gui;

import java.util.HashMap;
import java.util.Map;
import me.cjx.core.CjxMessages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public final class CjxGui {
    private final Inventory inventory;
    private final Map<Integer, CjxGuiButton> buttons = new HashMap<>();

    private CjxGui(Component title, int rows) {
        int normalizedRows = Math.max(1, Math.min(6, rows));
        CjxGuiHolder holder = new CjxGuiHolder(this);
        this.inventory = Bukkit.createInventory(holder, normalizedRows * 9, title);
        holder.inventory(inventory);
    }

    public static CjxGui create(String title, int rows) {
        return create(CjxMessages.itemName(title, NamedTextColor.BLUE), rows);
    }

    public static CjxGui create(Component title, int rows) {
        return new CjxGui(title, rows);
    }

    public CjxGui item(int slot, ItemStack item) {
        if (!isValidSlot(slot)) {
            return this;
        }
        inventory.setItem(slot, item);
        buttons.remove(slot);
        return this;
    }

    public CjxGui button(int slot, ItemStack item, CjxGuiAction action) {
        if (!isValidSlot(slot)) {
            return this;
        }
        buttons.put(slot, new CjxGuiButton(item, action));
        inventory.setItem(slot, item);
        return this;
    }

    public CjxGui backButton(int slot, CjxGuiAction action) {
        return button(slot, CjxGuiItem.back(), action);
    }

    public CjxGui closeButton(int slot) {
        return button(slot, CjxGuiItem.close(), click -> click.player().closeInventory());
    }

    public CjxGui border() {
        ItemStack border = CjxGuiItem.border();
        int size = inventory.getSize();
        int rows = size / 9;
        for (int slot = 0; slot < size; slot++) {
            int row = slot / 9;
            int column = slot % 9;
            if (row == 0 || row == rows - 1 || column == 0 || column == 8) {
                item(slot, border);
            }
        }
        return this;
    }

    public void open(Player player) {
        player.openInventory(inventory);
    }

    Inventory inventory() {
        return inventory;
    }

    void click(CjxGuiClick click) {
        CjxGuiButton button = buttons.get(click.slot());
        if (button != null && button.action() != null) {
            button.action().click(click);
        }
    }

    private boolean isValidSlot(int slot) {
        return slot >= 0 && slot < inventory.getSize();
    }
}
