# Nimmerland: Containment Breach

**An experimental NeoForge port of Cobblemon MissingNo, created for the Nimmerland ecosystem.**

[![Minecraft](https://img.shields.io/badge/Minecraft-1.21.1-62B47A)](https://www.minecraft.net/)
[![NeoForge](https://img.shields.io/badge/NeoForge-21.1.265-orange)](https://neoforged.net/)
[![Cobblemon](https://img.shields.io/badge/Cobblemon-1.8.4-blue)](https://cobblemon.com/)
[![Mega Showdown](https://img.shields.io/badge/Mega%20Showdown-1.4-purple)](https://github.com/eslithquinn-ux/Nimmerland-Containment-Breach/blob/main/PORT-NOTES.md)
[![Status](https://img.shields.io/badge/status-experimental%20alpha-red)](PORT-NOTES.md)
[![License](https://img.shields.io/badge/license-MIT-lightgrey)](LICENSE)

> [!WARNING]
> **Experimental alpha. Not recommended for public or production SMP deployment.** Compilation and packaged-resource checks are not equivalent to successful in-game tests. Some features from the original mod are not yet ported.

## Overview

**Nimmerland: Containment Breach** is an unofficial adaptation of [Cobblemon MissingNo by SnKDaisuke](https://www.curseforge.com/minecraft/mc-mods/cobblemon-missingno). The goal is to preserve MissingNo's unusual presence in Cobblemon while adapting the content to a modern **Minecraft 1.21.1 / NeoForge** environment and **Mega Showdown 1.4**.

This repository contains the port's source code, MissingNo species data and assets, custom Mega Stones, and the groundwork for Mega Evolution integration. It is an independent project with the mod ID `missingno`.

## Included in the alpha

- **Two species entries:** MissingNo and MissingNo Administrator.
- **Mega Evolution data:** Separate Mega Stone items and transformations for the two variants.
- **Cobblemon held-item mappings:** Native held-item scripts and Java remaps for Mega Showdown integration.
- **Models and animations:** Regular and Mega models, posers, resolvers, and animation assets.
- **Shiny appearances:** Additional RGB-inverted shiny textures and shiny resolver variations.
- **Original move resources:** The `erreur404` and `outofboundexception` move scripts are retained as assets, although their Java registration has not yet been ported.

These are **included resources and implementation work**, not a guarantee that every feature works correctly in game.

## Compatibility

| Component | Target |
| --- | --- |
| Minecraft | **1.21.1** |
| Mod loader | **NeoForge 21.1.265** |
| Java | **21** |
| Cobblemon | **1.8.4** |
| Mega Showdown | **1.4.x** |
| Port version | **0.2.8-alpha** |

NeoForge, Cobblemon, and Mega Showdown are required dependencies. Install the same version of this mod on **both client and server**.

Nimmermore is **not a required dependency**. This mod is intentionally standalone so the two projects can coexist.

## Installation and testing

1. Set up a compatible Minecraft 1.21.1 / NeoForge environment with Cobblemon 1.8.4 and Mega Showdown 1.4.x.
2. Obtain a compiled **0.2.8-alpha** JAR, either from a successful GitHub Actions build artifact or by building the repository locally.
3. Remove any older Containment Breach JAR from the `mods/` folder. **Do not load two versions at once.**
4. Place the compiled JAR in the `mods/` folder on both the client and server.
5. Start a **test instance**, not a live public server.
6. Verify both MissingNo variants, their respective Mega Stones, models, shiny appearances, and transformations in and out of battle. Check whether Pokémon revert correctly after Mega Evolution and retain their held items.

If anything fails, save the **client and server `latest.log`** files along with the exact installed mod versions.

> [!NOTE]
> The root `Containment-Breach.zip` is a repository artifact. For mod installation, use a **compiled JAR** from the build output rather than assuming a ZIP file belongs in `mods/`.

## Known limitations

As of **0.2.8-alpha**:

- Original custom move **Java registration** has not been fully ported.
- Administrator-specific combat and stat overrides are not fully ported.
- Original commands and configurable wild-spawn toggles are not fully ported.
- **Natural spawning is disabled** in the included spawn pool pending a working toggle system.
- The administrator's Mega Stone is omitted from the Creative tab, but **this is not security or permission enforcement**.
- Mega Evolution integration has packaging and compatibility checks, but **actual gameplay validation is still pending**.

Please do not treat a successful build as confirmation of working gameplay or safe deployment.

## Building from source

This project uses **Gradle**, **Java 21**, and the NeoForge ModDev plugin.

With Gradle 8.10.2 available, run:

```bash
gradle build --no-daemon
```

The compiled JAR is written to:

```text
build/libs/
```

GitHub Actions also runs a build on pushes to `main` and can be launched manually via `workflow_dispatch`. Its verification step checks that critical assets, species, held-item mappings, Mega Stone definitions, and compatibility metadata are present in the generated JAR.

**Those automated checks do not replace in-game testing.**

## Project structure

```text
src/main/java/                           NeoForge item registration and Mega integration
src/main/resources/assets/missingno/      Models, animations, textures, language files
src/main/resources/data/missingno/        Species, Mega forms, held items, moves, spawn data
src/main/resources/data/mega_showdown/    Mega Stone item tag
.github/workflows/build.yml              Build and package-integrity checks
PORT-NOTES.md                             Port history and compatibility notes
CREDITS.md                                Original author and adaptation acknowledgements
LICENSE                                   MIT license
```

## Reporting issues

When opening a GitHub issue, please include:

- The exact Containment Breach version and relevant dependency versions.
- Whether the problem occurs on the client, dedicated server, or both.
- Steps to reproduce the issue.
- Expected versus actual behavior.
- Relevant `latest.log` excerpts (remove sensitive information before uploading).
- Screenshots where visuals or models are affected.

[Report an issue](https://github.com/eslithquinn-ux/Nimmerland-Containment-Breach/issues)

## Credits and license

**Original mod:** [Cobblemon MissingNo](https://www.curseforge.com/minecraft/mc-mods/cobblemon-missingno) by **SnKDaisuke**.

**Unofficial port and adaptations:** **Nimmerland**, including NeoForge registration, updated Mega Showdown mappings, and RGB-inverted shiny art variants derived from the original assets.

The original work is under the **MIT License**. See [LICENSE](LICENSE) and [CREDITS.md](CREDITS.md) for attribution and license details.

This is an **unofficial** community port, not an official release of the original project.

---

*Some anomalies refuse to stay contained.* ✦
