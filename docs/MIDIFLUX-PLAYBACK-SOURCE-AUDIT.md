# MidiFlux v3.4.2 Playback Source Audit

Date: 2026-12-10

## Imported source inventory

The successful GitHub Actions run #7 (run ID 48568589458) imported **45 Java reference files** from the nested `MidiOke-v3.4.2-sources.zip` into `reference/original-v3.4.2/`.

- 30 files under `com/midioke/app/audio/`
- 15 files under `com/midioke/app/midi/`

These remain reference copies. They have not yet been compiled into the MidiFlux app.

## Verified playback architecture

The recovered implementation follows this path:

1. MIDI bytes are parsed by `MidiParser`.
2. `MidiParser` produces a `ParsedSong`, including event-time and event-data arrays.
3. `SynthEngine.loadSong(ParsedSong)` passes the event arrays to `NativeSynth`.
4. `NativeSynth` forwards them to the JNI library `libmidioke.so`.
5. `SynthEngine` renders stereo PCM and writes it to Android `AudioTrack`.

The original `SynthEngine.java` includes track lifecycle, render-loop, playback, pause, seek, speed, transpose, gain, timing and cleanup logic. The native library must continue loading as `midioke`, and JNI-bound Java classes must retain the package `com.midioke.app.audio`.

## Important gap in the current app bridge

The current app-side `NativeSynth.java` is intentionally simplified. The recovered original wrapper additionally initializes and processes:

- Equalizer
- Clarity
- Reverb
- Chorus
- DynamicsProcessor
- VocalPcmMixer
- StereoBalance
- Mixer channel analysis and gain factors

The full original wrapper must not be copied blindly: it imports `com.midioke.protocol.Protocol` and references the recovered DSP helper classes. The native library name can remain the literal `midioke` to avoid coupling JNI loading to the original protocol class, but the other helper behavior must be restored or deliberately adapted.

## Dependency and decompiler compatibility risks

The parser and audio references are decompiled Java from a Kotlin application. Their imports show dependencies on:

- Kotlin standard library and Kotlin metadata/runtime types
- Kotlin coroutines
- Jetpack Compose UI/runtime/Material 3 classes (some imports contain JADX-generated package aliases such as `p000ui`)
- AndroidX Media3 common, extractor and ExoPlayer classes (some obfuscated constant-holder names need verification)
- Ktor HTTP types used by decompiled metadata/constants
- Zip4j constants/utilities
- Jansi and SLF4J constants/types

Several unusual imports appear to be used only for constants. They should be mapped to the correct library versions or replaced with verified equivalent constants; do not guess their values. Examples found in `MidiParser.java` include references to `PsExtractor.VIDEO_STREAM_MASK`, `WorkQueueKt.MASK`, `InternalZipConstants.ZIP_FILE_SEPARATOR`, `Marker.ANY_NON_NULL_MARKER`, and `AnsiRenderer.CODE_TEXT_SEPARATOR`. The decompiler's `androidx.media3.extractor.p003ts.PsExtractor` package alias also needs correction/verification.

## Integration plan

1. Keep all recovered source copies under `reference/original-v3.4.2/` unchanged as the audit baseline.
2. Port the MIDI model/parser cluster and resolve only verified decompiler aliases.
3. Restore the original native wrapper's DSP pipeline together with its helper classes, preserving JNI names and packages.
4. Port `SynthEngine` and connect parser output to the native renderer and Android `AudioTrack`.
5. Build incrementally in GitHub Actions; do not claim playback works until the APK is installed and tested on-device.
6. Restore ZIP library/index/cache/download behavior as a separate integration milestone, adapting the old download endpoint to the already-selected MidiFlux Vercel Blob backend.

## Current status

- Original native ARM64 and ARMv7 libraries and SoundFont are in the app assets.
- Native initialization smoke-test APK builds successfully.
- 45 original parser/audio Java reference files are now committed.
- Full MIDI parsing/playback integration is **not yet implemented or device-tested**.

MidiFlux remains independent from Mini Karaoke. No Mini Karaoke project files or release assets are changed by this work.
