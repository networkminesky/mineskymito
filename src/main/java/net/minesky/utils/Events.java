package net.minesky.utils;

import net.minesky.mito.MitoHandler;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class Events implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        final Player player = e.getPlayer();
        final Player killer = player.getKiller();

        if(killer == null || killer.isDead())
            return;

        if(!MitoHandler.getName().equalsIgnoreCase(player.getName()))
            return;

        MitoHandler.setMito(killer.getName());
    }

}
