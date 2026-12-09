import type { Metadata, Viewport } from "next";
import "./globals.css";
import { BottomNav, Footer } from "@/components/Shell";

export const metadata: Metadata = {
  title: "Career Will — Web",
  description:
    "Search batches, browse subjects & chapters, play lectures with DRM/HLS support, and download notes — the web port of the CareerWill Android app.",
  applicationName: "Career Will Web",
  icons: { icon: "/logo.svg" },
};

export const viewport: Viewport = {
  themeColor: "#488259",
  width: "device-width",
  initialScale: 1,
};

const themeBootstrap = `(function(){try{var t=localStorage.getItem('cw.theme')||'system';var d=t==='dark'||(t==='system'&&window.matchMedia('(prefers-color-scheme: dark)').matches);if(d)document.documentElement.classList.add('dark');}catch(e){}})();`;

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en" suppressHydrationWarning>
      <head>
        <script dangerouslySetInnerHTML={{ __html: themeBootstrap }} />
      </head>
      <body className="flex min-h-dvh flex-col">
        {children}
        <Footer />
        <BottomNav />
      </body>
    </html>
  );
}
