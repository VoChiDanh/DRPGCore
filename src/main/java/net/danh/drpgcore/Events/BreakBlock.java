package net.danh.drpgcore.Events;

import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import io.lumine.mythic.api.exceptions.InvalidMobTypeException;
import io.lumine.mythic.bukkit.MythicBukkit;
import io.lumine.mythic.lib.api.item.NBTItem;
import net.Indyuce.mmoitems.MMOItems;
import net.Indyuce.mmoitems.api.item.mmoitem.MMOItem;
import net.danh.Manager.PlayerData;
import net.danh.Manager.Power;
import net.danh.dcore.Random.RString;
import net.danh.drpgcore.DRPGCore;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.math.BigDecimal;
import java.util.*;

import static net.danh.dcore.Utils.Player.sendPlayerMessage;
import static net.danh.dcore.Utils.Player.sendPlayerMessageType;

public class BreakBlock implements Listener {

    public static final HashMap<Location, Material> blocks = new HashMap<>();
    public static final List<Location> locations = new ArrayList<>();

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        int power = Files.getConfig().getConfig().getInt("mine." + e.getBlock().getType() + ".power");
        int xp = Files.getConfig().getConfig().getInt("mine." + e.getBlock().getType() + ".xp");
        String world = Files.getConfig().getConfig().getString("location.spawn.world");
        if (world == null) return;
        World w3 = Bukkit.getWorld(world);
        if (w3 == null) return;
        if (p.getWorld().equals(w3)) {
            LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(p);
            com.sk89q.worldedit.util.Location loc = new com.sk89q.worldedit.util.Location(localPlayer.getWorld(), e.getBlock().getLocation().getBlockX(), e.getBlock().getLocation().getBlockY(), e.getBlock().getLocation().getBlockZ());
            RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            RegionQuery query = container.createQuery();
            String blocktype = e.getBlock().getType().toString();
            Material block_type = e.getBlock().getType();
            Location location = e.getBlock().getLocation();
            if (Files.getConfig().getConfig().getStringList("blocks").contains(e.getBlock().getType().toString())) {
                if (p.getInventory().getItemInMainHand().getType() != Material.AIR) {
                    if (!NBTItem.get(p.getInventory().getItemInMainHand()).hasType()) {
                        if (!p.getInventory().getItemInMainHand().hasItemMeta()) {
                            ItemMeta meta = p.getInventory().getItemInMainHand().getItemMeta();
                            meta.setUnbreakable(true);
                            meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE);
                            p.getInventory().getItemInMainHand().setItemMeta(meta);
                        }
                    }
                    if (Power.getPower(p) >= power) {
                        if (!query.testState(loc, localPlayer, Flags.BLOCK_BREAK) && p.getGameMode().equals(GameMode.SURVIVAL)) {
                            if (Files.getConfig().getConfig().getIntegerList("location.deny").contains(p.getLocation().getBlockY())) {
                                e.setCancelled(true);
                                return;
                            }
                            String mmo_type = RString.getRandomString(Files.getConfig().getConfig().getStringList("mine." + blocktype + ".drop.type"));
                            String mob_type = RString.getRandomString(Files.getConfig().getConfig().getStringList("mine." + blocktype + ".mob"));
                            String[] mmo_split = mmo_type.split(";");
                            String[] mob_split = mob_type.split(";");
                            String type = mmo_split[0];
                            String mob = mob_split[0];
                            int config_chance = BigDecimal.valueOf(Long.parseLong(mmo_split[1])).intValue();
                            int mob_chance = BigDecimal.valueOf(Long.parseLong(mob_split[1])).intValue();
                            int system_chance = new Random().nextInt(100);
                            if (system_chance < config_chance) {
                                MMOItem mmoitem = MMOItems.plugin.getMMOItem(MMOItems.plugin.getTypes().get(Files.getConfig().getConfig().getString("mine." + blocktype + ".drop.id")), type);
                                if (mmoitem != null) {
                                    ItemStack item = mmoitem.newBuilder().build();
                                    if (item != null) {
                                        sendPlayerMessageType(p, null, Objects.requireNonNull(Files.getMessage().getConfig().getString("mining"))
                                                .replaceAll("#item#", item.getItemMeta().getDisplayName()));
                                        p.getInventory().addItem(item);
                                        e.setDropItems(false);
                                        e.setCancelled(true);
                                        blocks.put(location, block_type);
                                        locations.add(location);
                                        e.getBlock().setType(Material.BEDROCK);
                                        if (xp > 0) {
                                            PlayerData.addXP(p, new Random().nextInt(xp * 2));
                                        }
                                        if (system_chance < mob_chance) {
                                            try {
                                                MythicBukkit.inst().getAPIHelper().spawnMythicMob(mob, e.getBlock().getLocation());
                                            } catch (InvalidMobTypeException ex) {
                                                throw new RuntimeException(ex);
                                            }
                                        }
                                    }
                                }
                            }
                            new BukkitRunnable() {
                                @Override
                                public void run() {
                                    e.getBlock().setType(block_type);
                                    blocks.remove(location, block_type);
                                    locations.remove(location);
                                }
                            }.runTaskTimer(DRPGCore.getInstance(), 120L, 120L);
                        }
                    } else {
                        sendPlayerMessage(p, Objects.requireNonNull(Files.getMessage().getConfig().getString("need_power"))
                                .replaceAll("#power#", String.valueOf(power)));
                    }
                } else {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("pickaxe"));
                    e.setCancelled(true);
                }
            }
        }
    }
}