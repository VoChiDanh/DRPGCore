package net.danh.drpgcore;

import net.danh.drpgcore.CMD.w3;
import net.danh.drpgcore.Events.BreakBlock;
import net.danh.drpgcore.Events.Death;
import net.danh.drpgcore.Events.Inventory;
import net.danh.drpgcore.Events.UpgradeItem;
import net.danh.drpgcore.Manager.CooldownManager;
import net.danh.drpgcore.Resource.Files;
import net.milkbowl.vault.economy.Economy;
import net.xconfig.bukkit.XConfigBukkit;
import net.xconfig.bukkit.config.BukkitConfigurationModel;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class DRPGCore extends JavaPlugin {

    private static DRPGCore instance;
    private static Economy econ;
    private static BukkitConfigurationModel configurationManager;


    public static DRPGCore getInstance() {
        return instance;
    }

    public static Economy getEcon() {
        return econ;
    }

    public static BukkitConfigurationModel getConfigurationManager() {
        return configurationManager;
    }

    @Override
    public void onEnable() {
        instance = this;
        configurationManager = XConfigBukkit.manager(this);
        if (!setupEconomy()) {
            getLogger().severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getServer().getPluginManager().registerEvents(new BreakBlock(), this);
        getServer().getPluginManager().registerEvents(new Death(), this);
        getServer().getPluginManager().registerEvents(new Inventory(), this);
        getServer().getPluginManager().registerEvents(new UpgradeItem(), this);
        new w3();
        new net.danh.drpgcore.CMD.DRPGCore();
        DRPGCore.getConfigurationManager().build("", "maze.yml");
        DRPGCore.getConfigurationManager().build("", "config.yml");
        DRPGCore.getConfigurationManager().build("", "message.yml");
        DRPGCore.getConfigurationManager().build("", "upgrade.yml");
        DRPGCore.getConfigurationManager().build("", "gui.yml");
        /*        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, () -> Objects.requireNonNull(Files.getMaze().getConfigurationSection("maze")).getKeys(false).forEach(name -> Bukkit.getOnlinePlayers().forEach(p -> Manager.mazeType(p, name))), 20L, 20L);*/
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, () -> {
            if (!BreakBlock.locations.isEmpty()) {
                for (int i = 0; i < BreakBlock.locations.size(); i++) {
                    Location location = BreakBlock.locations.get(i);
                    int times = CooldownManager.getCooldown(location);
                    if (Math.abs(times) > 0) {
                        CooldownManager.setCooldown(location, --times);
                        if (Math.abs(times) == 0) {
                            Material block_type = BreakBlock.blocks.get(location);
                            location.getBlock().setType(block_type);
                            BreakBlock.blocks.remove(location, block_type);
                            BreakBlock.locations.remove(location);
                        }
                    } else {
                        Material block_type = BreakBlock.blocks.get(location);
                        location.getBlock().setType(block_type);
                        BreakBlock.blocks.remove(location, block_type);
                        BreakBlock.locations.remove(location);
                    }
                }
            }
        }, 10L, 10L);
    }

    @Override
    public void onDisable() {
        String world_name = Files.getConfig().getString("location.spawn.world");
        if (world_name == null) return;
        World world = Bukkit.getServer().getWorld(world_name);
        if (world == null) return;
        for (Location location : BreakBlock.locations) {
            location.getBlock().setType(BreakBlock.blocks.get(location));
        }
        BreakBlock.locations.clear();
        BreakBlock.blocks.clear();
        HandlerList.unregisterAll(this);
        DRPGCore.getConfigurationManager().save("", "maze.yml");
        DRPGCore.getConfigurationManager().save("", "config.yml");
        DRPGCore.getConfigurationManager().save("", "message.yml");
        DRPGCore.getConfigurationManager().save("", "upgrade.yml");
        DRPGCore.getConfigurationManager().save("", "gui.yml");
    }

    private boolean setupEconomy() {
        if (getServer().getPluginManager().getPlugin("Vault") == null) {
            return false;
        }
        RegisteredServiceProvider<Economy> rsp = getServer().getServicesManager().getRegistration(Economy.class);
        if (rsp == null) {
            return false;
        }
        econ = rsp.getProvider();
        return true;
    }
}
