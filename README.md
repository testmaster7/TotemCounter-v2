# TotemCounter v2

Made by testmaster7 · [Discord](https://discord.gg/1989xcpvp)

**[Download v2.1.2 for Fabric 1.21.11](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.1.2/TotemCounter-v2.1.2-1.21.11.jar)**

Track your totem pops and nearby players within 70 blocks. When someone leaves range, their row disappears. If they return before a reset, their count picks up where it left off.

## Install

Use Java 21 and Fabric Loader 0.18 or newer for Minecraft Java 1.21.11. Remove earlier TotemCounter JARs, put the downloaded JAR in your instance’s `mods` folder, and launch Fabric. Mod Menu is optional.

## Controls

| Key | Action |
| --- | --- |
| L | Open settings. This takes priority over Advancements in game. |
| F9 | Switch between your own row and everyone nearby. Pops keep counting in both views. |
| F10 | Reset all counts. |

You can also open **Mod Menu → TotemCounter v2 → Configure**. Choose **Edit HUD** to drag the list. Scroll to resize it, right-click to adjust opacity, and press **C** to cycle colors. **R** restores the layout defaults and **Esc** saves.

## What gets counted

- Tab and visible nametags show a counter after the first observed pop. The hotbar icon can display remaining totems or your own pops.
- The client can count invisible players only while the server sends their entity and pop events. Some servers also send NPCs as players. Press F9 in crowded lobbies.
- Automatic resets for your kills, your death and match-end messages are separate options. Kill detection estimates credit from recent damage and recognized messages. Custom server messages and explosions can cause missed or incorrect resets. Disconnecting clears totals.

## Credits

Independent edition based on [uku’s TotemCounter](https://modrinth.com/mod/totemcounter). Original listing icon by Marlow. See [credits](res/CREDITS.txt) and the [upstream MIT notice](res/UPSTREAM-LICENSE.txt).

## Rebuild

Use Python 3.10+, JDK 21 and a Fabric 1.21.11 installation launched at least once. Run python rebuild.py with three paths in order, quoting paths containing spaces.

1. The instance's .fabric/remappedJars/minecraft-1.21.11-*/client-intermediary.jar
2. The launcher libraries directory with the matching Minecraft and Fabric dependencies. Use an isolated set if multiple versions are present. The script prints selected files and chooses the newest modification time per dependency.
3. Mod Menu for 1.21.11, required only at compile time.

The source uses Fabric intermediary names directly. The script compiles, runs the fight tests and packages resources. Tested with Fabric Loader 0.20.1 and Mod Menu 17.1.0-beta.2. The alternative build.sh accepts a preassembled CP environment variable. Game libraries are not distributed.

