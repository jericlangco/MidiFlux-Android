import { list } from "@vercel/blob";

export const runtime = "nodejs";

export async function GET() {
  if (!process.env.BLOB_READ_WRITE_TOKEN) {
    return Response.json({ error: "Blob storage is not connected." }, { status: 503 });
  }

  try {
    const { blobs } = await list({ prefix: "library/releases/", limit: 1000 });
    const latest = blobs
      .filter((blob) => blob.pathname.toLowerCase().endsWith(".zip"))
      .sort((a, b) => new Date(b.uploadedAt).getTime() - new Date(a.uploadedAt).getTime())[0];

    if (!latest) {
      return Response.json({ error: "No MIDI library archive has been uploaded yet." }, { status: 404 });
    }

    return Response.redirect(latest.downloadUrl, 307);
  } catch (error) {
    const message = error instanceof Error ? error.message : "Could not locate the library archive.";
    return Response.json({ error: message }, { status: 500 });
  }
}
