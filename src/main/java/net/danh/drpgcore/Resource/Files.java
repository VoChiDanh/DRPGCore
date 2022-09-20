package net.danh.drpgcore.Resource;

import net.danh.drpgcore.DRPGCore;

public class Files {

    public static void reload() {
        getConfig().save();
        getConfig().load();
        getMessage().save();
        getMessage().load();
        getUpgrade().save();
        getUpgrade().load();
        getGui().save();
        getGui().load();
        Files.getMaze().save();
        Files.getMaze().load();
    }

    public static net.danh.dcore.Resource.Files getMaze() {
        return new net.danh.dcore.Resource.Files(DRPGCore.getInstance(), "maze");
    }

    public static net.danh.dcore.Resource.Files getConfig() {
        return new net.danh.dcore.Resource.Files(DRPGCore.getInstance(), "config");
    }

    public static net.danh.dcore.Resource.Files getMessage() {
        return new net.danh.dcore.Resource.Files(DRPGCore.getInstance(), "message");
    }

    public static net.danh.dcore.Resource.Files getUpgrade() {
        return new net.danh.dcore.Resource.Files(DRPGCore.getInstance(), "upgrade");
    }

    public static net.danh.dcore.Resource.Files getGui() {
        return new net.danh.dcore.Resource.Files(DRPGCore.getInstance(), "gui");
    }
}
