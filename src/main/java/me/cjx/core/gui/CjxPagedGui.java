package me.cjx.core.gui;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public final class CjxPagedGui<T> {
    private static final int[] DEFAULT_CONTENT_SLOTS = {
            10, 11, 12, 13, 14, 15, 16,
            19, 20, 21, 22, 23, 24, 25,
            28, 29, 30, 31, 32, 33, 34,
            37, 38, 39, 40, 41, 42, 43
    };

    private final String title;
    private final List<T> entries;
    private final BiFunction<T, Integer, ItemStack> renderer;
    private final BiConsumer<T, CjxGuiClick> clickHandler;
    private final CjxGuiAction backAction;

    public CjxPagedGui(String title, List<T> entries, BiFunction<T, Integer, ItemStack> renderer,
                       BiConsumer<T, CjxGuiClick> clickHandler, CjxGuiAction backAction) {
        this.title = title;
        this.entries = new ArrayList<>(entries);
        this.renderer = renderer;
        this.clickHandler = clickHandler;
        this.backAction = backAction;
    }

    public void open(Player player) {
        open(player, 0);
    }

    public void open(Player player, int page) {
        int maxPage = Math.max(0, (entries.size() - 1) / DEFAULT_CONTENT_SLOTS.length);
        int currentPage = Math.max(0, Math.min(page, maxPage));
        CjxGui gui = CjxGui.create(title, 6).border();
        int start = currentPage * DEFAULT_CONTENT_SLOTS.length;
        int end = Math.min(entries.size(), start + DEFAULT_CONTENT_SLOTS.length);
        for (int index = start; index < end; index++) {
            T entry = entries.get(index);
            int slot = DEFAULT_CONTENT_SLOTS[index - start];
            gui.button(slot, renderer.apply(entry, index), click -> clickHandler.accept(entry, click));
        }
        if (entries.isEmpty()) {
            gui.item(22, CjxGuiItem.unavailable("No Entries", "There is nothing to show here."));
        }
        if (currentPage > 0) {
            gui.button(45, CjxGuiItem.previousPage(), click -> open(player, currentPage - 1));
        }
        if (currentPage < maxPage) {
            gui.button(53, CjxGuiItem.nextPage(), click -> open(player, currentPage + 1));
        }
        gui.item(49, CjxGuiItem.item(Material.PAPER, "Page " + (currentPage + 1) + " / " + (maxPage + 1)));
        if (backAction == null) {
            gui.closeButton(48);
        } else {
            gui.backButton(48, backAction);
        }
        gui.open(player);
    }
}
