/** Minimal inline icon set (stroke style) — no icon-font dependency. */
type P = { className?: string; size?: number };

const base = (size = 20) => ({
  width: size,
  height: size,
  viewBox: "0 0 24 24",
  fill: "none",
  stroke: "currentColor",
  strokeWidth: 1.8,
  strokeLinecap: "round" as const,
  strokeLinejoin: "round" as const,
});

export const SearchIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="11" cy="11" r="7" />
    <path d="m20 20-3.2-3.2" />
  </svg>
);
export const HomeIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M3 10.5 12 3l9 7.5" />
    <path d="M5.5 9.5V20h13V9.5" />
  </svg>
);
export const BatchIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <rect x="3" y="5" width="18" height="14" rx="2" />
    <path d="M7 5v14M3 9.5h4M3 14.5h4" />
  </svg>
);
export const HistoryIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M3.5 12a8.5 8.5 0 1 0 2.6-6.1" />
    <path d="M3 4v4.5h4.5" />
    <path d="M12 8v4.5l3 1.8" />
  </svg>
);
export const HeartIcon = ({ className, size, filled }: P & { filled?: boolean }) => (
  <svg {...base(size)} className={className} fill={filled ? "currentColor" : "none"} aria-hidden>
    <path d="M12 20s-7.2-4.5-9-9.1C1.8 7.6 3.7 4.5 7 4.5c2 0 3.6 1.2 5 3 1.4-1.8 3-3 5-3 3.3 0 5.2 3.1 4 6.4C19.2 15.5 12 20 12 20Z" />
  </svg>
);
export const UserIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="12" cy="8" r="3.6" />
    <path d="M4.5 20c1-3.6 4-5.5 7.5-5.5s6.5 1.9 7.5 5.5" />
  </svg>
);
export const PlayIcon = ({ className, size }: P) => (
  <svg width={size ?? 20} height={size ?? 20} viewBox="0 0 24 24" fill="currentColor" className={className} aria-hidden>
    <path d="M8 5.5v13l11-6.5-11-6.5Z" />
  </svg>
);
export const DownloadIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M12 3v11" />
    <path d="m7.5 10 4.5 4.5 4.5-4.5" />
    <path d="M4 20h16" />
  </svg>
);
export const PdfIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M7 3h7l4 4v14H7z" />
    <path d="M14 3v4h4" />
    <path d="M9.5 13h1.2a1.3 1.3 0 0 1 0 2.6H9.5V13Zm0 2.6V18" />
  </svg>
);
export const ClockIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="12" cy="12" r="8.5" />
    <path d="M12 7.5V12l3 1.8" />
  </svg>
);
export const ChevronRight = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="m9 5 7 7-7 7" />
  </svg>
);
export const ChevronLeft = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="m15 5-7 7 7 7" />
  </svg>
);
export const CloseIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M6 6l12 12M18 6 6 18" />
  </svg>
);
export const MenuIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M4 7h16M4 12h16M4 17h16" />
  </svg>
);
export const SunIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="12" cy="12" r="4" />
    <path d="M12 2v2m0 16v2M4.2 4.2l1.4 1.4m12.8 12.8 1.4 1.4M2 12h2m16 0h2M4.2 19.8l1.4-1.4M18.4 5.6l1.4-1.4" />
  </svg>
);
export const MoonIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M20 14.5A8.5 8.5 0 0 1 9.5 4a8.5 8.5 0 1 0 10.5 10.5Z" />
  </svg>
);
export const SettingsIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="12" cy="12" r="3" />
    <path d="M19.4 15a1.6 1.6 0 0 0 .3 1.8l.1.1a2 2 0 1 1-2.8 2.8l-.1-.1a1.6 1.6 0 0 0-2.7 1.1V21a2 2 0 1 1-4 0v-.1A1.6 1.6 0 0 0 7.9 19l-.1.1a2 2 0 1 1-2.8-2.8l.1-.1A1.6 1.6 0 0 0 4 13.5H4a2 2 0 1 1 0-4h.1A1.6 1.6 0 0 0 5.1 7L5 6.9a2 2 0 1 1 2.8-2.8l.1.1a1.6 1.6 0 0 0 1.8.3H10a1.6 1.6 0 0 0 1-1.5V3a2 2 0 1 1 4 0v.1a1.6 1.6 0 0 0 2.7 1.1l.1-.1a2 2 0 1 1 2.8 2.8l-.1.1a1.6 1.6 0 0 0 1.1 2.7H21a2 2 0 1 1 0 4h-.1a1.6 1.6 0 0 0-1.5 1Z" />
  </svg>
);
export const KeyIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="8" cy="8" r="4" />
    <path d="m11 11 9 9M17 17l2-2M15 15l2-2" />
  </svg>
);
export const FilterIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M4 6h16M7 12h10M10 18h4" />
  </svg>
);
export const ShareIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="18" cy="5" r="2.5" />
    <circle cx="6" cy="12" r="2.5" />
    <circle cx="18" cy="19" r="2.5" />
    <path d="m8.2 10.7 7.6-4.4M8.2 13.3l7.6 4.4" />
  </svg>
);
export const TrashIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M4 7h16M9 7V4.8h6V7M6.5 7l.8 13h9.4l.8-13" />
  </svg>
);
export const BookIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="M4 5.5A2.5 2.5 0 0 1 6.5 3H19v16H6.5A2.5 2.5 0 0 0 4 21.5v-16Z" />
    <path d="M19 17.5H6.5A2.5 2.5 0 0 0 4 20" />
  </svg>
);
export const GridIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <rect x="3.5" y="3.5" width="7" height="7" rx="1.5" />
    <rect x="13.5" y="3.5" width="7" height="7" rx="1.5" />
    <rect x="3.5" y="13.5" width="7" height="7" rx="1.5" />
    <rect x="13.5" y="13.5" width="7" height="7" rx="1.5" />
  </svg>
);
export const CheckIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <path d="m4.5 12.5 5 5 10-11" />
  </svg>
);
export const InfoIcon = ({ className, size }: P) => (
  <svg {...base(size)} className={className} aria-hidden>
    <circle cx="12" cy="12" r="8.5" />
    <path d="M12 11v5.5M12 7.8v.4" />
  </svg>
);
