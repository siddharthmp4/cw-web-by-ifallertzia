import { readFile } from "node:fs/promises";
import path from "node:path";

/** Serves the bundled sample PDF (mirrors the APK's DownloadManager PDF flow). */
export async function GET(req: Request, { params }: { params: Promise<{ name: string }> }) {
  const { name } = await params;
  try {
    const file = path.join(process.cwd(), "public", "demo", "sample-notes.pdf");
    const buf = await readFile(file);
    const inline = new URL(req.url).searchParams.get("inline") === "1";
    return new Response(new Uint8Array(buf), {
      headers: {
        "Content-Type": "application/pdf",
        "Content-Disposition": `${inline ? "inline" : "attachment"}; filename="${name || "notes"}.pdf"`,
        "Cache-Control": "public, max-age=3600",
      },
    });
  } catch {
    return Response.json({ ok: false, message: "pdf missing" }, { status: 404 });
  }
}
