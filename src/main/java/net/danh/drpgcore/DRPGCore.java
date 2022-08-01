package net.danh.drpgcore;

import net.danh.Events.BlockBreak;
import net.danh.drpgcore.CMD.w3;
import net.danh.drpgcore.Events.BreakBlock;
import net.danh.drpgcore.Events.Death;
import net.danh.drpgcore.Events.Inventory;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.java.JavaPlugin;

public final class DRPGCore extends JavaPlugin {

    private static DRPGCore instance;

    public static DRPGCore getInstance() {
        return instance;
    }

    @Override
    public void onEnable() {
        instance = this;
        getServer().getPluginManager().registerEvents(new BreakBlock(), this);
        getServer().getPluginManager().registerEvents(new Death(), this);
        getServer().getPluginManager().registerEvents(new Inventory(), this);
        new w3();
        new net.danh.drpgcore.CMD.DRPGCore();
        Files.getConfig().load();
        Files.getMessage().load();
        Files.getGui().load();
        Files.getUpgrade().load();
    }

    @Override
    public void onDisable() {
        String world_name = Files.getConfig().getConfig().getString("location.spawn.world");
        if (world_name == null) return;
        World world = Bukkit.getServer().getWorld(world_name);
        if (world == null) return;
        for (Location location : BreakBlock.locations) {
            location.getBlock().setType(BreakBlock.blocks.get(location));
        }
        BreakBlock.locations.clear();
        BreakBlock.blocks.clear();
        HandlerList.unregisterAll(this);
        Files.getConfig().save();
        Files.getMessage().save();
        Files.getGui().save();
        Files.getUpgrade().save();
    }
}
