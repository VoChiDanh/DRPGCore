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
import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.scheduler.BukkitRunnable;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Random;

import static net.danh.dcore.Utils.Player.sendPlayerMessage;
import static net.danh.dcore.Utils.Player.sendPlayerMessageType;

public class BreakBlock implements Listener {

    @EventHandler
    public void onBreak(BlockBreakEvent e) {
        Player p = e.getPlayer();
        ItemStack item = p.getInventory().getItemInMainHand();
        int power = Files.getConfig().getConfig().getInt("mine." + e.getBlock().getType() + ".power");
        int xp = Files.getConfig().getConfig().getInt("mine." + e.getBlock().getType() + ".xp");
        if (p.getWorld().equals(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))))) {
            LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(p);
            com.sk89q.worldedit.util.Location loc = new com.sk89q.worldedit.util.Location(localPlayer.getWorld(), e.getBlock().getLocation().getBlockX(), e.getBlock().getLocation().getBlockY(), e.getBlock().getLocation().getBlockZ());
            RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
            RegionQuery query = container.createQuery();
            String blocktype = e.getBlock().getType().toString();
            if (Files.getConfig().getConfig().getStringList("blocks").contains(e.getBlock().getType().toString())) {
                if (!NBTItem.get(item).hasType()) {
                    if (!p.getInventory().getItemInMainHand().getItemMeta().isUnbreakable()) {
                        ItemMeta meta = p.getInventory().getItemInMainHand().getItemMeta();
                        meta.setUnbreakable(true);
                        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE);
                        p.getInventory().getItemInMainHand().setItemMeta(meta);
                    }
                    if (Power.getPower(p) >= power) {
                        if (!query.testState(loc, localPlayer, Flags.BLOCK_BREAK) && p.getGameMode().equals(GameMode.SURVIVAL)) {
                            if (Files.getConfig().getConfig().getIntegerList("location.deny").contains(p.getLocation().getBlockY())) {
                                e.setCancelled(true);
                                return;
                            }
                            new BukkitRunnable() {
                                @Override
                                public void run() {
                                    e.getBlock().setType(Material.BEDROCK);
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
                                                PlayerData.addXP(p, xp);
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
                                            e.getBlock().setType(Material.valueOf(blocktype));
                                        }
                                    }.runTaskTimer(DRPGCore.getInstance(), 30L * 20L, 30L * 20L);
                                }
                            }.runTask(DRPGCore.getInstance());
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