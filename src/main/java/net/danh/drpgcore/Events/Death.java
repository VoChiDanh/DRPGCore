package net.danh.drpgcore.Events;

import net.danh.drpgcore.DRPGCore;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Objects;

public class Death implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        if (e.getEntity().getWorld().equals(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))))) {
            Bukkit.getServer().getScheduler().runTaskLater(DRPGCore.getInstance(), () -> {
                e.getEntity().spigot().respawn();
                e.getEntity().teleport(new Location(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))), Files.getConfig().getConfig().getDouble("location.spawn.x"), Files.getConfig().getConfig().getDouble("location.spawn.y"), Files.getConfig().getConfig().getDouble("location.spawn.z")));
            }, 1L);
        }
    }

}
