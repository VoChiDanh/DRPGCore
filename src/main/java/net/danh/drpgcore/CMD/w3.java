package net.danh.drpgcore.CMD;

import net.danh.dcore.Commands.CMDBase;
import net.danh.drpgcore.DRPGCore;
import net.danh.drpgcore.Manager.Spawn;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

import java.util.List;

public class w3 extends CMDBase {

    public w3() {
        super(DRPGCore.getInstance(), "w3");
    }

    @Override
    public void playerexecute(Player p, String[] args) {
        if (args.length == 0) {
            Spawn.w3_tp(p);
        }
    }

    @Override
    public void consoleexecute(ConsoleCommandSender c, String[] args) {
        if (args.length == 1) {
            Player p = Bukkit.getPlayer(args[0]);
            if (p != null) {
                Spawn.w3_tp(p);
            }
        }
    }

    @Override
    public List<String> TabComplete(CommandSender sender, String[] args) {
        return null;
    }
}
