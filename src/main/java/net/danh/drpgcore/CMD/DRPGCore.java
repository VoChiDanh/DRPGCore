package net.danh.drpgcore.CMD;

import net.danh.dcore.Commands.CMDBase;
import net.danh.drpgcore.GUI.Upgrade;
import net.danh.drpgcore.Resource.Files;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import static net.danh.dcore.Utils.Player.sendConsoleMessage;
import static net.danh.dcore.Utils.Player.sendPlayerMessage;

public class DRPGCore extends CMDBase {
    public DRPGCore() {
        super(net.danh.drpgcore.DRPGCore.getInstance(), "DRPGCore");
    }

    @Override
    public void playerexecute(Player p, String[] args) {
        if (p.hasPermission("drpg.admin")) {
            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("reload")) {
                    Files.reload();
                    sendPlayerMessage(p, "&aReload");
                }
            }
        }
        if (args.length == 1) {
            if (args[0].equalsIgnoreCase("upgrade")) {
                if (p.getWorld().equals(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))))) {
                    p.openInventory(Upgrade.UpgradeGui());
                } else {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("need_in_world_3"));
                }
            }
        }
    }

    @Override
    public void consoleexecute(ConsoleCommandSender c, String[] args) {
        if (args.length == 1) {
            if (args[0].equalsIgnoreCase("reload")) {
                Files.reload();
                sendConsoleMessage(c, "&aReload");
            }
        }
        if (args.length == 2) {
            Player p = Bukkit.getPlayer(args[1]);
            if (p == null) return;
            if (args[0].equalsIgnoreCase("upgrade")) {
                if (p.getWorld().equals(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))))) {
                    p.openInventory(Upgrade.UpgradeGui());
                } else {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("need_in_world_3"));
                }
            }
        }
    }

    @Override
    public List<String> TabComplete(CommandSender sender, String[] args) {
        List<String> completions = new ArrayList<>();
        List<String> commands = new ArrayList<>();
        if (args.length == 1) {
            if (sender.hasPermission("drpg.admin")) {
                commands.add("reload");
            }
            commands.add("upgrade");
            StringUtil.copyPartialMatches(args[0], commands, completions);
        }
        Collections.sort(completions);
        return completions;
    }
}
