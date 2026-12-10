"use client";

import { useState } from "react";
import { upload } from "@vercel/blob/client";

const MAX_BYTES = 900 * 1024 * 1024;

function formatBytes(bytes: number) {
  if (bytes < 1024 * 1024) return `${(bytes / 1024).toFixed(1)} KB`;
  return `${(bytes / (1024 * 1024)).toFixed(1)} MB`;
}

export default function HomePage() {
  const [secret, setSecret] = useState("");
  const [file, setFile] = useState<File | null>(null);
  const [progress, setProgress] = useState(0);
  const [busy, setBusy] = useState(false);
  const [message, setMessage] = useState("");
  const [uploadedUrl, setUploadedUrl] = useState("");

  async function startUpload() {
    if (!file) {
      setMessage("Choose a ZIP file first.");
      return;
    }
    if (!secret.trim()) {
      setMessage("Enter the upload password configured by the project owner.");
      return;
    }
    if (!file.name.toLowerCase().endsWith(".zip")) {
      setMessage("Only .zip archives are accepted.");
      return;
    }
    if (file.size > MAX_BYTES) {
      setMessage("This file is larger than the current 900 MB upload safety limit. Do not split or recompress it yet; check the storage plan first.");
      return;
    }

    const safeName = file.name.replace(/[^a-zA-Z0-9._-]/g, "_");
    const pathname = `library/releases/${new Date().toISOString().replace(/[:.]/g, "-")}-${safeName}`;

    setBusy(true);
    setProgress(0);
    setMessage("Preparing secure upload…");
    setUploadedUrl("");

    try {
      const result = await upload(pathname, file, {
        access: "public",
        handleUploadUrl: "/api/v1/library/upload",
        clientPayload: JSON.stringify({ secret }),
        multipart: file.size > 100 * 1024 * 1024,
        contentType: "application/zip",
        onUploadProgress: (event) => {
          setProgress(Math.round(event.percentage));
          setMessage(`Uploading… ${Math.round(event.percentage)}%`);
        },
      });
      setUploadedUrl(result.url);
      setMessage("Upload completed. The archive is now stored in MidiFlux Blob.");
      setFile(null);
      setSecret("");
    } catch (error) {
      setMessage(error instanceof Error ? error.message : "Upload failed. Check the password and try again.");
    } finally {
      setBusy(false);
    }
  }

  return (
    <main className="shell">
      <header className="top">
        <div className="mark">MF</div>
        <div>
          <p className="eyebrow">YOUR MUSIC. YOUR UNIVERSE.</p>
          <h1>MidiFlux Library</h1>
          <p className="sub">Private owner upload console · Public download API</p>
        </div>
      </header>

      <section className="panel">
        <h2>Upload MIDI library archive</h2>
        <p className="hint">Choose a verified ZIP archive. Large files use multipart upload directly from your browser to Vercel Blob.</p>

        <label className="field">
          <span>Owner upload password</span>
          <input
            type="password"
            autoComplete="current-password"
            value={secret}
            onChange={(event) => setSecret(event.target.value)}
            placeholder="Enter the MIDIFLUX_UPLOAD_SECRET"
            disabled={busy}
          />
        </label>

        <label className="filebox">
          <span className="filetitle">MIDI ZIP archive</span>
          <input
            type="file"
            accept=".zip,application/zip,application/x-zip-compressed"
            onChange={(event) => {
              setFile(event.target.files?.[0] ?? null);
              setMessage("");
              setUploadedUrl("");
            }}
            disabled={busy}
          />
          {file && <small>{file.name} · {formatBytes(file.size)}</small>}
          <small>Current upload safety limit: 900 MB per archive. Total store capacity shown in your Vercel dashboard is 1 GB.</small>
        </label>

        <button className="upload" onClick={startUpload} disabled={busy || !file}>
          {busy ? "Uploading…" : "Upload library ZIP"}
        </button>

        {busy && (
          <div className="progress" aria-label="Upload progress">
            <div style={{ width: `${progress}%` }} />
          </div>
        )}
        <p className="status" role="status">{message || "No upload started."}</p>
        {uploadedUrl && (
          <p className="result">
            Uploaded successfully. <a href={uploadedUrl} target="_blank" rel="noreferrer">Open stored archive</a>
          </p>
        )}
      </section>

      <section className="panel endpoints">
        <h2>Library API</h2>
        <a href="/api/v1/health">Service health</a>
        <a href="/api/v1/library/manifest">Latest library manifest</a>
        <a href="/api/v1/library/download">Download latest archive</a>
        <p className="hint">The manifest and download endpoints return “not found” until the first archive is uploaded.</p>
      </section>

      <footer>MidiFlux · Backend service · Jeric Langco</footer>
    </main>
  );
}
