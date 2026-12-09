package io.github.hsdhdxhhx.backpacklite;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.jetbrains.annotations.NotNull;

public final class BackpackListener implements Listener {

    private final BackpackLitePlugin plugin;

    public BackpackListener(@NotNull BackpackLitePlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClose(@NotNull InventoryCloseEvent event) {
        if (!(event.getInventory().getHolder() instanceof BackpackHolder holder)) {
            return;
        }
        plugin.handleBackpackClose(holder, event.getViewers().size());
    }
}
