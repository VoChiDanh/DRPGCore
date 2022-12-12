package net.danh.drpgcore.Resource;

import net.danh.drpgcore.DRPGCore;
import org.bukkit.configuration.file.FileConfiguration;

public class Files {

    public static void reload() {
        DRPGCore.getConfigurationManager().reload("", "maze.yml");
        DRPGCore.getConfigurationManager().reload("", "config.yml");
        DRPGCore.getConfigurationManager().reload("", "message.yml");
        DRPGCore.getConfigurationManager().reload("", "upgrade.yml");
        DRPGCore.getConfigurationManager().reload("", "gui.yml");
    }

    public static FileConfiguration getMaze() {
        return DRPGCore.getConfigurationManager().file("", "maze.yml");
    }

    public static FileConfiguration getConfig() {
        return DRPGCore.getConfigurationManager().file("", "config.yml");
    }

    public static FileConfiguration getMessage() {
        return DRPGCore.getConfigurationManager().file("", "message.yml");
    }

    public static FileConfiguration getUpgrade() {
        return DRPGCore.getConfigurationManager().file("", "upgrade.yml");
    }

    public static FileConfiguration getGui() {
        return DRPGCore.getConfigurationManager().file("", "gui.yml");
    }
}
