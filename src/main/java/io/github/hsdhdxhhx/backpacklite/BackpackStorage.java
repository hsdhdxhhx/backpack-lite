package io.github.hsdhdxhhx.backpacklite;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
import java.util.logging.Level;

public final class BackpackStorage {

    private final BackpackLitePlugin plugin;
    private final File backpacksDir;

    public BackpackStorage(@NotNull BackpackLitePlugin plugin) {
        this.plugin = plugin;
        this.backpacksDir = new File(plugin.getDataFolder(), "backpacks");
        if (!backpacksDir.exists() && !backpacksDir.mkdirs()) {
            plugin.getLogger().warning("Could not create backpacks directory: " + backpacksDir.getAbsolutePath());
        }
    }

    public @NotNull ItemStack[] load(@NotNull UUID ownerUuid, int size) {
        ItemStack[] contents = new ItemStack[size];
        File file = getFile(ownerUuid);
        if (!file.exists()) {
            return contents;
        }

        YamlConfiguration yaml = YamlConfiguration.loadConfiguration(file);
        ConfigurationSection slotsSection = yaml.getConfigurationSection("slots");
        if (slotsSection == null) {
            return contents;
        }

        for (String key : slotsSection.getKeys(false)) {
            int slot;
            try {
                slot = Integer.parseInt(key);
            } catch (NumberFormatException ignored) {
                continue;
            }
            if (slot >= 0 && slot < size) {
                ItemStack item = slotsSection.getItemStack(key);
                if (item != null && !item.getType().isAir()) {
                    contents[slot] = item;
                }
            }
        }
        return contents;
    }

    public void save(@NotNull UUID ownerUuid, @NotNull ItemStack[] contents) {
        if (!backpacksDir.exists() && !backpacksDir.mkdirs()) {
            plugin.getLogger().warning("Could not create backpacks directory: " + backpacksDir.getAbsolutePath());
            return;
        }

        File file = getFile(ownerUuid);
        YamlConfiguration yaml = new YamlConfiguration();
        for (int i = 0; i < contents.length; i++) {
            ItemStack item = contents[i];
            if (item != null && !item.getType().isAir()) {
                yaml.set("slots." + i, item);
            }
        }

        try {
            yaml.save(file);
        } catch (IOException ex) {
            plugin.getLogger().log(Level.SEVERE, "Failed to save backpack for " + ownerUuid, ex);
        }
    }

    private @NotNull File getFile(@NotNull UUID ownerUuid) {
        return new File(backpacksDir, ownerUuid + ".yml");
    }
}
