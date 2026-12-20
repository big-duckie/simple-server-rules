# Simple Server Rules

Simple Server Rules shows your server rules before a player joins. Players read the rules, tick a checkbox, and accept before they can continue. This works on Fabric and NeoForge for Minecraft 1.21.1.

![Server Rules screen](INSERT_RULES_SCREEN_SCREENSHOT_URL)

## Requirements

- Minecraft 1.21.1
- Java 21
- Pico Config 1.0.0 or newer
- Fabric Loader 0.20.1 or newer and Fabric API (Fabric)
- NeoForge 21.1 or newer (NeoForge)

Install the mod on both the server and every client.

## Installation

1. Download the build for your loader: Fabric or NeoForge.
2. Install Pico Config for the same loader.
3. On Fabric, also install Fabric API.
4. Put the mod files in the server's `mods` folder.
5. Put the same mod files in each client's `mods` folder.
6. Start the server once to create the config file.
7. Set `enabled = true` in `config/simple_server_rules-server.toml`.
8. Restart the server.

## Features

- Shows a rules screen while connecting, before the world loads.
- Keeps the Accept button disabled until the player ticks the checkbox.
- Remembers each player's agreement, so returning players skip the screen.
- Asks all players to agree again when you change the rules text.
- Disconnects players who decline, using a custom message.
- Lets you require the mod, or allow players without it to join.
- Lets you change all screen text and button labels.

## How It Works

1. A player connects to the server.
2. The server checks whether the player already agreed to the current rules.
3. If they have not agreed, the client shows the rules screen.
4. The player cannot close the screen with Esc. They must accept or decline.
5. Accepting saves their agreement and continues the connection.
6. Declining disconnects them with the configured message.

Agreements are saved per player in the world data. The mod stores a hash of the `content` setting. If you change `content`, every player sees the rules screen again. Changes to other settings do not reset agreements.

## Configuration

The server creates `config/simple_server_rules-server.toml` on first launch. Restart the server after editing it.

| Option           | Default                                                                   | Description                                                                                                      |
|------------------|---------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------|
| `enabled`        | `false`                                                                   | Turns the rules screen on or off. Set this to `true` to use the mod.                                             |
| `force`          | `true`                                                                    | Disconnects players who do not have the mod installed. Set to `false` to let them join without seeing the rules. |
| `title`          | `Server Rules`                                                            | Title shown at the top of the screen.                                                                            |
| `content`        | Default server rules                                                      | Text shown in the main content area.                                                                             |
| `checkboxText`   | `I understand and accept these rules`                                     | Text shown next to the checkbox.                                                                                 |
| `agreeButton`    | `I Accept`                                                                | Text shown on the accept button.                                                                                 |
| `declineButton`  | `I Decline`                                                               | Text shown on the decline button.                                                                                |
| `declineMessage` | `You cannot join this server unless you agree to the rules.`              | Message shown when a player declines.                                                                            |
| `noMod`          | `This server requires you to have the Simple Server Rules mod installed.` | Message shown when the mod is required but missing.                                                              |

### Players Without the Mod

- With `force = true` (default), players without the mod are disconnected. They see the `noMod` message and a link to the mod page.
- With `force = false`, players without the mod can join the server, but they do not see the rules screen. Players with the mod still see it.

## Links

- Source code: https://github.com/big-duckie/simple-server-rules
- Mod page: https://modrinth.com/mod/simple-server-rules

## License

This mod is licensed under GPL-3.0-or-later.
