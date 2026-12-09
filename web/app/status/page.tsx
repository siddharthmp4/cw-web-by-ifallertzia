"use client";

import { useState } from "react";
import Link from "next/link";
import { Header, PageContainer } from "@/components/Shell";
import { CheckIcon, CloseIcon, InfoIcon } from "@/components/icons";

/**
 * Connection self-test page. Shows the exact upstream handshake steps so you can
 * see whether a deployment is really talking to the CareerWill API.
 */
export default function StatusPage() {
  const [data, setData] = useState<any>();
  const [batches, setBatches] = useState<any>();
  const [busy, setBusy] = useState(false);

  const run = async () => {
    setBusy(true);
    setBatches(undefined);
    try {
      const [status, feed] = await Promise.all([
        fetch("/api/cw/status").then((r) => r.json()),
        fetch("/api/cw/batches?page=1&limit=3").then((r) => r.json()),
      ]);
      setData(status);
      setBatches(feed);
    } finally {
      setBusy(false);
    }
  };

  return (
    <>
      <Header title="Connection test" back />
      <PageContainer>
        <div className="mx-auto max-w-2xl space-y-3">
          <div className="rounded-2xl border border-line bg-surface p-4">
            <p className="text-sm font-bold">Is this deployment reaching the API?</p>
            <p className="mt-1 text-[11px] leading-relaxed text-muted">
              Runs the same two-hop config handshake the Android app performs, then fetches one page
              of batches. If anything fails you’ll see the exact hop and HTTP status.
            </p>
            <button
              onClick={run}
              disabled={busy}
              className="mt-3 w-full rounded-lg bg-brand py-2 text-xs font-semibold text-white disabled:opacity-50"
            >
              {busy ? "Testing…" : "Run connection test"}
            </button>
          </div>

          {data && (
            <div className="overflow-hidden rounded-2xl border border-line bg-surface">
              <h2 className="border-b border-line bg-canvas/60 px-3 py-2 text-[11px] font-bold uppercase tracking-wide text-muted">
                Handshake
              </h2>
              <ul className="divide-y divide-line">
                {(data.trace ?? []).map((t: any, i: number) => (
                  <li key={i} className="flex items-start gap-2 px-3 py-2">
                    <span className={t.ok ? "text-brand" : "text-warn"}>
                      {t.ok ? <CheckIcon size={15} /> : <CloseIcon size={15} />}
                    </span>
                    <span className="min-w-0 flex-1">
                      <span className="block text-xs font-semibold">{t.step}</span>
                      <span className="block truncate font-mono text-[10px] text-muted">{t.url}</span>
                      {t.message && <span className="block text-[10px] text-warn">{t.message}</span>}
                    </span>
                    <span className="shrink-0 rounded-full bg-canvas px-2 py-0.5 text-[10px] font-bold text-muted">
                      {t.status ?? "ERR"}
                    </span>
                  </li>
                ))}
              </ul>
              <div className="grid grid-cols-2 gap-2 border-t border-line p-3 text-[11px] sm:grid-cols-4">
                <Fact label="Mode" value={data.demoMode ? "demo" : "live"} />
                <Fact label="Signed in" value={data.signedIn ? "yes" : "no"} />
                <Fact label="Auth key" value={data.hasAuthKey ? "set" : "missing"} />
                <Fact label="Took" value={`${data.elapsedMs} ms`} />
              </div>
              <p className="border-t border-line bg-canvas/40 px-3 py-2 text-[11px] text-muted">
                {data.hint}
              </p>
            </div>
          )}

          {batches && (
            <div className="rounded-2xl border border-line bg-surface p-3">
              <p className="mb-1 text-xs font-bold">Batch feed</p>
              {batches.ok ? (
                <>
                  <p className="flex items-center gap-1 text-[11px] font-medium text-brand">
                    <CheckIcon size={13} /> {batches.data?.items?.length ?? 0} batches returned (
                    {batches.upstream})
                  </p>
                  <ul className="mt-2 space-y-1">
                    {(batches.data?.items ?? []).map((b: any) => (
                      <li key={b.id} className="truncate text-[11px] text-muted">
                        #{b.id} · {b.batchName}
                      </li>
                    ))}
                  </ul>
                </>
              ) : (
                <p className="flex items-start gap-1 text-[11px] text-warn">
                  <InfoIcon size={13} className="mt-0.5 shrink-0" />
                  {batches.message}
                </p>
              )}
            </div>
          )}

          {data && !data.demoMode && (
            <p className="rounded-xl border border-line bg-surface p-3 text-[11px] leading-relaxed text-muted">
              Still empty? The upstream may need a valid session or a 16-char auth key.{" "}
              <Link href="/login" className="font-semibold text-brand underline">
                Sign in / add a key
              </Link>{" "}
              and run the test again.
            </p>
          )}
        </div>
      </PageContainer>
    </>
  );
}

function Fact({ label, value }: { label: string; value: string }) {
  return (
    <div>
      <p className="text-[9px] uppercase tracking-wide text-muted">{label}</p>
      <p className="font-semibold">{value}</p>
    </div>
  );
}
