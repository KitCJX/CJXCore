package me.cjx.core;

import me.cjx.core.gui.CjxGuiListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class CjxCorePlugin extends JavaPlugin {
    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(new CjxGuiListener(), this);
        getLogger().info("CJXCore enabled.");
    }
}
