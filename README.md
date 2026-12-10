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

## Important validation status

GitHub Actions builds the debug APK and runs the MIDI parser regression tests. These checks validate compilation, parser behavior on test MIDI data, and packaging of the recovered native libraries and SoundFont.

**Real-device audio playback has not yet been validated.** The native JNI bridge currently uses the raw native renderer; the original post-processing chain (including its effects and mixer helpers) still needs restoration and compatibility testing. Do not treat the current debug build as a release-ready player.

The saved ZIP library feature is implemented, but large-archive performance and persistence should also be tested on a physical Android device.

## Online library

The online library downloader is not connected yet. The planned backend is Vercel Blob, using a public library manifest and a downloadable ZIP archive. The public manifest format and verification rules are documented in [the Vercel Blob library contract](docs/VERCEL-BLOB-LIBRARY-CONTRACT.md). No production Blob URL or manifest has been configured in this repository, so the app does not invent or assume one.

## Build

GitHub Actions workflow: [Android CI](.github/workflows/android-ci.yml)

The workflow builds a debug APK, runs unit tests, and verifies that both original native ABI libraries and the SoundFont are packaged.

## Project boundaries

MidiFlux is a separate application and repository. It does not modify or share Mini Karaoke source code, APKs, signing keys, or release workflows.
