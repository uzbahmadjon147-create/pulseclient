# Pulse Client — Fabric 1.21.11

A client-side HUD mod inspired by modern Minecraft visual clients.

## Features in this starter release
- FPS counter
- XYZ coordinates
- Keystrokes (WASD, Shift, Space)
- Armor item HUD
- Target HUD when aiming at a living entity
- Active potion/effect count
- Left/right CPS (polling-based click counter)
- Right Shift keybind to open the settings screen
- `/pulse` client command to open the settings screen
- Settings saved to `config/pulseclient.properties`

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader 0.18.1 or newer in the 0.18.x line
- Fabric API 0.141.7+1.21.11
- Java JDK 21
- Gradle 8.14+ (or a compatible Gradle version supported by Loom 1.14)

## Build
Open this folder in IntelliJ IDEA as a Gradle project, let Gradle sync, then run:

```bash
gradle build
```

The distributable mod jar will be in `build/libs/` (choose the jar without `-sources` or `-dev` in its name).

## Install
1. Install Fabric Loader for Minecraft 1.21.11.
2. Put the built `pulse-client-1.0.0.jar` into your Minecraft `mods` folder.
3. Also put the matching Fabric API jar into `mods`.
4. Launch the Fabric 1.21.11 profile.
5. Press **Right Shift** in a world to open the HUD settings (or type `/pulse` in chat).

## Notes
This is a source project, not a prebuilt/verified JAR. Build it with JDK 21 and Gradle first.
The CPS counter is a client-side polling estimate; very rapid clicks can be missed between rendered frames.
