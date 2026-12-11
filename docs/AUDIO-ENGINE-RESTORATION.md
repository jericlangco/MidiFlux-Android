# MidiFlux audio-engine restoration

## Goal

Restore the MidiOke v3.4.2 PCM processing behavior in MidiFlux while retaining the already validated MIDI parser, native synthesizer bridge, SoundFont, AudioTrack renderer, and offline ZIP library.

## Verified current state

- `SynthEngine` calls `NativeSynth.render(...)` and writes the resulting interleaved stereo PCM to Android `AudioTrack`.
- The current `NativeSynth.render(...)` implementation calls only the JNI `renderRaw(...)` function.
- The original v3.4.2 `NativeSynth.render(...)` applies this processing order after native rendering:
  1. Chorus
  2. Reverb
  3. Clarity
  4. Equalizer
  5. DynamicsProcessor
  6. VocalPcmMixer (only when active)
  7. StereoBalance
- Original event loading also clears effect tails, resets per-song dynamics state, analyzes MIDI channel roles through Mixer, and waits for vocal-mix preparation before loading native events.
- The original processor source files in `reference/original-v3.4.2` are decompiler output from Kotlin. Several directly depend on Compose runtime state, Kotlin synthetic helpers, and obfuscated AndroidX/Media3 symbols. They are reference material, not drop-in Java source files for the current app.

## Porting approach

Implement the processors as MidiFlux-owned Java DSP components. Do not copy decompiler scaffolding or add the original app's complete Compose/UI dependency graph just to compile audio processing code.

Keep the JNI-facing `com.midioke.app.audio.NativeSynth` class and native method signatures unchanged. Its public methods remain the compatibility boundary for `libmidioke.so`.

Port in small, independently testable stages:

1. Establish a stereo signed-16-bit PCM processor contract and deterministic unit-test fixtures.
2. Port the simpler stateless/configurable stage (StereoBalance) and validate channel behavior and clipping.
3. Port Chorus and Reverb with explicit sample-rate initialization and resettable delay state.
4. Port Clarity and the 10-band Equalizer with stable filter state and bounded output.
5. Port DynamicsProcessor with per-song reset and bounded look-ahead/buffer behavior.
6. Port Mixer analysis and channel gain behavior, keeping guide-channel behavior consistent.
7. Port VocalPcmMixer only after its source asset/decoder/alignment dependencies are audited; it must remain inactive when no compatible vocal track is available.
8. Wire the full chain into `NativeSynth.render` in the original order, and reset tails/state on load and seek as the original engine does.

## Safety and acceptance criteria

- Never change native JNI method names/signatures or move JNI classes out of their existing package.
- Do not change the SoundFont, native libraries, MIDI parser, ZIP downloader, manifest URL, or archive storage contract as part of the DSP port.
- Process the existing interleaved stereo PCM buffer in place; avoid allocations in the real-time render loop.
- Clamp all output to signed 16-bit PCM and guard against NaN/infinite filter state.
- Keep effect enable/level/preset state separate from UI until the DSP behavior is validated.
- Add unit tests for bypass identity, impulse response bounds, channel isolation, clipping, state reset, and deterministic repeated renders where applicable.
- Run Android CI after each small integration step.
- A successful CI build is not sufficient: verify sound quality, seeking, pause/resume, long playback, CPU load, and absence of glitches on the user's Android device before calling the restored chain complete.

## Current status

The current app has working basic native MIDI playback and the user has confirmed online download, offline library persistence, and offline MIDI playback on a physical device. The full original post-processing chain is not yet restored or device-validated.
