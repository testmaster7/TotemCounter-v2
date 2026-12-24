# TotemCounter v2

Made by testmaster7 · [Discord](https://discord.gg/1989xcpvp)

Track your totem pops and nearby players within 70 blocks. When someone leaves range, their row disappears. If they return before a reset, their count picks up where it left off.

**Fabric • Minecraft Java 1.21 through 26.4**

Install [Fabric API](https://modrinth.com/mod/fabric-api) for your Minecraft version, remove the older counter, and put **one** matching JAR in your mods folder. Use Java 21 for 1.21.x and Java 25 for 26.x. Mod Menu is optional.

## Key binds

Go to **Options → Controls → Key Binds → TotemCounter v2**. Select an action and press a new key or mouse button. Minecraft saves the change.

| Default | Action |
| --- | --- |
| L | Open settings |
| F9 | Switch between your own row and everyone nearby |
| F10 | Reset all pop counts |

L also opens Advancements by default. TotemCounter takes priority while the bindings match. Rebind either action to use both. The mod settings screen shows your current HUD and reset keys.

## Downloads

[1.21](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.jar) · [1.21.1](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.1.jar) · [1.21.2](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.2.jar) · [1.21.3](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.3.jar) · [1.21.4](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.4.jar) · [1.21.5](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.5.jar)

[1.21.6](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.6.jar) · [1.21.7](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.7.jar) · [1.21.8](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.8.jar) · [1.21.9](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.9.jar) · [1.21.10](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.10.jar) · [1.21.11](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-1.21.11.jar)

[26.1](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.1.jar) · [26.1.1](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.1.1.jar) · [26.1.2](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.1.2.jar) · [26.2](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.2.jar) · [26.3](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.3.jar) · [26.4](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-26.4.jar)

[All 18 builds in one ZIP](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-Fabric.zip) · [Source](https://github.com/testmaster7/TotemCounter-v2/releases/download/v2.2.0/TotemCounter-v2.2.0-source.zip)

Extract only the JAR for your exact game version. Each build passed headless Fabric loading, mixin and key remapping checks. Live multiplayer and visual checks are still pending.

You can also open **Mod Menu → TotemCounter v2 → Configure**. Choose **Edit HUD** to drag the list. Scroll to resize it, right-click to adjust opacity, and press **C** to cycle colors. **R** restores the layout defaults and **Esc** saves.

## What gets counted

- Tab and visible nametags show a counter after the first observed pop. The hotbar icon can display remaining totems or your own pops.
- The client can count invisible players only while the server sends their entity and pop events. Some servers also send NPCs as players. Press F9 in crowded lobbies.
- Automatic resets for your kills, your death and match-end messages are separate options. Kill detection estimates credit from recent damage and recognized messages. Custom server messages and explosions can cause missed or incorrect resets. Disconnecting clears totals.

## Credits

Independent edition based on [uku’s TotemCounter](https://modrinth.com/mod/totemcounter). Original listing icon by Marlow. See [credits](res/CREDITS.txt) and the [upstream MIT notice](res/UPSTREAM-LICENSE.txt).

## Build from source

Use Python 3.10+ and a JDK supporting your target Java version. The source template uses Fabric intermediary names for 1.21.11. The generator adapts it for each release, including the named Minecraft 26.x APIs.

Run `python rebuild.py VERSION CLASSPATH FABRIC_API_JAR`. Use a quoted classpath containing the target client, its launcher libraries, Fabric Loader, Sponge Mixin, and Mod Menu. For 1.21.x use Fabric's remapped client-intermediary.jar. For 26.x use the official client JAR. Supply the matching full Fabric API JAR separately. Output and generated sources go under `build/VERSION/`. The build runs the included Java tests.
