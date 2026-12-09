export async function GET() {
  return Response.json({ ok: true, app: "careerwill-web", time: new Date().toISOString() });
}
