# ProjectUI

An Android tablet launcher prototype with an iOS 26-inspired visual language.

## Target device

- Samsung Galaxy Tab S10 Lite (SM-X400)
- 6 GB RAM / 128 GB storage
- Android (One UI)

## Product principles

1. Smoothness and memory discipline take priority over decorative effects.
2. Native Android launcher behavior; this is not an iOS port, firmware, or kernel.
3. Tablet-first layouts that adapt to available width and orientation.
4. Liquid-glass-inspired surfaces are progressive enhancement, never a requirement for core UI.
5. Keep the app offline-first and avoid unnecessary background services.

## Current status

The first commit establishes the native Kotlin + Jetpack Compose application skeleton and a lightweight home-screen prototype. App discovery, launching, widget hosting, persistent layout, and real system controls are planned follow-on milestones.

## Open in Android Studio

Open the repository as a Gradle project. Use JDK 17 or newer and install Android SDK 36. Then sync and run the `:app` configuration on a device or emulator.

The Gradle 9.3.1 wrapper is included. The first Android Studio sync/build on the target device is still pending.

## Research notes

See [ARCHITECTURE.md](ARCHITECTURE.md) for the implementation plan and open-source research notes.
