# miragevisuals

Visual-first Fabric utility client for **Minecraft 1.21.4** (Java 21).

> **Status:** step 1 scaffold — Gradle/Loom project, common + client entrypoints, empty mixin configs.
> Modules, ClickGUI, HUD and post-process shaders land in subsequent steps.

## Stack

| Component        | Version          |
| ---------------- | ---------------- |
| Minecraft        | 1.21.4           |
| Java             | 21               |
| Gradle           | 8.11.1 (wrapper) |
| fabric-loom      | 1.9-SNAPSHOT     |
| Fabric Loader    | 0.16.9           |
| Yarn mappings    | 1.21.4+build.1   |
| Fabric API       | 0.111.0+1.21.4   |

## Layout

```
src/
├── main/                            # common (any-env) sources
│   ├── java/dev/miragevisuals/      # MirageVisuals (ModInitializer)
│   └── resources/
│       ├── fabric.mod.json
│       ├── miragevisuals.mixins.json
│       └── assets/miragevisuals/icon.png
└── client/                          # client-only sources (splitEnvironmentSourceSets)
    ├── java/dev/miragevisuals/client/    # MirageVisualsClient (ClientModInitializer)
    └── resources/
        └── miragevisuals.client.mixins.json
```

The package layout that gets filled in over the next steps mirrors the architecture spec:

```
dev.miragevisuals.client
├── core/        EventBus, ModuleManager, ConfigManager, CommandManager, FriendManager, MacroManager
├── events/      Tick / Render2D / Render3D / RenderWorld / Packet{Send,Receive} / KeyPress / ChatSend / AttackEntity ...
├── mixin/       Camera / ClientPlayer / GameRenderer / WorldRenderer / ClientPlayNetworkHandler / ChatHud / InGameHud / MinecraftClient
├── modules/
│   ├── combat/ movement/ player/ world/ render/ misc/ hud/
├── ui/
│   ├── clickgui/  hud/  font/  animation/  util/
└── shaders/     GUIBlur, MotionBlur, Bloom, ChromaticAberration, Vignette, FilmGrain, ColorGrade
```

## Build

```bash
./gradlew build
```

Output jars land in `build/libs/`:
- `miragevisuals-<version>.jar`          — remapped mod jar (drop into `.minecraft/mods/`)
- `miragevisuals-<version>-sources.jar`  — sources for IDE attach

## Run the dev client

```bash
./gradlew runClient
```

This boots a Minecraft 1.21.4 dev instance with miragevisuals + Fabric API loaded.
You need a Java 21 JDK on `PATH` (Temurin / Microsoft / Adoptium all work).
First run will download Minecraft, Yarn mappings and Fabric API into `~/.gradle/caches/`.

## Pre-built jar for end users

After `./gradlew build` the user-facing jar is `build/libs/miragevisuals-<version>.jar`. Drop it
into `.minecraft/mods/` together with [Fabric API](https://modrinth.com/mod/fabric-api) for 1.21.4.

## License

All rights reserved. See `LICENSE`.
