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
        if (args.length == 1) {
            if (p.hasPermission("drpg.admin")) {
                if (args[0].equalsIgnoreCase("reload")) {
                    Files.reload();
                    sendPlayerMessage(p, "&aReload");
                }
            }
            if (args[0].equalsIgnoreCase("upgrade")) {
                if (p.getWorld().equals(Bukkit.getWorld(Objects.requireNonNull(Files.getConfig().getConfig().getString("location.spawn.world"))))) {
                    p.openInventory(Upgrade.UpgradeGui());
                } else {
                    sendPlayerMessage(p, Files.getMessage().getConfig().getString("need_in_world_3"));
                }
            }
        }
        if (args.length == 3) {
            if (p.hasPermission("drpg.admin")) {
                String maze = args[1];
                if (args[0].equalsIgnoreCase("set")) {
                    if (Files.getMaze().getConfig().getString("maze." + maze + ".type") != null) {
                        if (args[2].equalsIgnoreCase("first")) {
                            Files.getMaze().getConfig().set("maze." + maze + ".location.first.x", p.getLocation().getBlockX());
                            Files.getMaze().getConfig().set("maze." + maze + ".location.first.y", p.getLocation().getBlockY());
                            Files.getMaze().getConfig().set("maze." + maze + ".location.first.z", p.getLocation().getBlockZ());
                            Files.getMaze().save();
                            Files.getMaze().load();
                            p.sendMessage("1");
                        }
                        if (args[2].equalsIgnoreCase("second")) {
                            Files.getMaze().getConfig().set("maze." + maze + ".location.second.x", p.getLocation().getBlockX());
                            Files.getMaze().getConfig().set("maze." + maze + ".location.second.y", p.getLocation().getBlockY());
                            Files.getMaze().getConfig().set("maze." + maze + ".location.second.z", p.getLocation().getBlockZ());
                            Files.getMaze().save();
                            Files.getMaze().load();
                            p.sendMessage("2");
                        }
                    }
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
                commands.add("set");
            }
            commands.add("upgrade");
            StringUtil.copyPartialMatches(args[0], commands, completions);
        }
        if (args.length == 2) {
            if (sender.hasPermission("drpg.admin")) {
                if (args[0].equalsIgnoreCase("set")) {
                    commands.addAll(Files.getMaze().getConfig().getStringList("active"));
                }
            }
            StringUtil.copyPartialMatches(args[1], commands, completions);
        }
        if (args.length == 3) {
            if (sender.hasPermission("drpg.admin")) {
                if (Files.getMaze().getConfig().getStringList("active").contains(args[1])) {
                    commands.add("first");
                    commands.add("second");
                }
                StringUtil.copyPartialMatches(args[2], commands, completions);
            }
        }
        Collections.sort(completions);
        return completions;
    }
}
