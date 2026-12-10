# MidiFlux

**Your Music. Your Universe.**

MidiFlux is an independent Android MIDI player project by Jeric Langco.

## Project goals

- Play standard MIDI files: `.mid`, `.midi`, and `.kar`
- Native SoundFont 2 (`.sf2`) synthesis
- Offline-first playback
- Browse and play MIDI entries inside ZIP archives
- Fast song indexing and persistent library caching
- Duplicate detection, favorites, and playlists
- Optional online MIDI collection downloads

## Android compatibility

- Minimum Android: Android 8.0 (API 26)
- Application ID: `com.jericlangco.midiflux`
- Initial ABIs: `arm64-v8a` and `armeabi-v7a`

## Planned audio architecture

- Kotlin application layer
- C++ native layer connected through JNI
- FluidSynth as the planned SoundFont synthesizer
- Oboe as the planned Android audio output layer
- CMake and Android NDK for native builds

FluidSynth and Oboe are not integrated yet. Their versions, licenses, ABI compatibility, and build configuration will be reviewed before adoption.

## Current development status

The initial Android project scaffold is committed. It includes:
- Android application module and manifest
- Kotlin launcher activity
- C++ JNI bridge
- CMake native library configuration
- GitHub Actions debug-build workflow

The current screen is a foundation test, not a finished MIDI player. Actual MIDI playback and SoundFont support are future milestones.

## Build

The GitHub Actions workflow is located at `.github/workflows/android-ci.yml`. It builds a debug APK and uploads it as the `MidiFlux-debug` artifact.

## Project boundaries

MidiFlux is a separate application and repository. It does not modify or share Mini Karaoke source code, APKs, signing keys, or release workflows.
