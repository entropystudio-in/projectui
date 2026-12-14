# ProjectUI architecture and implementation plan

## Confirmed product constraints

- Target: Samsung Galaxy Tab S10 Lite (SM-X400), 6 GB RAM, 128 GB storage.
- Product: a native Android home-screen launcher.
- Visual direction: iOS 26-inspired Liquid Glass, adapted to Android rather than attempting to run iOS.
- Priorities: low memory pressure, responsive touch, stable scrolling, restrained animation, tablet-first composition.

## Technology baseline

- Kotlin
- Jetpack Compose + Material 3
- Single-activity app
- AndroidX only for the initial UI foundation
- minSdk 29; target/compile SDK 36
- No dependency injection framework, database, analytics, network stack, or always-running service in the initial milestone.

## Performance rules

1. Do not continuously animate idle UI.
2. Do not keep multiple full-screen blurred layers alive.
3. Prefer translucent fills, gradients, thin borders, and subtle elevation over expensive real-time backdrop blur.
4. Load app icons lazily and cache only appropriately sized bitmaps.
5. Keep app inventory and home layout state separate.
6. Persist user changes asynchronously; keep transient gesture/overlay state in memory.
7. Profile on the actual SM-X400 before increasing blur, shadow, or animation complexity.
8. Treat 60/90/120 Hz as device/display-dependent; never promise a frame rate without measurement.

## UI milestones

### M0 — Foundation (current)
- Native Android application skeleton.
- Tablet-responsive home screen prototype.
- Lightweight glass-like cards with no always-on blur.
- A local Control Centre prototype opened from the home screen.

### M1 — Launcher essentials
- HOME intent and default-launcher onboarding.
- Installed-app discovery and app launching.
- Searchable app drawer.
- Favorites and persistent home layout.

### M2 — Tablet workspace
- Resizable home grid and dock.
- Android AppWidgetHost integration.
- Landscape and portrait layouts.
- Drag, drop, and edit mode.

### M3 — System-style surfaces
- Refined Control Centre appearance.
- Quick settings shortcuts that deep-link to supported Android settings.
- Brightness control only through supported Android APIs and permissions.
- Real wallpaper integration.

### M4 — Polish and validation
- Accessibility and large-screen checks.
- Startup, memory, and frame-time profiling on SM-X400.
- Battery/background-work audit.
- Release build, signing, and installation guide.

## Open-source research and licensing

Research candidates reviewed:

- **Slate** (braniik/slate): MIT-licensed Kotlin + Compose launcher. Its minimal architecture and app/home-screen handling are useful references. We are not copying its source files into this initial scaffold.
- **AndroidX / Jetpack Compose**: use official APIs and documentation for UI and rendering behavior.
- GPL-3.0 launchers such as Kvaesitso and YagniLauncher are useful for feature research, but their code is not copied into this project. Reusing GPL code would require a deliberate GPL-compatible licensing decision.

Before importing any third-party source, record its exact repository, commit, license, files reused, and required notices here.

## Current prototype limitations

The first screen is a visual and interaction foundation, not yet a replacement launcher. The app drawer, actual app launching, third-party widgets, and device-level quick settings are not implemented in M0.
