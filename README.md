# Autocraft - Minecraft Forge Mod

## Overview

Autocraft is a Minecraft Forge mod for Minecraft 1.20.1. This is a modding project that extends vanilla Minecraft functionality using the Forge mod loader framework. The project is in early development stages with the core Forge mod infrastructure already configured and building successfully.

The mod uses Forge version 47.2.0 and produces a compiled JAR file (`autocraft-1.0.jar`) that can be loaded into a Minecraft client or server running Forge.

## User Preferences

Preferred communication style: Simple, everyday language.

## System Architecture

### Build System
- **Gradle with ForgeGradle Plugin**: The project uses ForgeGradle, which is the standard build tool for Forge mods. It handles all the complex work of decompiling Minecraft, applying Forge patches, and reobfuscating the final mod JAR.
- **Java 17**: Required runtime for Minecraft 1.20.1. The project uses Temurin JDK 17.

### Build Pipeline
The build process follows Forge's standard pipeline:
1. **Binary Patching**: Applies Forge's patches to vanilla Minecraft using the binarypatcher tool
2. **Access Transformers**: Modifies private/protected Minecraft classes to be accessible to mods
3. **Compilation**: Compiles mod source code against the patched Minecraft
4. **Reobfuscation**: Converts human-readable names back to obfuscated names so the mod works at runtime

### Project Structure
- `build/` - All build output and intermediate files (generated, don't edit)
- `build/libs/` - Final compiled mod JAR goes here
- `src/` - Source code directory (where mod code should be written)
- `src/main/java/` - Java source files
- `src/main/resources/` - Assets, models, textures, and mod metadata

### Mod Identity
- **Mod ID**: `autocraft`
- **Version**: 1.0
- **Target**: Minecraft 1.20.1 with Forge

## External Dependencies

### Minecraft Forge Toolchain
- **Forge 1.20.1-47.2.0**: The mod loader that allows mods to hook into Minecraft
- **MCP Mappings (20230612.114412)**: Human-readable names for Minecraft's obfuscated code
- **Binary Patcher 1.1.1**: Applies Forge patches to vanilla Minecraft JAR
- **Access Transformers 8.2.1**: Makes private Minecraft code accessible to mods

### Runtime Requirements
- **Minecraft 1.20.1**: Base game installation required
- **Forge Mod Loader**: Must be installed in Minecraft to load the mod
- **Java 17**: Required by Minecraft 1.20.1

### Build Commands
- `./gradlew build` - Compile and package the mod
- `./gradlew runClient` - Launch Minecraft with the mod for testing
- `./gradlew runServer` - Launch a Minecraft server with the mod