Simple Server Rules shows your server rules while a player is connecting, before the world loads. Players read the
rules, tick a checkbox, and accept or decline. It works on Fabric and NeoForge for Minecraft 1.21.1.

![The server rules screen with a checkbox, Accept button, and Decline button](SCREENSHOT_URL)
<!-- Screenshot: the rules screen shown while connecting to a server, with default text, checkbox unticked, Accept button greyed out -->

## What it does

- Shows a rules screen during the connection process, before the player joins the world
- Keeps the Accept button disabled until the player ticks the checkbox
- Remembers each player's agreement, so returning players skip the screen
- Asks everyone to agree again when you change the rules text
- Disconnects players who decline, using your configured message
- Lets you choose whether to require the mod, or allow players without it to join
- Lets you change the title, rules text, checkbox label, and button labels

## Installation

This is a server and client mod. Install it on the server and on every client that connects.

1. Download the build for your loader (Fabric or NeoForge).
2. On Fabric, you'll also need Fabric API.
3. Put the mod files in the server's `mods` folder.
4. Put the same mod files in each client's `mods` folder.
5. Start the server once to create `config/simple_server_rules-server.toml`.
6. Set `enabled = true` in that file and restart the server.

The mod does nothing until you set `enabled = true`.

## Configuration

Restart the server after editing `config/simple_server_rules-server.toml`.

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
| `noMod`          | `This server requires you to have the Simple Server Rules mod installed.` | Message shown when the mod is required but missing. A link to this mod page is added below it.                   |

Agreements are saved per player in the world data. If you change `content`, every player sees the rules screen again.
Changes to other settings do not reset agreements.

### Players without the mod

- With `force = true` (default), players without the mod are disconnected. They see the `noMod` message and a clickable
  link to this mod page.
- With `force = false`, players without the mod can join, but they do not see the rules screen. Players with the mod
  still see it.
- Players cannot close the rules screen with Esc. They must accept or decline.

## License

This project is licensed under
the [GNU General Public License v3.0 or later](https://www.gnu.org/licenses/gpl-3.0.html).
