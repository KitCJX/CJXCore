package me.cjx.core.gui;

import java.util.ArrayList;
import java.util.List;
import me.cjx.core.CjxMessages;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public final class CjxGuiItem {
    private CjxGuiItem() {
    }

    public static ItemStack item(Material material, String name, String... lore) {
        return item(material, 1, CjxMessages.itemName(name, NamedTextColor.YELLOW), lore(lore));
    }

    public static ItemStack item(Material material, Component name, Component... lore) {
        return item(material, 1, name, List.of(lore));
    }

    public static ItemStack item(Material material, int amount, String name, String... lore) {
        return item(material, amount, CjxMessages.itemName(name, NamedTextColor.YELLOW), lore(lore));
    }

    public static ItemStack named(Material material, NamedTextColor color, String name, String... lore) {
        return item(material, 1, CjxMessages.itemName(name, color), lore(lore));
    }

    public static ItemStack border() {
        return item(Material.BLUE_STAINED_GLASS_PANE, CjxMessages.itemName(" ", NamedTextColor.BLUE));
    }

    public static ItemStack back() {
        return named(Material.ARROW, NamedTextColor.YELLOW, "Go Back");
    }

    public static ItemStack nextPage() {
        return named(Material.ARROW, NamedTextColor.YELLOW, "Next Page");
    }

    public static ItemStack previousPage() {
        return named(Material.ARROW, NamedTextColor.YELLOW, "Previous Page");
    }

    public static ItemStack close() {
        return named(Material.BARRIER, NamedTextColor.RED, "Close");
    }

    public static ItemStack info(String title, String... lore) {
        return named(Material.BOOK, NamedTextColor.BLUE, title, lore);
    }

    public static ItemStack unavailable(String title, String... lore) {
        return named(Material.BARRIER, NamedTextColor.RED, title, lore);
    }

    private static ItemStack item(Material material, int amount, Component name, List<Component> lore) {
        ItemStack item = new ItemStack(material, Math.max(1, amount));
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.displayName(name);
            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            if (!lore.isEmpty()) {
                meta.lore(lore);
            }
            item.setItemMeta(meta);
        }
        return item;
    }

    private static List<Component> lore(String... lore) {
        List<Component> components = new ArrayList<>();
        for (String line : lore) {
            components.add(CjxMessages.text(line));
        }
        return components;
    }
}
