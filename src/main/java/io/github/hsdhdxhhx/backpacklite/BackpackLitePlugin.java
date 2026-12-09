package io.github.hsdhdxhhx.backpacklite;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.command.PluginCommand;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class BackpackLitePlugin extends JavaPlugin {

    private static final MiniMessage MINI_MESSAGE = MiniMessage.miniMessage();

    private final Map<UUID, Inventory> activeInventories = new HashMap<>();
    private BackpackStorage storage;
    private int rows;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        reloadPluginConfig();

        this.storage = new BackpackStorage(this);

        getServer().getPluginManager().registerEvents(new BackpackListener(this), this);

        PluginCommand command = getCommand("backpack");
        if (command != null) {
            BackpackCommand executor = new BackpackCommand(this);
            command.setExecutor(executor);
            command.setTabCompleter(executor);
        }
    }

    @Override
    public void onDisable() {
        for (Map.Entry<UUID, Inventory> entry : activeInventories.entrySet()) {
            storage.save(entry.getKey(), entry.getValue().getContents());
        }
        activeInventories.clear();
    }

    public void reloadPluginConfig() {
        reloadConfig();
        int configuredRows = getConfig().getInt("rows", 3);
        this.rows = Math.max(1, Math.min(6, configuredRows));
    }

    public void openBackpack(@NotNull Player viewer, @NotNull UUID ownerUuid, @NotNull String ownerName) {
        Inventory existing = activeInventories.get(ownerUuid);
        if (existing != null) {
            viewer.openInventory(existing);
            return;
        }

        int size = rows * 9;
        String rawTitle = getConfig().getString("title", "<dark_gray>Backpack - <player></dark_gray>");
        Component title = MINI_MESSAGE.deserialize(rawTitle, Placeholder.unparsed("player", ownerName));

        BackpackHolder holder = new BackpackHolder(ownerUuid, ownerName);
        Inventory inventory = Bukkit.createInventory(holder, size, title);
        holder.setInventory(inventory);

        ItemStack[] contents = storage.load(ownerUuid, size);
        inventory.setContents(contents);

        activeInventories.put(ownerUuid, inventory);
        viewer.openInventory(inventory);
    }

    public void handleBackpackClose(@NotNull BackpackHolder holder, int viewerCountBeforeClose) {
        UUID ownerUuid = holder.getOwnerUuid();
        Inventory inventory = holder.getInventory();
        storage.save(ownerUuid, inventory.getContents());

        if (viewerCountBeforeClose <= 1) {
            activeInventories.remove(ownerUuid);
        }
    }

    public void sendMessage(@NotNull CommandSender sender, @NotNull String key, @NotNull TagResolver... resolvers) {
        String prefix = getConfig().getString("messages.prefix", "<gray>[<gold>BackpackLite</gold>]</gray> ");
        String template = getConfig().getString("messages." + key, "");
        if (template.isEmpty()) {
            return;
        }
        Component message = MINI_MESSAGE.deserialize(prefix + template, resolvers);
        sender.sendMessage(message);
    }
}
