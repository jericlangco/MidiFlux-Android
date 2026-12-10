import { timingSafeEqual } from "node:crypto";
import { handleUpload, type HandleUploadBody } from "@vercel/blob/client";

export const runtime = "nodejs";
export const maxDuration = 60;

function safeSecretMatch(received: string | undefined, expected: string | undefined) {
  if (!received || !expected) return false;
  const a = Buffer.from(received);
  const b = Buffer.from(expected);
  return a.length === b.length && timingSafeEqual(a, b);
}

export async function POST(request: Request) {
  if (!process.env.BLOB_READ_WRITE_TOKEN) {
    return Response.json({ error: "Blob storage is not connected to this deployment." }, { status: 503 });
  }
  if (!process.env.MIDIFLUX_UPLOAD_SECRET) {
    return Response.json({ error: "The owner upload secret has not been configured yet." }, { status: 503 });
  }

  try {
    const body = (await request.json()) as HandleUploadBody;
    const response = await handleUpload({
      body,
      request,
      onBeforeGenerateToken: async (pathname, clientPayload) => {
        let receivedSecret = "";
        try {
          const payload = JSON.parse(clientPayload || "{}") as { secret?: string };
          receivedSecret = payload.secret || "";
        } catch {
          throw new Error("Invalid upload authorization payload.");
        }

        if (!safeSecretMatch(receivedSecret, process.env.MIDIFLUX_UPLOAD_SECRET)) {
          throw new Error("Upload authorization failed.");
        }
        if (!pathname.startsWith("library/releases/") || !pathname.toLowerCase().endsWith(".zip")) {
          throw new Error("Only ZIP files in the library/releases folder are allowed.");
        }

        return {
          allowedContentTypes: ["application/zip", "application/x-zip-compressed", "application/octet-stream"],
          maximumSizeInBytes: 900 * 1024 * 1024,
          addRandomSuffix: false,
          allowOverwrite: false,
          tokenPayload: JSON.stringify({ purpose: "midiflux-library" }),
        };
      },
      onUploadCompleted: async ({ blob, tokenPayload }) => {
        if (tokenPayload !== JSON.stringify({ purpose: "midiflux-library" })) {
          throw new Error("Upload completion metadata was not recognized.");
        }
        console.info("MidiFlux library archive uploaded:", blob.pathname);
      },
    });

    return Response.json(response);
  } catch (error) {
    const message = error instanceof Error ? error.message : "Upload request failed.";
    return Response.json({ error: message }, { status: 400 });
  }
}
