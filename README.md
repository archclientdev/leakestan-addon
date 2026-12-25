# Leakestan Addon V7 — De-obfuscated Source

[![License: GPL v3](https://img.shields.io/badge/License-GPLv3-blue.svg)](LICENSE)

Fully de-obfuscated source release of **Leakestan Addon V7**, a Meteor Client addon for
Minecraft 1.21.11 (Java 21) by Dexter. This repository contains readable Java sources
recovered from the protected (Stringer-style invokedynamic) distribution jar.

## What this addon does

Leakestan is a **chunk-forensics** addon: it inspects raw chunk and light packets sent by
the server and flags hidden, modified or "leaking" terrain that the normal client would
not surface.

- **Secret-base detection** — flags probable bases from growth patterns and rotated
  deepslate signals, renders susScore rings around candidate sites
- **Light-chunk leak detection** — finds chunks whose light data leaks below Y=-10
- **Spawner tracking** — highlights spawners (3x3 pillar alerts, chat + text tags)
- **Fossil radar** — detects block entities below Y=-10
- **Amethyst ESP** — geode detection with per-type colors
- **Storage ESP** — highlights storage blocks with per-type colors and traces
- **Minecart tracker** — follows chest minecarts with RenderUtils boxes
- **Cluster analysis** — flat-diamond markers over susScore clusters, auto sensitivity
  (`detect.cutoff`, `ac.threshold`), marker teleport GUI screens

## Modules (10)

| Module | Purpose |
| --- | --- |
| `SpawnerNotifierModule` | chat + world alerts for spawner blocks |
| `AmethystEspModule` | geode / amethyst ESP |
| `LightChunkModule` | light-chunk leak alerts (`Light Chunk Found At`) |
| `BaseFinderModule` | secret-base finder (growth + rotated deepslate) |
| `StorageEspModule` | storage block ESP |
| `FossilRadarModule` | block entities below Y=-10 |
| `HashReportModule` | chunk hash error reporting |
| `TextOverlayModule` | 2D overlay text renderer |
| `ClusterAnalyzerModule` | susScore cluster rendering |
| `MinecartTrackerModule` | chest-minecart tracking |

## Package layout

```
leakestan/            LeakestanAddon (MeteorAddon entrypoint)
leakestan/mixin/      ClientPlayNetworkHandlerMixin, GameRendererMixin
leakestan/modules/    10 Meteor modules + helpers/records/enums
leakestan/chunk/      ChunkEventQueue, ChunkAlertRegistry, ChunkPacketClassifier, ChunkState
leakestan/render/     marker/cluster/ring renderers
leakestan/detect/     base-site + cluster detectors
leakestan/world/      pocket/hole/geode analyzers
leakestan/gui/        marker screens (class_368 screens)
leakestan/obf/        string-pool decryptor classes (kept for bytecode fidelity)
```

## De-obfuscation notes

The original jar encrypts every string constant behind per-class
`invokedynamic` bootstraps (Stringer-style: XOR-masked recipes + `int[]` tables + a
long-LCG char array). This release was produced by:

1. **JVM-replay decryption** — every bootstrap method was invoked reflectively against
   the real Meteor/Minecraft classpath, capturing the decrypted constant at each call
   site (2,714 sites replayed).
2. **Bytecode pass-1** — all replayable sites were inlined into synthetic
   `lk$init$N()` string-array initializers (with `lk$N` fields), producing
   `leakestan-pass1-deobf.jar` with **zero obfuscator invokedynamics** remaining.
3. **CFR decompilation** of the pass-1 jar into the sources in this repository.
4. **Semantic renaming** of all 111 classes; obfuscation holder classes are kept as
   `leakestan.obf.StringDecryptorNNN` so the released jar stays byte-honest to the
   deobfuscated artifact.

Minecraft classes are referenced by intermediary names (`class_XXXX`,
`method_XXXXX`) as remapped by Fabric Loom; compile against your loom-provided
`client-intermediary` jar plus Meteor Client and Orbit.

## Building

A standard Fabric/Meteor addon Gradle setup will compile this tree:

```
dependencies {
    modImplementation "meteordevelopment:meteor-client:1.21.11-SNAPSHOT"
}
```

The released jar for MC 1.21.11 is attached to the [releases](../../releases) page
(`LeakestanAddonV7` original + the de-obfuscated pass-1 jar).

## License

GPL-3.0 — see [LICENSE](LICENSE).
