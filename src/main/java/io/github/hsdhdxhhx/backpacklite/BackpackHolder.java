package io.github.hsdhdxhhx.backpacklite;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public final class BackpackHolder implements InventoryHolder {

    private final UUID ownerUuid;
    private final String ownerName;
    private Inventory inventory;

    public BackpackHolder(@NotNull UUID ownerUuid, @NotNull String ownerName) {
        this.ownerUuid = ownerUuid;
        this.ownerName = ownerName;
    }

    public @NotNull UUID getOwnerUuid() {
        return ownerUuid;
    }

    public @NotNull String getOwnerName() {
        return ownerName;
    }

    public void setInventory(@NotNull Inventory inventory) {
        this.inventory = inventory;
    }

    @Override
    public @NotNull Inventory getInventory() {
        if (inventory == null) {
            throw new IllegalStateException("Inventory has not been initialized yet.");
        }
        return inventory;
    }
}
