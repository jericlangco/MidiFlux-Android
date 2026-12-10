# MidiOke v3.4.2 recovery findings for MidiFlux

This document records the recovered reference material and constraints for the authorized MidiFlux conversion. MidiOke is a technical reference only; MidiFlux remains a separate application.

## Recovered archive

The recovered GitHub Actions artifact contains `all-files.zip`, which contains:
- `MidiOke-v3.4.2-sources.zip`
- `MidiOke-v3.4.2-native.json`
- `MidiOke-v3.4.2-report.json`

The source archive is a JADX 1.5.6 decompilation, not the original Android Studio/Gradle project and not the original APK. The report records 20,664 decompiled Java files and decompiler errors. There are 269 classes under `com.midioke.app`.

The archive includes Android resources, assets, a SoundFont, and native libraries. It does not include the original Gradle project metadata or Kotlin source files.

## Original app metadata

- Original application ID/package: `com.midioke.app`
- Original version: `3.4.2` (versionCode 58)
- Minimum Android: API 26
- Target Android: API 34
- Main app implementation: Kotlin/Jetpack Compose, decompiled to Java

## Audio engine and JNI compatibility

The archive includes:
- `resources/lib/arm64-v8a/libmidioke.so`
- `resources/lib/armeabi-v7a/libmidioke.so`
- `resources/assets/soundfonts/Classic_Karaoke.sf2`

The native library exports JNI entry points named for `com.midioke.app.audio.NativeSynth`. The decompiled `NativeSynth` and `OfflineMidiSynth` classes load the library using the `midioke` protocol constant.

Therefore, changing the Android application ID to `com.midiflux.app` must not blindly rename the internal JNI class package. A compatibility package or a deliberate native JNI bridge is required until the engine is migrated safely. The Android application ID can be independent from the internal implementation package.

## Current MidiFlux repository state

The requested application ID `com.midiflux.app` is now set in the Android scaffold, and the launcher activity has moved to that namespace. The Android CI build succeeds for this scaffold.

Important: the current scaffold APK is an engineering build only. It is not yet the converted MidiOke player and must not be represented as feature-complete.

## Required reconstruction work

1. Reconstruct and validate the Android Gradle configuration from the decompiled app's actual dependency metadata.
2. Determine which decompiled app classes can compile as-is and identify references to R8-obfuscated dependency symbols that need source-level reconstruction.
3. Integrate the recovered original native engine and SoundFont with JNI compatibility preserved.
4. Migrate the app UI and library modules in controlled groups, changing user-visible MidiOke branding to MidiFlux.
5. Rebuild and verify MIDI parsing, playback, ZIP library indexing, duplicate detection, offline access, and online library download behavior before calling the APK functional.

Do not replace the original playback engine with the experimental FluidSynth scaffold. Do not modify Mini Karaoke.
