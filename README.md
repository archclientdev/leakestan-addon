# Leakestan Addon V7 — de-obfuscated source

A fully de-obfuscated, source-level reconstruction of **Leakestan Addon V7**, a
Meteor Client addon for Minecraft **1.21.11** focused on chunk forensics:
finding hidden bases, tracking spawners and block entities, and analyzing
world anomalies.

This repo contains **all 65 addon classes reconstructed from the released
jar** — the obfuscator's 46 string-pool/bootstrap machinery classes are gone,
every class, method and field has a readable name, and every encrypted string
constant is inlined as a plain literal.

## Modules

| Module | What it does |
|---|---|
| `SpawnerNotifierModule` | Alerts on spawner block entities in loaded chunks |
| `AmethystEspModule` | Highlights amethyst geodes (growth + bud signals) |
| `LightChunkModule` | Detects light-emitting chunk leaks (secret bases) |
| `BaseFinderModule` | Scores probable base locations from growth/rotated-deepslate signals |
| `StorageEspModule` | Highlights storage blocks with per-type colors |
| `FossilRadarModule` | Detects block entities below Y=-10 |
| `HashReportModule` | Posts chunk-hash error reports (anti-xray/forensics) |
| `TextOverlayModule` | 2D overlay text renderer |
| `ClusterAnalyzerModule` | Analyzes and renders suspicious block clusters |
| `MinecartTrackerModule` | Tracks chest minecarts |

## Structure

```
src/main/java/leakestan/
├── LeakestanAddon.java          # Meteor addon entrypoint
├── *Module.java (10 modules)    # SpawnerNotifier, AmethystEsp, LightChunk, BaseFinder,
│                                # StorageEsp, FossilRadar, HashReport, TextOverlay,
│                                # ClusterAnalyzer, MinecartTracker
├── chunk/detect/gui/render helpers (flat, by name prefix)
└── internal/                    # documented obfuscator shims (see notes)
```

## De-obfuscation

The original release was protected with invokedynamic string encryption,
opaque control-flow predicates and junk members. Everything was removed or
made readable; the two intentionally-kept shims are documented in
[docs/DEOBFUSCATION-NOTES.md](docs/DEOBFUSCATION-NOTES.md), which also
describes the pipeline and its automated verification (behavioral equivalence
of the retained gate functions over 300,000 inputs, plus full data-flow
re-verification of every folded class).

The complete original-name -> new-name mapping is in
[docs/CLASS-MAPPING.tsv](docs/CLASS-MAPPING.tsv).

## License

GPL-3.0 — see [LICENSE](LICENSE). Decompiled reconstruction published for
interoperability and security research.
