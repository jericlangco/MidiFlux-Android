# MidiOke v3.4.2 dependency reconstruction notes

The recovered JADX source archive includes library version markers under `resources/META-INF`. These are useful evidence for reconstructing Gradle dependencies, but are not a complete Gradle dependency lockfile.

## Recovered AndroidX / Jetpack versions

- Activity / Activity Compose / Activity KTX: 1.9.2
- Compose UI, Foundation, Animation, Material icons/ripple: 1.7.0
- Compose Runtime: 1.7.1
- Material 3: 1.3.0
- Core / Core KTX: 1.13.1
- Lifecycle family: 2.8.6
- WorkManager runtime / KTX: 2.9.1
- Room runtime / KTX: 2.5.0
- Media: 1.7.0
- RecyclerView: 1.3.0
- DocumentFile: 1.0.1
- ExifInterface: 1.3.6
- Graphics Path: 1.0.1
- Profile Installer: 1.3.1
- SavedState: 1.2.1
- SQLite: 2.3.0

## Recovered Kotlin ecosystem versions

- kotlinx-coroutines Android / core / JDK8: 1.8.1
- Kotlin metadata on app classes: Kotlin 2.0.0

## Important missing information

The archive has no original `settings.gradle`, `build.gradle`, version catalog, Gradle wrapper, or original Kotlin source. The version markers only cover libraries that publish those metadata files. They do not fully identify all direct dependencies, compiler plugins, build features, signing configuration, or custom repositories.

The JADX report records a partial decompilation with 344 errors across 20,664 Java outputs. Many decompiled app classes contain compiler-generated Compose and Kotlin coroutine structures and references to relocated/obfuscated library symbols. A blanket Java compile of all extracted sources is not a reliable reconstruction strategy.

## Conversion strategy

1. Rebuild a minimal native audio compatibility layer first, retaining the original internal JNI package expected by `libmidioke.so`.
2. Reconstruct app modules in groups, using the dependency versions above as evidence and verifying each dependency against actual imports and resource metadata.
3. Port original Kotlin-oriented app behavior into maintainable Kotlin where decompiled Java is incomplete or invalid.
4. Only then replace visible MidiOke branding with MidiFlux throughout the UI, resources, notifications, settings, and legal/about screens.
5. Run Android CI after each coherent milestone and perform device-level playback/library tests before release.

Do not treat a successful build of the current experimental scaffold as proof that the original player has been ported.
