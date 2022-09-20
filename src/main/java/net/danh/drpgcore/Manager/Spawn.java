package net.danh.drpgcore.Manager;

import net.Indyuce.mmoitems.MMOItems;
import net.Indyuce.mmoitems.api.item.mmoitem.MMOItem;
import net.danh.Manager.PlayerData;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.math.BigDecimal;
import java.util.Objects;

import static net.danh.dcore.Utils.Player.sendPlayerMessage;

public class Spawn {

    public static boolean check_level(Player p) {
        for (String reg : Files.getConfig().getConfig().getStringList("req_world_3")) {
            String[] r = reg.split(";");
            if (r[0].equalsIgnoreCase("bcore_level")) {
                int level = BigDecimal.valueOf(Long.parseLong(r[1])).intValue();
                if (PlayerData.getLevel(p) >= level) {
                    return true;
                } else {
                    sendPlayerMessage(p, Objects.requireNonNull(Files.getMessage().getConfig().getString("need_level"))
                            .replaceAll("#level#", r[1]));
                }
            }
        }
        return false;
    }


    public static boolean check_mmo(Player p) {
        for (String reg : Files.getConfig().getConfig().getStringList("req_world_3")) {
            String[] r = reg.split(";");
            if (r[0].equalsIgnoreCase("mmoitems")) {
                String type = r[1];
                String id = r[2];
                int amount = BigDecimal.valueOf(Long.parseLong(r[3])).intValue();
                MMOItem mmoitem = MMOItems.plugin.getMMOItem(MMOItems.plugin.getTypes().get(type), id);
                if (mmoitem != null) {
                    ItemStack item = mmoitem.newBuilder().build();
                    if (Manager.getPlayerAmount(p, item) >= amount) {
                        return true;
                    } else {
                        sendPlayerMessage(p, Objects.requireNonNull(Files.getMessage().getConfig().getString("need_mmoitem"))
                                .replaceAll("#amount#", r[3])
                                .replaceAll("#item#", Objects.requireNonNull(item).getItemMeta().getDisplayName()));
                    }
                }
            }
        }
        return false;
    }

    public static void w3_tp(Player p) {
        if (check_level(p)) {
            if (check_mmo(p)) {
                p.teleport(new Location(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))), Files.getConfig().getConfig().getDouble("location.spawn.x"), Files.getConfig().getConfig().getDouble("location.spawn.y"), Files.getConfig().getConfig().getDouble("location.spawn.z")));
                sendPlayerMessage(p, Files.getMessage().getConfig().getString("tp_to_world_3"));
            }
        }
    }
}
