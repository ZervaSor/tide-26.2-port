# Tide 2: Unofficial 26.2 Port (Fabric)

> **This is an unofficial port. It is not affiliated with, made by, or endorsed by the Tide 2 team.**
> Tide 2 is created by **Lightning64**. Please don't report problems with this port to the Tide 2 team; use this repository's Issues instead.
> Official Tide 2: https://modrinth.com/mod/tide · https://github.com/Lightning-64/Tide-2

This repository contains the complete source code of a Fabric port of Tide 2 (version 2.1.1, Fabric 1.21.1)
to Minecraft 26.2. It is published to meet the source-availability terms of the Mozilla Public License 2.0,
which Tide 2 is released under.

## What changed from Tide 2
- Ported all code, rendering, GUIs, particles, data and assets to Minecraft 26.2 (Fabric only)
- Removed the data-generation setup (generated data is kept in src/generated)
- Integrations with other mods are disabled, except the Farmer's Delight cutting-board recipe
- Simplified: magic chain particle animation, fishing line no longer adjusts to field-of-view changes,
  journal silhouettes use item sprites
- Mod name, description, icon and links marked as an unofficial port

The full history of changes is in this repository's commit log; the first commit is the imported Tide 2 source.

## Download
https://modrinth.com/mod/tide-26-2-port

## Requirements
Minecraft 26.2, Fabric Loader 0.19.5+, Fabric API 0.158.0+, Cloth Config. Mod Menu is optional.

## Building
Requires JDK 25.

```
./gradlew build
```

The mod jar and sources jar are written to `build/libs/`.

Smoke tests: `./gradlew runGametest` (headless server, loads all data) and
`./gradlew runClientGametest` (opens a client, builds a test world and takes screenshots).

## License
Mozilla Public License 2.0, the same as Tide 2. See [LICENSE.txt](LICENSE.txt).
All original Tide 2 code, textures, models and sounds are by Lightning64 and the Tide 2 contributors.
