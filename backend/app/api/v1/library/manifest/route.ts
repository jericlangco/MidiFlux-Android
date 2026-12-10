import { list } from "@vercel/blob";

export const runtime = "nodejs";

export async function GET() {
  if (!process.env.BLOB_READ_WRITE_TOKEN) {
    return Response.json({ error: "Blob storage is not connected." }, { status: 503 });
  }

  try {
    const { blobs } = await list({ prefix: "library/releases/", limit: 1000 });
    const archives = blobs
      .filter((blob) => blob.pathname.toLowerCase().endsWith(".zip"))
      .sort((a, b) => new Date(b.uploadedAt).getTime() - new Date(a.uploadedAt).getTime());

    const latest = archives[0];
    if (!latest) {
      return Response.json({ error: "No MIDI library archive has been uploaded yet." }, { status: 404 });
    }

    return Response.json({
      product: "MidiFlux",
      library: "MIDI Library",
      version: latest.pathname.split("/").pop() || "latest",
      fileName: latest.pathname.split("/").pop(),
      sizeBytes: latest.size,
      uploadedAt: latest.uploadedAt,
      sha256: null,
      downloadUrl: latest.downloadUrl,
      etag: latest.etag,
    }, {
      headers: { "Cache-Control": "public, max-age=60, stale-while-revalidate=300" },
    });
  } catch (error) {
    const message = error instanceof Error ? error.message : "Could not read library metadata.";
    return Response.json({ error: message }, { status: 500 });
  }
}
