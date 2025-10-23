package net.minesky;

import net.minesky.commands.MitoCommand;
import net.minesky.hooks.PAPIHook;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class MineSkyMito extends JavaPlugin {

    public static FileConfiguration config;

    public static MineSkyMito getInstance() {
        return MineSkyMito.getPlugin(MineSkyMito.class);
    }

    @Override
    public void onEnable() {
        this.saveDefaultConfig();;

        config = this.getConfig();

        this.getCommand("mito").setExecutor(new MitoCommand());

        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new PAPIHook().register();
        }
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
