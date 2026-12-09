import type { Metadata, Viewport } from "next";
import "./globals.css";
import { BottomNav, Footer } from "@/components/Shell";

export const metadata: Metadata = {
  title: "cwbyifallertzia",
  description: "Search batches, browse subjects and chapters, play lectures and download notes.",
  applicationName: "cwbyifallertzia",
  icons: { icon: "/logo.svg" },
  authors: [{ name: "ifallertzia" }],
  creator: "ifallertzia",
  publisher: "ifallertzia",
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
