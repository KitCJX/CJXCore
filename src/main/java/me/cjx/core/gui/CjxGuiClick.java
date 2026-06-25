package me.cjx.core.gui;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;

public final class CjxGuiClick {
    private final CjxGui gui;
    private final InventoryClickEvent event;
    private final Player player;

    CjxGuiClick(CjxGui gui, InventoryClickEvent event, Player player) {
        this.gui = gui;
        this.event = event;
        this.player = player;
    }

    public CjxGui gui() {
        return gui;
    }

    public InventoryClickEvent event() {
        return event;
    }

    public Player player() {
        return player;
    }

    public int slot() {
        return event.getRawSlot();
    }

    public ClickType clickType() {
        return event.getClick();
    }

    public boolean isShiftClick() {
        return event.isShiftClick();
    }

    public boolean isRightClick() {
        return event.isRightClick();
    }

    public void reopen() {
        gui.open(player);
    }
}
