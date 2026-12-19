# Channelbox 2500N

Android TV concept based on the Channelbox IPTV player, with an original early-2000s Sky Digital-inspired interface and a Java ME game library.

## Current prototype
- Landscape Android TV launcher with D-pad-focusable menu.
- Blue Sky-style navigation and grey information panel.
- Interactive Games library with local document import for .JAR/.JAD files.
- Best-effort hand-off of an imported archive to an installed Android app through ACTION_VIEW.

## Scope and limitations
This repository is a clean prototype, not a fork of Axon07/Channelbox yet. The upstream repository is public but this connected GitHub account has read permission only. The current screen is a starter UI and does not yet include Channelbox's IPTV, EPG, or player code.

The JAR hand-off depends on Android intent registrations on the device. A reliable integrated J2ME runtime requires a reviewed integration with J2ME-Loader, including dependency/build approach, lifecycle, storage permissions, and TV remote mapping. No proprietary Pace firmware is included; Pace2500N-MiSTer is used only as visual and interaction inspiration.

## Build
Open in Android Studio with Android Gradle Plugin 8.7.3, Kotlin 2.0.21, and JDK 17. Run the app configuration on an Android TV device or emulator.

## References
- Channelbox: https://github.com/Axon07/Channelbox (GPL-3.0).
- Pace2500N-MiSTer: https://github.com/retrorepair/Pace2500N-MiSTer.
- J2ME-Loader: https://github.com/nikita36078/J2ME-Loader (Apache-2.0).
