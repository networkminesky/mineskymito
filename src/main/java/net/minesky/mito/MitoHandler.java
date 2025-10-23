package net.minesky.mito;

import net.minesky.MineSkyMito;
import net.minesky.utils.Utils;
import org.bukkit.Bukkit;
import org.bukkit.Location;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public class MitoHandler {

    public static final ZoneId ZONE_ID = ZoneId.of("America/Sao_Paulo");

    public static String getName() {
        return MineSkyMito.config.getString("mito.name", "Desconhecido");
    }

    public static String getUUID() {
        return MineSkyMito.config.getString("mito.uuid", "");
    }

    public static long getTime() {
        return MineSkyMito.config.getLong("mito.time", 0L);
    }

    public static String formatSinceTime() {
        final long time = getTime();

        LocalDateTime date = Instant.ofEpochMilli(time)
                .atZone(ZONE_ID)
                .toLocalDateTime();

        return date.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    public static void setMito(final String mitoName) {
        final String uuid = String.valueOf(Bukkit.getPlayer(mitoName) == null ? UUID.randomUUID()
                : Bukkit.getPlayer(mitoName).getUniqueId());

        MineSkyMito.config.set("mito.uuid", uuid);
        MineSkyMito.config.set("mito.name", mitoName);
        MineSkyMito.config.set("mito.time", Instant.now().toEpochMilli());

        MineSkyMito.getInstance().saveConfig();

        announceNewMito(mitoName);
    }

    public static void announceNewMito() {
        announceNewMito(getName());
    }

    public static void announceNewMito(final String name) {
        if(Bukkit.getPlayer(name) != null) {
            final Location location = Bukkit.getPlayer(name).getLocation();
            location.getWorld().strikeLightningEffect(location);
        }

        Bukkit.broadcastMessage(" ");
        Bukkit.broadcastMessage(Utils.c("&5&lNOVO MITO NO SERVIDOR!"));
        Bukkit.broadcastMessage(Utils.c("&dO antigo mito foi derrotado, o novo Mito é o jogador &l"+name));
        Bukkit.broadcastMessage(" ");
    }
}
