# ProtectionSticks

An OP-only Paper plugin. Gives you two items to protect/unprotect areas of your server.

## What it does

- **Protection Stick** — left-click a block to set corner 1, right-click another block to set corner 2. That cuboid becomes a **protected area**.
- **Unprotection Stick** — same click pattern, but any protected area(s) overlapping your selection get removed.
- Regions automatically span the **full height of the world** (bottom to top), regardless of the Y-coordinate you clicked — you only need to think about X/Z when selecting corners.
- **Grid outline**: while holding either stick (main hand or off hand), you'll see a green particle grid outlining any protected regions within 48 blocks — only visible to you, nobody else sees it.
- Inside a protected area, regular (non-OP) players:
  - **Cannot** break blocks or place blocks.
  - **Can** harvest fully-grown crops (wheat, carrots, potatoes, etc.).
  - **Can** kill/attack animals.
  - **Can** open chests, barrels, furnaces, and other containers (never restricted).
  - **Cannot** damage other players (PvP is blocked) inside a protected area.
  - Explosions (TNT, creepers) will not destroy blocks inside a protected area.
- **OPs bypass every restriction**, everywhere. Non-OPs can also bypass restrictions if granted the `protectionsticks.bypass` permission (e.g. via LuckPerms) — useful for trusted players who shouldn't have full OP.
- Only OPs (or players with `protectionsticks.use`) can obtain or use the sticks — anyone else who somehow gets one has it do nothing.

Regions are saved to `plugins/ProtectionSticks/regions.yml` and persist across restarts.

## Commands (OP only)

| Command | Effect |
|---|---|
| `/protectionstick` | Gives you the Protection Stick |
| `/unprotectionstick` | Gives you the Unprotection Stick |
| `/listprotections` | Lists all protected areas |

## Starting over / wiping all protections

Regions created with an older version of this plugin (before the full-height fix) may have very thin, broken protection boxes. To start clean:

1. Stop your server.
2. Delete `plugins/ProtectionSticks/regions.yml`.
3. Start the server back up and re-protect your areas with the updated Protection Stick.

## Building

You need Java 17+ and Maven installed.

```bash
cd protectionsticks
mvn clean package
```

The built plugin will be at `target/ProtectionSticks.jar`. Drop that into your server's `plugins/` folder and restart.

**Note on Paper API version:** `pom.xml` targets `1.20.4-R0.1-SNAPSHOT`. If your server runs a different Minecraft version, change the `<version>` under the `paper-api` dependency in `pom.xml` to match (check https://repo.papermc.io for available versions), then rebuild.

## Notes / things I assumed

- A "corner" is whatever block you click — the region is the cuboid box between your two clicked blocks (inclusive).
- I added PvP-blocking and explosion-proofing inside protected areas since the plugin is meant as "spawn protection" — if you don't want either of those, let me know and I'll strip them out.
- Region names are auto-generated (`protection-1`, `protection-2`, ...). I can add custom naming if you want it.
