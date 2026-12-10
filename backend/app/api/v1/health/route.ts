export const runtime = "nodejs";

export async function GET() {
  return Response.json({
    service: "MidiFlux Library API",
    status: "ok",
    blobConfigured: Boolean(process.env.BLOB_READ_WRITE_TOKEN),
    timestamp: new Date().toISOString(),
  }, {
    headers: { "Cache-Control": "no-store" },
  });
}
