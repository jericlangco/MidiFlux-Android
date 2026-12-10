# MidiFlux Library API

This is the Vercel backend for MidiFlux. It lives in the `backend/` directory of the Android repository so the Android app source and CI workflow remain untouched.

## Vercel setup

- Import repository: `jericlangco/MidiFlux-Android`
- Framework preset: Next.js
- Root Directory: `backend`
- Node.js: 20 or newer
- Blob store: connect the existing public store `midiflux-library`

Vercel automatically injects `BLOB_READ_WRITE_TOKEN` when the Blob store is connected.

Add this Environment Variable in Vercel (Production and Preview):

- `MIDIFLUX_UPLOAD_SECRET`: a strong, unique password used only for the library upload console. Do not use your GitHub or Vercel account password.

Redeploy after adding the environment variable.

## Endpoints

- `GET /api/v1/health` — service status.
- `GET /api/v1/library/manifest` — latest archive metadata and direct download URL.
- `GET /api/v1/library/download` — redirects to the latest public ZIP.
- `POST /api/v1/library/upload` — secure Vercel Blob client-upload token endpoint.

The home page (`/`) is the owner upload console. It requires `MIDIFLUX_UPLOAD_SECRET` and accepts ZIP files up to 900 MiB per upload. Uploads over 100 MiB use multipart transfer.

## Storage safeguards

The Vercel dashboard currently showed 1 GB included storage and 10 GB data transfer for this Hobby store. The upload page limit is deliberately below 1 GB, but this is only a per-file ceiling; it does not guarantee the total store quota is available. Check the actual archive size and current usage before uploading. Do not upload until the archive has been verified and the storage/bandwidth budget is understood.

Blob objects are public because MidiFlux clients must download the library without signing in. Keep the upload secret private. Do not place the Blob read-write token in Android code, GitHub source, or the browser.

## Library organization

Uploaded archives are stored under `library/releases/` with timestamped filenames. The manifest and download endpoints choose the most recently uploaded archive. Older releases remain in Blob storage until deliberately deleted.
