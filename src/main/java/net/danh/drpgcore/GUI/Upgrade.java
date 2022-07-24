package net.danh.drpgcore.GUI;

import net.danh.dcore.Utils.Chat;
import net.danh.drpgcore.Resource.Files;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.List;
import java.util.Objects;

import static net.danh.dcore.Utils.Items.makeItem;

public class Upgrade {

    public static Inventory UpgradeGui() {
        Inventory upgrade = Bukkit.createInventory(null, 45, Chat.colorize(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TITLE"))));
        ItemStack decorate = makeItem(Objects.requireNonNull(Material.getMaterial(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.DECORATE.MATERIAL")))), (short) 0, Files.getGui().getConfig().getInt("GUI.UPGRADE.DECORATE.AMOUNT"), false, true, true, Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.DECORATE.DISPLAY")));
        ItemStack tutorial = makeItem(Objects.requireNonNull(Material.getMaterial(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TUTORIAL.MATERIAL")))), (short) 0, Files.getGui().getConfig().getInt("GUI.UPGRADE.TUTORIAL.AMOUNT"), true, true, true, Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.TUTORIAL.DISPLAY")), Files.getGui().getConfig().getStringList("GUI.UPGRADE.TUTORIAL.LORE"));
        ItemStack button = makeItem(Objects.requireNonNull(Material.getMaterial(Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.BUTTON.MATERIAL")))), (short) 0, Files.getGui().getConfig().getInt("GUI.UPGRADE.BUTTON.AMOUNT"), true, true, true, Objects.requireNonNull(Files.getGui().getConfig().getString("GUI.UPGRADE.BUTTON.DISPLAY")), Files.getGui().getConfig().getStringList("GUI.UPGRADE.BUTTON.LORE"));
        upgrade.setItem(Files.getGui().getConfig().getInt("GUI.UPGRADE.BUTTON.SLOT"), button);
        upgrade.setItem(Files.getGui().getConfig().getInt("GUI.UPGRADE.TUTORIAL.SLOT"), tutorial);
        List<Integer> slot = Files.getGui().getConfig().getIntegerList("GUI.UPGRADE.DECORATE.SLOT");
        for (Integer slots : slot) {
            upgrade.setItem(slots, decorate);
        }
        return upgrade;
    }
}