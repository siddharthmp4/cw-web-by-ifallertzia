/**
 * Turns an API failure into something a human can act on: a short status,
 * the reason, and the steps that usually fix it.
 */
import type { ApiResult } from "./types";

export interface Diagnosis {
  status: "OK" | "FAILED";
  code: string;
  reason: string;
  fixes: string[];
}

const trim = (s?: string) => (s ?? "").replace(/\s+/g, " ").trim().slice(0, 240);

export function diagnose<T>(res: ApiResult<T> | undefined, fallback = "Unknown error"): Diagnosis {
  if (!res) {
    return { status: "FAILED", code: "NO_RESPONSE", reason: "No response from the server.", fixes: ["Reload the page.", "Open the connection test."] };
  }
  if (res.ok) return { status: "OK", code: "200", reason: "", fixes: [] };

  const message = trim(res.message) || fallback;
  const status = res.status;

  // the call went through, the service simply has no stream for this class
  if (res.code === "NO_LINK") {
    return {
      status: "FAILED",
      code: "NO_LINK",
      reason: message,
      fixes: [
        "The class is listed but the service has not issued a stream link for it.",
        "Open the API check on this page to see what the class detail returned.",
        "Try another class — a class that already aired usually plays.",
      ],
    };
  }

  if (status === 0) {
    return {
      status: "FAILED",
      code: "NETWORK",
      reason: `The server could not be reached (${message}).`,
      fixes: [
        "Check the deployment has outbound internet access.",
        "Open the connection test to see which step failed.",
        "If a custom API host is set, confirm it is correct.",
      ],
    };
  }
  if (res.code === "NOT_SIGNED_IN") {
    return {
      status: "FAILED",
      code: "NOT_SIGNED_IN",
      reason: "The session was still being set up when this loaded.",
      fixes: ["Retry — it normally works on the second try.", "Reload the page."],
    };
  }
  if (status === 401 || status === 403) {
    return {
      status: "FAILED",
      code: "NOT_AUTHORISED",
      reason: `The service refused this request (${status})${message ? `: ${message}` : "."}`,
      fixes: [
        "Retry once — the session may have just been refreshed.",
        "This item may need a paid subscription.",
        "Open the connection test to see which step failed.",
      ],
    };
  }
  if (status === 404) {
    return {
      status: "FAILED",
      code: "NOT_FOUND",
      reason: `Nothing was found at this address (${message}).`,
      fixes: ["Go back and pick a different batch.", "The item may have been removed."],
    };
  }
  if (status === 429) {
    return {
      status: "FAILED",
      code: "RATE_LIMITED",
      reason: "Too many requests. The server is asking us to slow down.",
      fixes: ["Wait a minute and retry.", "Avoid opening many tabs at once."],
    };
  }
  if (status >= 500) {
    return {
      status: "FAILED",
      code: "SERVER_ERROR",
      reason: `The server had a problem (${status})${message ? `: ${message}` : "."}`,
      fixes: ["Retry in a moment.", "If it keeps failing the service is likely down."],
    };
  }
  return {
    status: "FAILED",
    code: `HTTP_${status}`,
    reason: message,
    fixes: ["Retry the request.", "Open the connection test for details."],
  };
}
