package net.danh.drpgcore.Manager;

import io.lumine.mythic.lib.api.item.NBTItem;
import net.Indyuce.mmoitems.ItemStats;
import net.Indyuce.mmoitems.api.item.mmoitem.LiveMMOItem;
import net.Indyuce.mmoitems.api.item.mmoitem.MMOItem;
import net.Indyuce.mmoitems.api.player.PlayerStats;
import net.Indyuce.mmoitems.stat.data.DoubleData;
import net.danh.Manager.PlayerData;
import net.danh.Manager.QPoints;
import net.danh.dcore.Utils.Chat;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.HumanEntity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Random;

import static net.danh.dcore.Utils.Items.Lore;
import static net.danh.dcore.Utils.Player.sendPlayerMessage;

public class Manager {

    public static double getRandomDouble(String amount) {
        if (amount.contains("-")) {
            return new Random().nextDouble(Double.parseDouble(amount.split("-")[0]), Double.parseDouble(amount.split("-")[1]));
        } else {
            return Double.parseDouble(amount);
        }
    }

    public static void mazeType(Player p, String name) {
        List<String> active_list = Files.getMaze().getConfig().getStringList("active");
        if (active_list.contains(name)) {
            boolean active = Files.getMaze().getConfig().getBoolean("maze." + name + ".active");
            String type = Files.getMaze().getConfig().getString("maze." + name + ".type");
            double amount = getRandomDouble(Objects.requireNonNull(Files.getMaze().getConfig().getString("maze." + name + ".amount")));
            String world_name = Files.getMaze().getConfig().getString("maze." + name + ".world");
            double x_1 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.first.x");
            double y_1 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.first.y");
            double z_1 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.first.z");
            double x_2 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.second.x");
            double y_2 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.second.y");
            double z_2 = Files.getMaze().getConfig().getDouble("maze." + name + ".location.second.z");
            if (active && type != null && world_name != null) {
                World world = Bukkit.getWorld(world_name);
                if (world != null) {
                    Location l_1 = new Location(world, x_1, y_1, z_1);
                    Location l_2 = new Location(world, x_2, y_2, z_2);
                    Location l_p = p.getLocation();
                    Region region = new Region(l_1, l_2);
                    if (region.contains(l_p)) {
                        if (type.equalsIgnoreCase("damage")) {
                            p.damage(amount);
                        }
                        if (type.equalsIgnoreCase("xp")) {
                            PlayerData.addXP(p, (int) amount);
                        }
                        if (type.equalsIgnoreCase("health")) {
                            AttributeInstance health = p.getAttribute(Attribute.GENERIC_MAX_HEALTH);
                            if (!p.isDead() && health != null) {
                                p.setHealth(Math.min(new PlayerStats(net.Indyuce.mmoitems.api.player.PlayerData.get(p)).getStat(ItemStats.MAX_HEALTH), p.getHealth() + amount));
                            }
                        }
                    }
                }
            }
        }
    }


    /**
     * @param material    Material
     * @param data        Data (For legacy version 1.12.x and below)
     * @param amount      int
     * @param glow        true/false
     * @param HideFlag    true/false
     * @param Unbreakable true/false
     * @param name        Item name
     * @param lore        Item lore
     * @return ItemStack
     */
    public static ItemStack makeItem(Material material, Short data, Integer amount, Boolean glow, Boolean HideFlag, Boolean Unbreakable, String name, List<String> lore) {
        ItemStack itemStack;
        if (data >= 0) {
            itemStack = new ItemStack(material, amount);
            ItemMeta itemMeta = itemStack.getItemMeta();
            Objects.requireNonNull(itemMeta).setDisplayName(Chat.colorize(name));
            if (lore != null) {
                itemMeta.setLore(Lore(lore));
            }
            if (glow) {
                itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
                itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            }
            if (HideFlag) {
                itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_UNBREAKABLE);
            }
            if (Unbreakable) {
                itemMeta.setUnbreakable(true);
            }
            itemStack.setItemMeta(itemMeta);
        } else {
            itemStack = new ItemStack(material, amount, data);
            ItemMeta itemMeta = itemStack.getItemMeta();
            Objects.requireNonNull(itemMeta).setDisplayName(Chat.colorize(name));
            if (lore != null) {
                itemMeta.setLore(Lore(lore));
            }
            if (glow) {
                itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
                itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            }
            if (HideFlag) {
                itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_UNBREAKABLE);
            }
            if (Unbreakable) {
                itemMeta.setUnbreakable(true);
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    /**
     * @param material    Material
     * @param data        Data (For legacy version 1.13 below), null if you use 1.13+
     * @param amount      int
     * @param glow        true/false
     * @param HideFlag    true/false
     * @param Unbreakable true/false
     * @param name        Item name
     * @param lore        Item lore
     * @return ItemStack
     */
    public static ItemStack makeItem(Material material, Short data, Integer amount, Boolean glow, Boolean HideFlag, Boolean Unbreakable, String name, String... lore) {
        ItemStack itemStack;
        if (data == null) {
            itemStack = new ItemStack(material, amount);
            ItemMeta itemMeta = itemStack.getItemMeta();
            Objects.requireNonNull(itemMeta).setDisplayName(Chat.colorize(name));
            if (lore != null) {
                List<String> l = new ArrayList<>();
                for (String lores : lore) {
                    l.add(Chat.colorize(lores));
                }
                itemMeta.setLore(Lore(l));
            }
            if (glow) {
                itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
                itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            }
            if (HideFlag) {
                itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_UNBREAKABLE);
            }
            if (Unbreakable) {
                itemMeta.setUnbreakable(true);
            }
            itemStack.setItemMeta(itemMeta);
        } else {
            itemStack = new ItemStack(material, amount, data);
            ItemMeta itemMeta = itemStack.getItemMeta();
            Objects.requireNonNull(itemMeta).setDisplayName(Chat.colorize(name));
            if (lore != null) {
                List<String> l = new ArrayList<>();
                for (String lores : lore) {
                    l.add(Chat.colorize(lores));
                }
                itemMeta.setLore(l);
            }
            if (glow) {
                itemMeta.addEnchant(Enchantment.DURABILITY, 1, true);
                itemMeta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            }
            if (HideFlag) {
                itemMeta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_UNBREAKABLE);
            }
            if (Unbreakable) {
                itemMeta.setUnbreakable(true);
            }
            itemStack.setItemMeta(itemMeta);
        }
        return itemStack;
    }

    public static boolean contains(Location loc, Location min, Location max) {
        return min.getX() <= loc.getX() && max.getX() >= loc.getX() && min.getY() <= loc.getY() && max.getY() >= loc.getY() && min.getZ() <= loc.getZ() && max.getZ() >= loc.getZ();
    }

    public static int getPlayerAmount(HumanEntity player, ItemStack item) {
        final PlayerInventory inv = player.getInventory();
        final ItemStack[] items = inv.getContents();
        int c = 0;
        for (final ItemStack is : items) {
            if (is != null) {
                if (is.isSimilar(item)) {
                    c += is.getAmount();
                }
            }
        }
        return c;
    }

    public static void removeItems(Player player, ItemStack item, long amount) {
        item = item.clone();
        final PlayerInventory inv = player.getInventory();
        final ItemStack[] items = inv.getContents();
        int c = 0;
        for (int i = 0; i < items.length; ++i) {
            final ItemStack is = items[i];
            if (is != null) {
                if (is.isSimilar(item)) {
                    if (c + is.getAmount() > amount) {
                        final long canDelete = amount - c;
                        is.setAmount((int) (is.getAmount() - canDelete));
                        items[i] = is;
                        break;
                    }
                    c += is.getAmount();
                    items[i] = null;
                }
            }
        }
        inv.setContents(items);
        player.updateInventory();
    }

    public static boolean inList(List<String> list, String args) {
        return list.contains(args);
    }

    @Deprecated
    public static void upgradeItem(Player p, Inventory inventory, ItemStack weapon, ItemStack upgradestone1, ItemStack upgradestone2, ItemStack upgradestone3, ItemStack upgradestone4, ItemStack upgradestone5, ItemStack upgradestone6, ItemStack upgradestone7, ItemStack upgradestone8, Integer cost) {

        if (QPoints.getQP(p) >= cost) {
            if (weapon != null && upgradestone1 != null && upgradestone2 != null && upgradestone3 != null && upgradestone4 != null && upgradestone5 != null && upgradestone6 != null && upgradestone7 != null && upgradestone8 != null) {
                if (weapon.getAmount() != 1 || upgradestone1.getAmount() != 1 || upgradestone2.getAmount() != 1 || upgradestone3.getAmount() != 1 || upgradestone4.getAmount() != 1 || upgradestone5.getAmount() != 1 || upgradestone6.getAmount() != 1 || upgradestone7.getAmount() != 1 || upgradestone8.getAmount() != 1) {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("max"));
                    return;
                }
                NBTItem nbtweapon = NBTItem.get(weapon);
                NBTItem nbtupgradestone1 = NBTItem.get(upgradestone1);
                NBTItem nbtupgradestone2 = NBTItem.get(upgradestone2);
                NBTItem nbtupgradestone3 = NBTItem.get(upgradestone3);
                NBTItem nbtupgradestone4 = NBTItem.get(upgradestone4);
                NBTItem nbtupgradestone5 = NBTItem.get(upgradestone5);
                NBTItem nbtupgradestone6 = NBTItem.get(upgradestone6);
                NBTItem nbtupgradestone7 = NBTItem.get(upgradestone7);
                NBTItem nbtupgradestone8 = NBTItem.get(upgradestone8);
                if (Files.getUpgrade().getConfig().getString(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".WEAPON_MATERIAL") == null) {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("can_not_upgrade"));
                    return;
                }
                if (nbtweapon.hasType() && Objects.equals(nbtweapon.getType(), Files.getUpgrade().getConfig().getString(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".WEAPON_MATERIAL"))) {
                    if (Objects.equals(nbtupgradestone1.getType(), Files.getUpgrade().getConfig().getString(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE_MATERIAL")) && Objects.equals(nbtupgradestone2.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone3.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone4.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone5.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone6.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone7.getType(), nbtupgradestone1.getType()) && Objects.equals(nbtupgradestone8.getType(), nbtupgradestone1.getType())) {
                        if (inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone1.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone2.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone3.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone4.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone5.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone6.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone7.getString("MMOITEMS_ITEM_ID")) && inList(Files.getUpgrade().getConfig().getStringList(nbtweapon.getString("MMOITEMS_ITEM_ID") + ".UPGRADE_STONE"), nbtupgradestone8.getString("MMOITEMS_ITEM_ID"))) {
                            MMOItem mmoitem = new LiveMMOItem(nbtweapon);
                            if (mmoitem.hasData(ItemStats.ATTACK_DAMAGE)) {
                                mmoitem.setData(ItemStats.ATTACK_DAMAGE, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.ATTACK_DAMAGE).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.PVP_DAMAGE)) {
                                mmoitem.setData(ItemStats.PVP_DAMAGE, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.PVE_DAMAGE).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.PVE_DAMAGE)) {
                                mmoitem.setData(ItemStats.PVE_DAMAGE, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.PVE_DAMAGE).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.WEAPON_DAMAGE)) {
                                mmoitem.setData(ItemStats.WEAPON_DAMAGE, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.PVE_DAMAGE).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.MANA_COST)) {
                                mmoitem.setData(ItemStats.MANA_COST, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.MANA_COST).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.MAX_DURABILITY)) {
                                mmoitem.setData(ItemStats.MAX_DURABILITY, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.CUSTOM_DURABILITY).toString()) + 100));
                            }
                            if (mmoitem.hasData(ItemStats.ARMOR)) {
                                mmoitem.setData(ItemStats.ARMOR, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.ARMOR).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.MAX_HEALTH)) {
                                mmoitem.setData(ItemStats.MAX_HEALTH, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.MAX_HEALTH).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.BLOCK_POWER)) {
                                mmoitem.setData(ItemStats.BLOCK_POWER, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.BLOCK_POWER).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.RESTORE_HEALTH)) {
                                mmoitem.setData(ItemStats.RESTORE_HEALTH, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.RESTORE_HEALTH).toString()) + new Random().nextDouble(5)));
                            }
                            if (mmoitem.hasData(ItemStats.RESTORE_MANA)) {
                                mmoitem.setData(ItemStats.RESTORE_MANA, new DoubleData(Double.parseDouble(mmoitem.getData(ItemStats.RESTORE_MANA).toString()) + new Random().nextDouble(5)));
                            }
                            NBTItem result = mmoitem.newBuilder().buildNBT();
                            Objects.requireNonNull(inventory.getItem(22)).setItemMeta(result.toItem().getItemMeta());
                            inventory.setItem(12, null);
                            inventory.setItem(13, null);
                            inventory.setItem(14, null);
                            inventory.setItem(21, null);
                            inventory.setItem(23, null);
                            inventory.setItem(30, null);
                            inventory.setItem(31, null);
                            inventory.setItem(32, null);
                            QPoints.removeQP(p, cost);
                        } else {
                            sendPlayerMessage(p, Files.getMessage().getConfig().getString("can_not_upgrade_with_this_stone"));
                        }
                    } else {
                        sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));
                    }
                } else {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("can_not_upgrade"));
                }
            } else {
                sendPlayerMessage(p, Files.getMessage().getConfig().getString("need_upgrade_stone"));
            }
        } else {
            sendPlayerMessage(p, Objects.requireNonNull(Files.getMessage().getConfig().getString("not_enough_cost")).replaceAll("%cost%", String.format("%,d", cost)));
        }
    }
}
