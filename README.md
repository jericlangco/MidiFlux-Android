# MidiFlux

**Your Music. Your Universe.**

MidiFlux is an independent Android MIDI player project by Jeric Langco.

## Current implementation

- Android application ID: `com.midiflux.app`
- Minimum Android: Android 8.0 (API 26)
- Supported ABIs: `arm64-v8a` and `armeabi-v7a`
- Original recovered native synthesizer libraries and `Classic_Karaoke.sf2` SoundFont are packaged in the app.
- MIDI parser integration for `.mid`, `.midi`, and `.kar` files.
- Individual MIDI file picker, song metadata display, playback controls, and seek bar.
- Offline ZIP archive reader that lists MIDI entries without extracting the entire archive.
- Imported ZIP libraries can be copied into private app storage, indexed by SHA-256, and reopened from the saved-library list.
- ZIP and individual MIDI loading use the same parser and synthesizer playback path.
- Online library downloader fetches a public HTTPS manifest and archive from Vercel Blob, verifies the declared size and SHA-256, and registers the verified archive for offline use.

## Device validation

The current debug build has been tested on a physical Android device. The user confirmed that:

- The online MIDI archive downloads and is saved in the app's private offline library.
- The saved library remains visible after closing and reopening MidiFlux.
- MIDI songs can be listed and played with sound.
- Playback continues to work with the internet connection turned off.

These tests validate the main download-to-offline-playback path. They do not prove that every MIDI file has been tested or that the full original MidiOke audio-effects chain has been restored.

## Audio engine restoration still in progress

The current JNI bridge renders PCM through the recovered native synthesizer. The original MidiOke v3.4.2 post-processing chain is not yet fully integrated. The remaining work includes compatibility-porting and validating the original Chorus, Reverb, Clarity, Equalizer, DynamicsProcessor, VocalPcmMixer, StereoBalance, and Mixer behavior in the correct processing order.

GitHub Actions builds the debug APK and runs MIDI parser regression tests. CI success validates compilation, parser tests, and native-library/SoundFont packaging; it does not replace physical-device audio and performance testing.

Do not treat the current debug build as a release-ready player.

## Online library

The production public Vercel Blob manifest is configured as the app's default online library URL. The app uses a public read-only download flow; no Blob write token is embedded in the APK.

The manifest and archive format, validation rules, and storage behavior are documented in [the Vercel Blob library contract](docs/VERCEL-BLOB-LIBRARY-CONTRACT.md).

## Build

GitHub Actions workflow: [Android CI](.github/workflows/android-ci.yml)

The workflow builds a debug APK, runs unit tests, and verifies that both original native ABI libraries and the SoundFont are packaged.

## Project boundaries

MidiFlux is a separate application and repository. It does not modify or share Mini Karaoke source code, APKs, signing keys, or release workflows.
