# MidiFlux native playback compatibility audit

Date: 2026-12-10

## Result

The recovered MidiOke v3.4.2 native playback engine is present in the recovered source archive and can be carried into MidiFlux without changing its JNI class names. The Android application ID `com.midiflux.app` does not itself require renaming the native bridge's Java packages.

## Native files recovered

- `lib/arm64-v8a/libmidioke.so` — 425,464 bytes
- `lib/armeabi-v7a/libmidioke.so` — 311,816 bytes
- `assets/soundfonts/Classic_Karaoke.sf2` — 18,371,156 bytes

The native library imports Android system libraries `liblog.so`, `libm.so`, `libdl.so`, and `libc.so`. The original native archive includes ARM64 and ARM32 variants.

## JNI compatibility constraint

The native library exports JNI entry points under these exact class paths:

- `com.midioke.app.audio.NativeSynth`
- `com.midioke.app.audio.OfflineMidiSynth`

The exported functions include setup, event loading/replacement, rendering, seeking, position, SoundFont loading, quality/polyphony/drum controls, channel gain, guide channel, speed, transpose, and release.

Therefore:

1. Keep the JNI-facing classes in package `com.midioke.app.audio` unless the native library is deliberately rebuilt or its JNI symbols are adapted.
2. Keep the protocol class at `com.midioke.protocol.Protocol` while importing the recovered classes unchanged.
3. The recovered `Protocol.QR_SCHEME` is `midioke`; `NativeSynth` and `OfflineMidiSynth` call `System.loadLibrary(Protocol.QR_SCHEME)`. Android therefore expects the shared library filename `libmidioke.so`.
4. Rebranding user-visible text does not require renaming these internal JNI package paths or the native library filename.
5. The Android `applicationId` can remain `com.midiflux.app`; do not confuse it with the Java package used by JNI.

## Existing MidiFlux scaffold warning

The current experimental scaffold uses a different FluidSynth bridge (`libfluidsynth.so` + `libmidiflux.so`) and does not yet load the recovered MidiOke engine. It must not be treated as the converted player.

The scaffold's native registration code currently looks up `com/jericlangco/midiflux/MainActivity`, while the current Kotlin activity declares package `com.midiflux.app`. That is a class-path mismatch in the experimental bridge and should be removed when the original engine integration replaces the scaffold. It is not a reason to rename the original MidiOke JNI classes.

## Required integration sequence

1. Add the original `libmidioke.so` files under `app/src/main/jniLibs/arm64-v8a/` and `app/src/main/jniLibs/armeabi-v7a/`.
2. Add `Classic_Karaoke.sf2` under the app assets and preserve the exact file contents.
3. Restore the original JNI-facing Java/Kotlin bridge classes and their helper dependencies, retaining the package names above.
4. Ensure the library is loaded as `midioke` and provide a valid filesystem path for SoundFont loading.
5. Reconstruct the MIDI parser and playback/audio output pipeline around the original bridge.
6. Build and run a focused playback test before restoring broader UI/library features.

## Scope and verification limits

This audit verifies the recovered native binary files, their exported JNI symbol names, the SoundFont asset, and the decompiled Java loading behavior. It does not yet prove that the entire decompiled app can be rebuilt: the recovered archive has partial JADX output and does not contain the original Gradle project or complete Kotlin source. A real APK playback test is still required.


## Asset import automation

The repository now includes `.github/workflows/import-original-native-assets.yml`. It downloads the public recovery release asset, verifies its SHA-256 against the recorded archive digest, and imports only the two original ABI-specific `libmidioke.so` binaries plus `Classic_Karaoke.sf2` into the standard Android source locations. It does not copy the decompiled application wholesale or change the experimental launcher. The workflow runs on manual dispatch or a change to this audit document.


The importer uses the GitHub Contents API directly rather than checking out the repository, because this repository's SHA-256 Git object format is incompatible with the default SHA-1 Git client used by the standard checkout action.
