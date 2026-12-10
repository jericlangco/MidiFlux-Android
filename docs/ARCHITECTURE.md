# MidiFlux Architecture

## Product identity
- Application: MidiFlux
- Package: com.jericlangco.midiflux
- Minimum Android: 8.0 (API 26)
- Initial strategy: offline-first MIDI playback

## Planned audio stack
- Kotlin application layer
- JNI bridge between Kotlin and native C++
- FluidSynth candidate for SoundFont 2 MIDI synthesis
- Oboe candidate for low-latency Android audio output
- CMake for native compilation

FluidSynth and Oboe are planned dependencies, not yet integrated in this initial scaffold. Their versions, licenses, ABI support, and build configuration must be reviewed before integration.

## Planned modules
- MidiEngine: playback lifecycle and MIDI event handling
- SoundFontManager: load, validate, and select SF2 files
- AudioOutput: native audio stream and output lifecycle
- MidiParser: inspect MIDI metadata
- ZipLibrary: list and read MIDI entries inside ZIP archives
- LibraryIndexer: index songs and maintain cache
- SongDeduper: identify duplicate library entries
- DownloadManager: download online collections
- PlaylistManager: favorites and playlists

## Development milestones
1. Buildable Android and JNI foundation
2. Native SoundFont synthesizer integration
3. MIDI file playback and transport controls
4. ZIP archive indexing and direct-entry playback
5. Offline library cache and duplicate handling
6. Online collection downloads
7. Device testing and release preparation

## Safety and project boundaries
MidiFlux is independent from Mini Karaoke. No Mini Karaoke source, APK, signing key, or release workflow is part of this repository.
