import type { Metadata } from "next";
import "./globals.css";

export const metadata: Metadata = {
  title: "MidiFlux Library Service",
  description: "Official MIDI library API and upload console for MidiFlux.",
  robots: { index: false, follow: false },
};

export default function RootLayout({ children }: Readonly<{ children: React.ReactNode }>) {
  return (
    <html lang="en">
      <body>{children}</body>
    </html>
  );
}
