package net.danh.drpgcore.CustomEvents;

import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.NotNull;

public class UpgradeItemEvent extends Event {

    private static final HandlerList handlers = new HandlerList();
    private final Player p;
    private final Inventory inventory;
    private final Integer cost;

    public UpgradeItemEvent(Player p, Inventory inventory, Integer cost) {
        this.p = p;
        this.inventory = inventory;
        this.cost = cost;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    @NotNull
    @Override
    public HandlerList getHandlers() {
        return handlers;
    }

    public Player getPlayer() {
        return p;
    }

    public Inventory getInventory() {
        return inventory;
    }

    public Integer getCost() {
        return cost;
    }
}
