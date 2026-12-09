/**
 * The account the site opens with.
 *
 * The sign-in screen normally asks for the number and password; these values are
 * the default the app starts from, so a fresh visit lands straight in the
 * batches list without typing anything. Override them from the environment
 * (`CW_LOGIN_NUMBER` / `CW_LOGIN_PASSWORD`) if the account changes.
 *
 * Server-side only — never imported by a client component.
 */

const NUMBER = (process.env.CW_LOGIN_NUMBER || "8942895173").replace(/\D/g, "").slice(-10);
const PASSWORD = process.env.CW_LOGIN_PASSWORD || "Ifallertzia";

export function defaultAccount(): { number: string; password: string } | null {
  if (!NUMBER || !PASSWORD) return null;
  return { number: NUMBER, password: PASSWORD };
}
