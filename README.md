# MidiFlux

**Your Music. Your Universe.**

MidiFlux is an independent Android MIDI player project by Jeric Langco.

## Project goals

- Play standard MIDI files: `.mid`, `.midi`, and `.kar`
- Preserve the recovered native SoundFont 2 synthesis engine
- Offline-first playback
- Browse and play MIDI entries inside ZIP archives
- Fast song indexing and persistent library caching
- Duplicate detection, favorites, and playlists
- Optional online MIDI collection downloads

## Android compatibility

- Minimum Android: Android 8.0 (API 26)
- Application ID: `com.midiflux.app`
- ABIs: `arm64-v8a` and `armeabi-v7a`

## Native engine integration

The repository now contains the recovered MidiOke v3.4.2 native engine binaries under Android's standard `jniLibs` paths, plus the original `Classic_Karaoke.sf2` SoundFont asset.

The JNI bridge classes deliberately retain their original package names under `com.midioke.app.audio`. This is required by the JNI symbols exported by `libmidioke.so`; it does not change MidiFlux's application ID or user-visible branding.

The launcher currently performs a native initialization smoke test: it loads `libmidioke.so`, copies the SoundFont to app-private storage, initializes the synthesizer, and asks the native engine to load the SoundFont. This is an integration checkpoint, not yet a playable MIDI app.

## Remaining playback work

- Restore or reconstruct the compatible MIDI parser and event conversion layer
- Connect parsed MIDI events to the native synthesizer
- Implement the Android audio output/render loop and lifecycle handling
- Validate playback, seeking, tempo, channel controls, and cleanup on-device
- Restore the original ZIP library, indexing, caching, and download flow

The recovered archive is a partial decompilation and does not contain the original Gradle project. Rebuild and runtime compatibility must be tested incrementally rather than assumed.

## Build

The GitHub Actions workflow is located at `.github/workflows/android-ci.yml`. It builds a debug APK and verifies that both original native ABI libraries and the SoundFont are packaged.

## Project boundaries

MidiFlux is a separate application and repository. It does not modify or share Mini Karaoke source code, APKs, signing keys, or release workflows.
