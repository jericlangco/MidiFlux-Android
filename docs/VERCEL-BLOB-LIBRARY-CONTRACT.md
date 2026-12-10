# MidiFlux online library — Vercel Blob contract

This document defines the read-only public download format for the future MidiFlux online library client.

## Hosting layout

Upload two public objects to Vercel Blob:

1. A small JSON manifest, for example `midiflux-library.json`.
2. A ZIP archive containing `.mid`, `.midi`, and/or `.kar` entries.

The Android app will only read these public URLs. A Vercel Blob write token must never be embedded in the APK or committed to this repository. Uploads and library publishing remain an administrator-side operation.

## Manifest format

The manifest is UTF-8 JSON with this shape:

```json
{
  "schemaVersion": 1,
  "libraryName": "MidiFlux MIDI Library",
  "libraryVersion": "1",
  "archiveUrl": "https://<public-blob-host>/<archive>.zip",
  "archiveSizeBytes": 123456789,
  "archiveSha256": "<64-character-lowercase-sha256>"
}
```

Field requirements:

- `schemaVersion`: integer, currently `1`.
- `libraryName`: non-empty display name.
- `libraryVersion`: publisher-controlled version string.
- `archiveUrl`: absolute HTTPS URL to the public ZIP object.
- `archiveSizeBytes`: exact ZIP byte count, greater than zero and no more than 2 GiB.
- `archiveSha256`: SHA-256 of the exact ZIP bytes, 64 hexadecimal characters.

The manifest itself must be served over HTTPS. The archive URL must also use HTTPS. Do not put private credentials, signed write tokens, or account secrets in the manifest.

## Intended Android download behavior

1. Fetch the manifest with a short connection/read timeout.
2. Validate the schema, HTTPS URLs, archive size, and SHA-256 format.
3. Compare the advertised hash with the locally indexed archive. If it matches, report that the library is already current.
4. Download to a temporary `.part` file with progress reporting. Enforce the 2 GiB limit while streaming.
5. Verify the exact byte count and SHA-256 before accepting the archive.
6. Atomically move the verified ZIP into app-private library storage, index it, and make it available offline through the saved-library picker.
7. Keep the previous verified library if a download or verification fails.

The app must never execute content from the ZIP. It only indexes supported MIDI file extensions and reads a selected MIDI entry.

## Configuration still required

The production public manifest URL is not yet configured. Once the manifest and archive are uploaded to Vercel Blob, provide the public manifest URL. No Vercel write token is needed by the Android app.
