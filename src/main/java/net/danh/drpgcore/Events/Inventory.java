package net.danh.drpgcore.Events;

import net.danh.dcore.Utils.Chat;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.ItemStack;

import java.util.Objects;

import static net.danh.drpgcore.Manager.Manager.makeItem;
import static net.danh.drpgcore.Manager.Manager.upgradeItem;

public class Inventory implements Listener {

    @EventHandler
    public void onClose(InventoryCloseEvent e) {
        if (e.getPlayer() instanceof Player p) {
            if (e.getView().getTitle().equals(Chat.colorize(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TITLE"))))) {
                ItemStack weapon = e.getInventory().getItem(22);
                ItemStack upgradestone1 = e.getInventory().getItem(12);
                ItemStack upgradestone2 = e.getInventory().getItem(13);
                ItemStack upgradestone3 = e.getInventory().getItem(14);
                ItemStack upgradestone4 = e.getInventory().getItem(21);
                ItemStack upgradestone5 = e.getInventory().getItem(23);
                ItemStack upgradestone6 = e.getInventory().getItem(30);
                ItemStack upgradestone7 = e.getInventory().getItem(31);
                ItemStack upgradestone8 = e.getInventory().getItem(32);
                if (weapon != null) {
                    p.getInventory().addItem(weapon);
                }
                if (upgradestone1 != null) {
                    p.getInventory().addItem(upgradestone1);
                }
                if (upgradestone2 != null) {
                    p.getInventory().addItem(upgradestone2);
                }
                if (upgradestone3 != null) {
                    p.getInventory().addItem(upgradestone3);
                }
                if (upgradestone4 != null) {
                    p.getInventory().addItem(upgradestone4);
                }
                if (upgradestone5 != null) {
                    p.getInventory().addItem(upgradestone5);
                }
                if (upgradestone6 != null) {
                    p.getInventory().addItem(upgradestone6);
                }
                if (upgradestone7 != null) {
                    p.getInventory().addItem(upgradestone7);
                }
                if (upgradestone8 != null) {
                    p.getInventory().addItem(upgradestone8);
                }
            }
        }
    }

    @EventHandler
    public void onUpgrade(InventoryClickEvent e) {
        if (e.getWhoClicked() instanceof Player p) {
            if (e.getView().getTitle().equals(Chat.colorize(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TITLE"))))) {
                if (e.getSlot() < 0 || e.getSlot() > e.getInventory().getSize()) return;

                if (e.getCurrentItem() != null && Objects.equals(Objects.requireNonNull(e.getCurrentItem()).getType().toString(), Files.getGui().getConfig().getString("GUI.UPGRADE.DECORATE.MATERIAL"))) {
                    e.setCancelled(true);
                }
                ItemStack tutorial = makeItem(Objects.requireNonNull(Material.getMaterial(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TUTORIAL.MATERIAL")))), (short) 0, Files.getGui().getConfig().getInt("GUI.UPGRADE.TUTORIAL.AMOUNT"), true, true, true, Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TUTORIAL.DISPLAY")), Files.getGui().getConfig().getStringList("GUI.UPGRADE.TUTORIAL.LORE"));

                ItemStack button = makeItem(Objects.requireNonNull(Material.getMaterial(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.BUTTON.MATERIAL")))), (short) 0, Files.getGui().getConfig().getInt("GUI.UPGRADE.BUTTON.AMOUNT"), true, true, true, Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.BUTTON.DISPLAY")), Files.getGui().getConfig().getStringList("GUI.UPGRADE.BUTTON.LORE"));

                if (e.getCurrentItem() != null && e.getSlot() == Files.getGui().getConfig().getInt("GUI.UPGRADE.TUTORIAL.SLOT") && e.getCurrentItem().isSimilar(tutorial)) {
                    e.setCancelled(true);
                }
                if (e.getCurrentItem() != null && e.getSlot() == Files.getGui().getConfig().getInt("GUI.UPGRADE.BUTTON.SLOT") && e.getCurrentItem().isSimilar(button)) {
                    e.setCancelled(true);
                    if (e.getClick() == ClickType.LEFT) {
                        ItemStack weapon = e.getInventory().getItem(22);
                        ItemStack upgradestone1 = e.getInventory().getItem(12);
                        ItemStack upgradestone2 = e.getInventory().getItem(13);
                        ItemStack upgradestone3 = e.getInventory().getItem(14);
                        ItemStack upgradestone4 = e.getInventory().getItem(21);
                        ItemStack upgradestone5 = e.getInventory().getItem(23);
                        ItemStack upgradestone6 = e.getInventory().getItem(30);
                        ItemStack upgradestone7 = e.getInventory().getItem(31);
                        ItemStack upgradestone8 = e.getInventory().getItem(32);
                        upgradeItem(p, e.getInventory(), weapon, upgradestone1, upgradestone2, upgradestone3, upgradestone4, upgradestone5, upgradestone6, upgradestone7, upgradestone8, Files.getGui().getConfig().getInt("GUI.UPGRADE.BUTTON.COST"));
                    }
                }
            }
        }
    }
}
