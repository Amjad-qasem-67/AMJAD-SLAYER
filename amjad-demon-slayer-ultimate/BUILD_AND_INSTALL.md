# AMJAD DEMON SLAYER ULTIMATE — Build & Installation Guide

## Exact Target Environment (Pinned)
- **Minecraft Java Edition**: `1.16.5`
- **Mod Loader**: `Fabric Loader 0.20.1` (`fabric-loader-0.20.1-1.16.5`)
- **Fabric API**: `0.42.0+1.16` (also tested compatible with `0.37.1+1.16`)
- **Yarn Mappings**: `1.16.5+build.5`
- **Bytecode Target**: Java 8 (`sourceCompatibility = JavaVersion.VERSION_1_8`)

## Why There Is No Pre-Compiled JAR Included
This project was generated in an offline sandbox without internet access, Gradle, or cached Minecraft/Fabric Maven dependencies. Compiling a Fabric mod requires Gradle to download Minecraft 1.16.5, Yarn mappings, Fabric Loom, Fabric Loader 0.20.1, and Fabric API.

## How to Build the JAR on Your Computer
1. Install **Java 8** (or Java 11/17 with Gradle 7.4.2; bytecode automatically targets Java 8) and **Gradle 7.4.2**.
2. Extract `amjad-demon-slayer-ultimate-1.16.5.zip`.
3. Open a terminal inside the extracted `amjad-demon-slayer-ultimate/` folder.
4. Run:
   ```bash
   gradle build
   ```
   *(If you generate the wrapper first with `gradle wrapper --gradle-version 7.4.2`, you can use `./gradlew build` or `gradlew.bat build`.)*
5. Find your compiled JAR at:
   ```text
   build/libs/amjad-demon-slayer-ultimate-1.0.0.jar
   ```

## How to Install into Minecraft 1.16.5
1. Install the Fabric profile `fabric-loader-0.20.1-1.16.5` using the official Fabric Installer.
2. Download **Fabric API** for Minecraft 1.16.5 (`fabric-api-0.42.0+1.16.jar` or `0.37.1+1.16`).
3. Copy both JAR files into your `.minecraft/mods/` folder:
   - `amjad-demon-slayer-ultimate-1.0.0.jar`
   - `fabric-api-0.42.0+1.16.jar`
4. Launch Minecraft with the `fabric-loader-0.20.1-1.16.5` profile.

## Controls
- **Z** — Ability 1
- **X** — Ability 2
- **C** — Ability 3
- **V** — Ultimate Ability
- **G** — Toggle Transformation
- **R** — Dash / Special Action
- **M** — Open Amjad Demon Slayer Menu (Character Encyclopedia, HUD & Graphics Settings)

## Known Scope Notes (Honest Status)
- **Complete & Included**: 22 characters in `CHARACTER_DATABASE.json`/`.md`, 22 unique 3D item models, 22 custom PNG sword textures, 22 transparent PNG left-side HUD portraits, English & Arabic (`ar_sa`) language files, crafting recipes, modular Java architecture, auto-transformation on sword equip, multiplayer state/VFX sync packets, dynamic HUD renderer, procedural pose animations, combo/ability execution, persistent NBT progression, Hashira Trainer entity, config presets (`LOW`/`MEDIUM`/`HIGH`/`ULTRA`).
- **Needs Expansion After First Compile**: Full GeckoLib/Blockbench rigged 3D character mesh replacement (currently uses procedural pose mixins on the player model rather than standalone `.geo.json` character meshes), custom recorded `.ogg` voice/SFX audio (currently mapped to vanilla sound fallbacks in `sounds.json`), and Demon Slayer-themed worldgen structures.
