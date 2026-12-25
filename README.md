<p align="center"><img src="docs/aura-logo.png" width="200" alt="AURA logo" /></p>

# AURA

**Your music. On your phone. Streaming when you want it.**

AURA is a personal Android music player for the songs already stored on a phone. Since 2.0 it can also browse and stream the free Audius catalogue. A restrained interface, dark or light, puts album artwork and playback first.

<p>
  <img src="docs/screenshots/01-home.jpg" width="220" alt="AURA home screen">
  <img src="docs/screenshots/04-library.jpg" width="220" alt="AURA local music library">
  <img src="docs/screenshots/07-now-playing.jpg" width="220" alt="AURA now-playing screen">
</p>

`Android` · `Java` · `Media3`

[Try a test APK](https://github.com/nitish496/AURA/releases) · [Build from source](#build) · [Privacy review](docs/PRIVACY_REVIEW.md)

## Why I built it

I wanted an offline player for college, using my own local music library. I also wanted to learn by building an idea I cared about, rather than only following tutorials or attending hackathons. AURA has evolved through daily listening, feedback, and repeated refinements. Development is AI-assisted; the project documents tested behavior honestly instead of claiming every problem is solved.

## What makes it useful

- Real on-device library: songs, albums, artists, downloaded audio in shared storage, and local playlists.
- Search across song, artist, and album metadata, with artwork on results.
- An artwork-led Home screen with recent listening, mixes built from what you play, and a sideways shelf of liked songs.
- Optional streaming from [Audius](https://audius.co): browse, search, and save songs to your library. No account needed.
- Lyrics, from tags inside the file first and then from LRCLIB.
- Full and mini players with seeking, queue editing, shuffle and repeat.
- Adjustable crossfades (up to 12 seconds) and metadata-based autoplay that avoids recent repeats.
- Tap-to-select mood mixes based on songs you assign. This is not AI mood classification.
- A sleep timer from 1 to 120 minutes, or until the end of the song.
- An equaliser, playback speed, and optional loudness normalisation.
- Cover-derived player and widget colours, with neutral dark colours when real artwork is unavailable.
- Configurable home-screen music widgets and Android media notifications.
- Spatial audio is left to Android, which may apply it to compatible multichannel files; no promise of Atmos decoding for every file.
- Sampled cover decoding, memory and disk caching, upcoming-cover preparation, and a logo startup screen.

## Privacy and offline scope

The app requests access to local audio. Songs on the phone play without a connection. Since 2.0 the app also has Internet permission, for the Audius catalogue and for LRCLIB lyrics; a lyrics lookup sends the song's title, artist, album and length, including for songs stored on the phone. There is no account, hosted backend, advertising or analytics. Artwork and playlists stay in app storage. [The privacy review](docs/PRIVACY_REVIEW.md) lists every host and what it receives. Songs are not bundled with this repository; privately stored streaming-service downloads cannot be read as ordinary audio files.

## Install

Download the debug APK from [Releases](https://github.com/nitish496/AURA/releases). It is a testing build, not a Google Play production release. Allow audio access when prompted. Keep your files in shared Music or Download storage; use Settings → Rescan library when needed. Updates retain saved data when installed over the existing app with the same signing key. Uninstalling removes app preferences.

## Build

Requirements: JDK 17, Android SDK 35, Android Build Tools 35.0.0. Open this repository in Android Studio, configure your SDK through `local.properties`, then run:

```sh
./gradlew :app:assembleDebug :app:lintDebug
```

The logic tests run without the Android SDK. They need JDK 17 and download a few test jars the first time; see [scripts/README.md](scripts/README.md):

```sh
scripts/run-logic-tests.sh
```

The private development signing key is not published. Your own build uses Android Studio's standard local debug key. A differently signed build cannot replace the published APK without uninstalling it first.

## Project structure

- `app/src/main/java/dev/lilt/player/`: native screens, local library, streaming, playback service, artwork, search, queue rules and widgets.
- `app/src/main/res/`: logo, icons, themes and widget layouts.
- `tests/`: plain-Java logic tests.
- `scripts/`: logic-test runner, type-check without the SDK, and CI screenshots.
- `design/`: prototype, logo sources and design tokens.
- `docs/`: architecture, design, privacy review, screenshots and release history.

Stack: Java 17, native Android views, MediaStore, AndroidX Media3. Minimum Android 8/API 26. Current compile/target SDK 35; Android 16 compatibility testing is still pending.

## Verification and current limits

The current source builds and passes lint with no errors. All 46 plain-Java logic test classes pass. Focused Android 15 emulator checks cover navigation, Search, crossfades, the queue, restoring the queue after the app is killed, and the Compact widget. The author's phone feedback on 1.x reports nearly instant loading; there is no measured before/after benchmark. Intermittent phone crashes, long listening stability and physical-output crossfade smoothness still need regression testing. Notification styling and spatial features vary by device.

## Release history

See [the documented timeline](docs/RELEASE_HISTORY.md). Earlier stages are described from saved records; they are not fabricated Git commits or reconstructed source releases. This repository starts with the preserved source of version 1.23; the current source is version 2.0.0.

## AURA Deck widget

Add **AURA Deck** from your launcher’s Widgets menu. Its rounded artwork-themed layout has title and artist, Previous/Next, play/pause, and configurable themes. Tap the cover to play or pause. With no artwork the background is black. It resizes horizontally and vertically; existing Compact and Player widgets remain available. Artwork is stationary: rotation and drag-to-seek are not implemented. No bit-perfect or audio-format claims are displayed.

## Contributions welcome

We welcome contributions: bug fixes, performance improvements, accessibility, tests, and design refinements. Please open an issue to discuss substantial changes, then submit a focused pull request with testing notes.

Report a bug with the app version, Android version, device model and reproduction steps. Do not include private songs or personal logs. No open-source licence has been selected yet; public visibility alone does not grant reuse rights.
