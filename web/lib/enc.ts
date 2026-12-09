/** Base64url helpers that work in both the browser and Node (no Buffer in client). */
export function b64urlEncode(value: string): string {
  const bytes = new TextEncoder().encode(value);
  let bin = "";
  bytes.forEach((b) => (bin += String.fromCharCode(b)));
  return btoa(bin).replace(/\+/g, "-").replace(/\//g, "_").replace(/=+$/, "");
}

export function b64urlDecode(value: string): string {
  const pad = value.length % 4 ? "=".repeat(4 - (value.length % 4)) : "";
  const bin = atob(value.replace(/-/g, "+").replace(/_/g, "/") + pad);
  const bytes = Uint8Array.from(bin, (c) => c.charCodeAt(0));
  return new TextDecoder().decode(bytes);
}

/** Pack an opaque lecture row into a URL-safe token (mirrors the app's Intent extras). */
export function encodeLecture(obj: Record<string, unknown>): string {
  return b64urlEncode(JSON.stringify(obj));
}

export function decodeLecture(token: string): Record<string, unknown> {
  try {
    return JSON.parse(b64urlDecode(token));
  } catch {
    return {};
  }
}
