package net.minesky.commands;

import net.minesky.utils.Utils;
import net.minesky.mito.MitoHandler;
import org.bukkit.Sound;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabExecutor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class MitoCommand implements TabExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender s,
                             @NotNull Command cmd, @NotNull String label, @NotNull String @NotNull [] args) {
        if(s instanceof Player p)
            p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_WORK_CARTOGRAPHER, 0.6f, 1);

        if(args.length == 0
        || !s.hasPermission("mineskymito.set")) {
            s.sendMessage(Utils.c("&dO mito atual é &l"+ MitoHandler.getName()));
            s.sendMessage(Utils.c("&dPosição defendida desde &l"+MitoHandler.formatSinceTime()));
            return true;
        }

        if(args[0].equalsIgnoreCase("set")) {
            if(args.length == 1) {
                s.sendMessage(Utils.c("&cVocê deve indicar o nome de um jogador para setá-lo como mito."));
                return true;
            }

            // nullable player, notnull name only
            MitoHandler.setMito(args[1]);

            return true;
        }

        return false;
    }


    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender s, @NotNull Command cmd,
                                                @NotNull String label, @NotNull String @NotNull [] args) {
        if(args.length <= 1 && s.hasPermission("mineskymito.set")) {
            return List.of("set");
        }

        return null;
    }
}
