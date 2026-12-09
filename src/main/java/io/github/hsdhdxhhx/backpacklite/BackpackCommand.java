package io.github.hsdhdxhhx.backpacklite;

import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public final class BackpackCommand implements CommandExecutor, TabCompleter {

    private final BackpackLitePlugin plugin;

    public BackpackCommand(@NotNull BackpackLitePlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        if (args.length == 0) {
            if (!(sender instanceof Player player)) {
                plugin.sendMessage(sender, "players-only");
                return true;
            }
            if (!player.hasPermission("backpacklite.use")) {
                plugin.sendMessage(player, "no-permission");
                return true;
            }
            plugin.openBackpack(player, player.getUniqueId(), player.getName());
            return true;
        }

        if (args.length == 1) {
            String sub = args[0];
            if (sub.equalsIgnoreCase("reload")) {
                if (!sender.hasPermission("backpacklite.reload")) {
                    plugin.sendMessage(sender, "no-permission");
                    return true;
                }
                plugin.reloadPluginConfig();
                plugin.sendMessage(sender, "reloaded");
                return true;
            }

            if (!(sender instanceof Player player)) {
                plugin.sendMessage(sender, "players-only");
                return true;
            }
            if (!player.hasPermission("backpacklite.admin")) {
                plugin.sendMessage(player, "no-permission");
                return true;
            }

            Player onlineTarget = Bukkit.getPlayerExact(sub);
            if (onlineTarget != null) {
                plugin.openBackpack(player, onlineTarget.getUniqueId(), onlineTarget.getName());
                return true;
            }

            OfflinePlayer offlineTarget = Bukkit.getOfflinePlayerIfCached(sub);
            if (offlineTarget == null || !offlineTarget.hasPlayedBefore()) {
                plugin.sendMessage(player, "player-not-found", Placeholder.unparsed("target", sub));
                return true;
            }

            String targetName = offlineTarget.getName() != null ? offlineTarget.getName() : sub;
            plugin.openBackpack(player, offlineTarget.getUniqueId(), targetName);
            return true;
        }

        plugin.sendMessage(sender, "usage");
        return true;
    }

    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender sender, @NotNull Command command, @NotNull String alias, @NotNull String[] args) {
        if (args.length != 1) {
            return Collections.emptyList();
        }

        String prefix = args[0].toLowerCase(Locale.ROOT);
        List<String> suggestions = new ArrayList<>();

        if (sender.hasPermission("backpacklite.reload") && "reload".startsWith(prefix)) {
            suggestions.add("reload");
        }

        if (sender.hasPermission("backpacklite.admin")) {
            for (Player online : Bukkit.getOnlinePlayers()) {
                String name = online.getName();
                if (name.toLowerCase(Locale.ROOT).startsWith(prefix)) {
                    suggestions.add(name);
                }
            }
        }

        return suggestions;
    }
}
