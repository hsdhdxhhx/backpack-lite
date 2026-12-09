# BackpackLite

A lightweight, zero-dependency Paper plugin that provides each player with a persistent portable backpack accessible via command.

## Features

- Portable per-player storage opened with `/backpack` or `/bp`
- Configurable backpack size from 1 to 6 rows (9 to 54 slots)
- Per-player YAML persistence under `plugins/BackpackLite/backpacks/`
- Admin inspection and editing of online or cached offline players' backpacks
- MiniMessage formatting support for the GUI title and plugin messages

## Commands & Permissions

| Command | Description | Permission | Default |
| :--- | :--- | :--- | :--- |
| `/backpack` (`/bp`) | Open your portable backpack | `backpacklite.use` | `true` |
| `/backpack <player>` | Open another player's backpack | `backpacklite.admin` | `op` |
| `/backpack reload` | Reload `config.yml` | `backpacklite.reload` | `op` |

## Default Configuration

```yaml
# Number of rows in the backpack GUI (1-6, where 1 row = 9 slots)
rows: 3

# GUI title format (MiniMessage). Placeholder: <player>
title: "<dark_gray>Backpack - <player></dark_gray>"

# Plugin messages (MiniMessage)
messages:
  prefix: "<gray>[<gold>BackpackLite</gold>]</gray> "
  no-permission: "<red>You do not have permission to do that.</red>"
  players-only: "<red>This command can only be used by players.</red>"
  player-not-found: "<red>Player <white><target></white> has not joined this server before.</red>"
  reloaded: "<green>Configuration reloaded.</green>"
  usage: "<yellow>Usage: /backpack [reload|<player>]</yellow>"
```

Requirements: Paper or Purpur 26.1+ (26.1 - 26.4), Java 25+

## Support
If this plugin is useful to your server, you can donate via Bitcoin:
`bc1qs80pt6h38dfefuq058tmclzxmm9fmlzqqzmyqy`
