export async function GET() {
  return Response.json({ ok: true, app: "SixEightFive", time: new Date().toISOString() });
}
