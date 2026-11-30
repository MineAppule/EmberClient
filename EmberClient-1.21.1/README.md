# Ember Client — Minecraft Java 1.21.1

A starter Fabric client-side mod with an in-game Ember menu and a small configurable HUD.
It is deliberately legit: it does not add combat cheats, reach changes, aim assistance, or other unfair gameplay features.

## Included in this starter
- Right Shift opens the Ember menu in-game.
- Black/charcoal panel with ember-orange accent.
- Toggleable HUD, FPS counter, coordinates, and keystrokes.
- Fabric client-side mod structure for Minecraft 1.21.1 / Java 21.

## Build
1. Install a JDK 21.
2. Open this folder in IntelliJ IDEA (or another Gradle IDE).
3. Allow Gradle to sync and download dependencies.
4. Run `./gradlew build` (Windows: `gradlew.bat build`).
5. The mod jar will be in `build/libs/`.

Install Fabric Loader for Minecraft 1.21.1 and put the built jar plus Fabric API in `.minecraft/mods`.

## Spotify integration status
The menu currently marks Spotify as setup-required; it does not pretend playback controls work yet.
Real Spotify playback control needs a Spotify Developer app and OAuth authorization for the player's account.
The next implementation step is to add a secure OAuth flow and call Spotify's playback endpoints only when the account has an active Spotify playback device. Never paste a Spotify password or client secret into the mod source.

## Notes
This is a source starter, not a prebuilt/tested release jar. Gradle must resolve the Minecraft/Fabric dependencies on your machine before it can be compiled.
