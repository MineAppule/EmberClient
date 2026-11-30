# Ember Client — Minecraft 1.21.1

A client-side Fabric mod prototype focused on a charcoal-and-ember-orange interface.

## Included in this starter build
- Ember branding on the Minecraft title screen
- Right Shift opens the Ember ClickGUI
- Module toggle interface
- FPS and XYZ HUD overlay
- Fabric 1.21.1 / Java 21 project setup
- GitHub Actions build workflow

This is an early foundation, not a complete Lunar Client replacement. The module list currently contains basic UI toggles; additional features such as draggable HUD editing, CPS, ping, keystrokes, cosmetics, Spotify integration, and persistent settings still need implementation.

## Build
Use Java 21 and Gradle 8.10.2:
`gradle clean build`

The mod jar is generated in `build/libs/`.
