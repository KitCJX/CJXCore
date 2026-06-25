package me.cjx.core;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.command.CommandSender;

public final class CjxMessages {
    private CjxMessages() {
    }

    public static void info(CommandSender sender, String pluginName, Component message) {
        sender.sendMessage(prefix(pluginName).append(message));
    }

    public static void success(CommandSender sender, String pluginName, Component message) {
        sender.sendMessage(prefix(pluginName).append(message));
    }

    public static void warning(CommandSender sender, String pluginName, Component message) {
        sender.sendMessage(prefix(pluginName).append(message));
    }

    public static Component prefix(String pluginName) {
        return Component.text(pluginName, NamedTextColor.BLUE)
                .append(Component.text("> ", NamedTextColor.DARK_GRAY));
    }

    public static Component text(String text) {
        return Component.text(text, NamedTextColor.GRAY);
    }

    public static Component white(String text) {
        return Component.text(text, NamedTextColor.WHITE);
    }

    public static Component value(String text) {
        return Component.text(text, NamedTextColor.YELLOW);
    }

    public static Component successText(String text) {
        return Component.text(text, NamedTextColor.GREEN);
    }

    public static Component warningText(String text) {
        return Component.text(text, NamedTextColor.RED);
    }

    public static Component label(String text) {
        return Component.text(text, NamedTextColor.BLUE);
    }

    public static Component itemName(String text, NamedTextColor color) {
        return Component.text(text, color).decoration(TextDecoration.ITALIC, false);
    }

    public static Component field(String label, String value) {
        return label(label).append(Component.text(": ", NamedTextColor.GRAY)).append(value(value));
    }
}
