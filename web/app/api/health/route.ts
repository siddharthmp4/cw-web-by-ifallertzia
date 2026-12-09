export async function GET() {
  return Response.json({ ok: true, app: "cwbyifallertzia", time: new Date().toISOString() });
}
