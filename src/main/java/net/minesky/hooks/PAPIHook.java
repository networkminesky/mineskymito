package net.minesky.hooks;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import net.minesky.MineSkyMito;
import net.minesky.mito.MitoHandler;
import net.minesky.utils.Utils;
import org.bukkit.OfflinePlayer;
import org.jetbrains.annotations.NotNull;

public class PAPIHook extends PlaceholderExpansion {

    @Override
    @NotNull
    public String getAuthor() {
        return "Drawn"; //
    }

    @Override
    @NotNull
    public String getIdentifier() {
        return "mineskymito"; //
    }

    @Override
    @NotNull
    public String getVersion() {
        return MineSkyMito.getInstance().getPluginMeta().getVersion();
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        return switch(params) {
            case "name": yield MitoHandler.getName();
            case "uuid": yield MitoHandler.getUUID();

            case "tag": {
                yield (MitoHandler.getName().equalsIgnoreCase(player.getName()) ? Utils.c("&5&l⭐ ") : "" );
            }

            case "time_long": yield String.valueOf(MitoHandler.getTime());
            case "time_formatted": yield MitoHandler.formatSinceTime();

            default: yield "";
        };
    }
}
