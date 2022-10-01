package net.danh.drpgcore.Events;

import io.lumine.mythic.lib.api.item.NBTItem;
import net.Indyuce.mmoitems.ItemStats;
import net.Indyuce.mmoitems.api.item.mmoitem.LiveMMOItem;
import net.Indyuce.mmoitems.api.item.mmoitem.MMOItem;
import net.Indyuce.mmoitems.stat.data.DoubleData;
import net.danh.Manager.QPoints;
import net.danh.drpgcore.CustomEvents.UpgradeItemEvent;
import net.danh.drpgcore.Manager.Manager;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;
import java.util.Random;

import static net.danh.dcore.Utils.Player.sendPlayerMessage;

public class UpgradeItem implements Listener {

    @EventHandler
    public void onUpgrade(UpgradeItemEvent e) {
        Player p = e.getPlayer();
        Inventory inventory = e.getInventory();
        Integer cost = e.getCost();
        ItemStack weapon = e.getInventory().getItem(22);
        ItemStack upgradestone1 = e.getInventory().getItem(12);
        ItemStack upgradestone2 = e.getInventory().getItem(13);
        ItemStack upgradestone3 = e.getInventory().getItem(14);
        ItemStack upgradestone4 = e.getInventory().getItem(21);
        ItemStack upgradestone5 = e.getInventory().getItem(23);
        ItemStack upgradestone6 = e.getInventory().getItem(30);
        ItemStack upgradestone7 = e.getInventory().getItem(31);
        ItemStack upgradestone8 = e.getInventory().getItem(32);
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
                if (Files.getUpgrade().getConfig().contains(nbtupgradestone1.getType() + ";" + nbtupgradestone1.getString("MMOITEMS_ITEM_ID"))) {
                    if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone2.get("MMOITEMS_ITEM_ID"))) {
                        if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone3.get("MMOITEMS_ITEM_ID"))) {
                            if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone4.get("MMOITEMS_ITEM_ID"))) {
                                if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone5.get("MMOITEMS_ITEM_ID"))) {
                                    if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone6.get("MMOITEMS_ITEM_ID"))) {
                                        if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone7.get("MMOITEMS_ITEM_ID"))) {
                                            if (Objects.equals(nbtupgradestone1.get("MMOITEMS_ITEM_ID"), nbtupgradestone8.get("MMOITEMS_ITEM_ID"))) {
                                                if (Files.getUpgrade().getConfig().getStringList(nbtupgradestone1.getType() + ";" + nbtupgradestone1.getString("MMOITEMS_ITEM_ID")).contains(nbtweapon.getType() + ";" + nbtweapon.getString("MMOITEMS_ITEM_ID"))) {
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
                                                    Manager.upgradeItem(p, inventory, weapon, upgradestone1, upgradestone2, upgradestone3, upgradestone4, upgradestone5, upgradestone6, upgradestone7, upgradestone8, cost);
                                                }
                                            } else {
                                                sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                                            }
                                        } else {
                                            sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                                        }
                                    } else {
                                        sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                                    }
                                } else {
                                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                                }
                            } else {
                                sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                            }
                        } else {
                            sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                        }
                    } else {
                        sendPlayerMessage(p, Files.getMessage().getConfig().getString("not_correct_stone"));

                    }
                } else {
                    Manager.upgradeItem(p, inventory, weapon, upgradestone1, upgradestone2, upgradestone3, upgradestone4, upgradestone5, upgradestone6, upgradestone7, upgradestone8, cost);
                }
            } else {
                sendPlayerMessage(p, Files.getMessage().getConfig().getString("need_upgrade_stone"));
            }
        } else {
            sendPlayerMessage(p, Objects.requireNonNull(Files.getMessage().getConfig().getString("not_enough_cost")).replaceAll("%cost%", String.format("%,d", cost)));
        }
    }
}
