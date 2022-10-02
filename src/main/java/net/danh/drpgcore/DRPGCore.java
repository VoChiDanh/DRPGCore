package net.danh.drpgcore;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import net.danh.drpgcore.CMD.w3;
import net.danh.drpgcore.Events.BreakBlock;
import net.danh.drpgcore.Events.Death;
import net.danh.drpgcore.Events.Inventory;
import net.danh.drpgcore.Events.UpgradeItem;
import net.danh.drpgcore.Manager.CooldownManager;
import net.danh.drpgcore.Manager.LabyModProtocol;
import net.danh.drpgcore.Manager.Manager;
import net.danh.drpgcore.Resource.Files;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.HandlerList;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.util.Objects;

public final class DRPGCore extends JavaPlugin {

    private static DRPGCore instance;
    private static Economy econ;

    public static DRPGCore getInstance() {
        return instance;
    }

    public static Economy getEcon() {
        return econ;
    }

    @Override
    public void onEnable() {
        instance = this;
        if (!setupEconomy()) {
            getLogger().severe(String.format("[%s] - Disabled due to no Vault dependency found!", getDescription().getName()));
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        getServer().getMessenger().registerIncomingPluginChannel(this, "labymod3:main", this::onPluginMessageReceived);
        getServer().getPluginManager().registerEvents(new BreakBlock(), this);
        getServer().getPluginManager().registerEvents(new Death(), this);
        getServer().getPluginManager().registerEvents(new Inventory(), this);
        getServer().getPluginManager().registerEvents(new UpgradeItem(), this);
        new w3();
        new net.danh.drpgcore.CMD.DRPGCore();
        Files.getConfig().load();
        Files.getMessage().load();
        Files.getGui().load();
        Files.getUpgrade().load();
        Files.getMaze().load();
        Bukkit.getScheduler().scheduleSyncRepeatingTask(this, () -> Objects.requireNonNull(Files.getMaze().getConfig().getConfigurationSection("maze")).getKeys(false).forEach(name -> Bukkit.getOnlinePlayers().forEach(p -> Manager.mazeType(p, name))), 20L, 20L);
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
        Files.getMaze().save();
    }

    public void onPluginMessageReceived(String channel, Player player, byte[] message) {
        if (!channel.equals("labymod3:main")) {
            return;
        }

        DataInputStream in = new DataInputStream(new ByteArrayInputStream(message));

        ByteBuf buf = Unpooled.wrappedBuffer(message);
        String key = LabyModProtocol.readString(buf, Short.MAX_VALUE);
        String json = LabyModProtocol.readString(buf, Short.MAX_VALUE);

        // LabyMod user joins the server
        if (key.equals("INFO")) {
            Bukkit.getScheduler().scheduleSyncRepeatingTask(this, () -> Bukkit.getOnlinePlayers().forEach(p -> new net.danh.drpgcore.Manager.Economy().update(p)), 1L, 1L);
        }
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
