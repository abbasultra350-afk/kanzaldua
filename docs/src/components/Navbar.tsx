import { useState } from 'react';
import { Download, Menu, Moon, Sun, X } from 'lucide-react';
import { SITE_CONFIG } from '../config/siteConfig';

interface NavbarProps {
  isDark: boolean;
  onToggleTheme: () => void;
}

const NAV_LINKS = [
  { href: '#features', label: 'المزايا' },
  { href: '#screens', label: 'شاشات التطبيق' },
  { href: '#cards', label: 'بطاقات المشاركة' },
  { href: '#categories', label: 'التصنيفات' },
  { href: '#download', label: 'التحميل' },
];

export function Navbar({ isDark, onToggleTheme }: NavbarProps) {
  const [menuOpen, setMenuOpen] = useState(false);

  return (
    <header
      className="sticky top-0 z-40 border-b backdrop-blur-md transition-colors"
      style={{
        backgroundColor: 'color-mix(in srgb, var(--bg) 86%, transparent)',
        borderColor: 'var(--border)',
      }}
    >
      <div className="mx-auto flex h-16 max-w-6xl items-center justify-between gap-4 px-4 sm:px-6">
        {/* Brand */}
        <a href="#top" className="flex items-center gap-3 shrink-0 group">
          <img
            src="./images/app-logo.png"
            alt={`شعار ${SITE_CONFIG.appName}`}
            className="h-10 w-10 rounded-xl border object-cover shadow-sm transition-transform group-hover:scale-105"
            style={{ borderColor: 'color-mix(in srgb, var(--gold-accent) 45%, transparent)' }}
          />
          <div className="flex flex-col leading-tight">
            <span className="font-amiri text-xl font-bold" style={{ color: 'var(--primary)' }}>
              {SITE_CONFIG.appName}
            </span>
            <span className="hidden text-[11px] sm:block" style={{ color: 'var(--ink-muted)' }}>
              {SITE_CONFIG.tagline}
            </span>
          </div>
        </a>

        {/* Desktop links */}
        <nav className="hidden items-center gap-1 md:flex" aria-label="التنقل الرئيسي">
          {NAV_LINKS.map((link) => (
            <a
              key={link.href}
              href={link.href}
              className="rounded-full px-3.5 py-2 text-sm font-semibold transition-colors hover:bg-[var(--primary-container)] hover:text-[var(--primary-container-fg)]"
              style={{ color: 'var(--ink-muted)' }}
            >
              {link.label}
            </a>
          ))}
        </nav>

        {/* Actions */}
        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={onToggleTheme}
            aria-label={isDark ? 'التبديل إلى الوضع الفاتح' : 'التبديل إلى الوضع الليلي'}
            className="flex h-10 w-10 cursor-pointer items-center justify-center rounded-full border transition-colors hover:bg-[var(--surface-variant)]"
            style={{ borderColor: 'var(--border)', color: 'var(--ink)' }}
          >
            {isDark ? <Sun className="h-[18px] w-[18px]" style={{ color: 'var(--gold)' }} /> : <Moon className="h-[18px] w-[18px]" style={{ color: 'var(--primary)' }} />}
          </button>

          <a
            href="#download"
            className="hidden items-center gap-2 rounded-full px-4 py-2 text-sm font-bold shadow-sm transition-transform hover:scale-[1.02] active:scale-[0.98] sm:inline-flex"
            style={{ backgroundColor: 'var(--primary)', color: 'var(--primary-fg)' }}
          >
            <Download className="h-4 w-4" />
            <span>تحميل التطبيق</span>
          </a>

          <button
            type="button"
            onClick={() => setMenuOpen((prev) => !prev)}
            aria-label="فتح القائمة"
            className="flex h-10 w-10 cursor-pointer items-center justify-center rounded-full border md:hidden"
            style={{ borderColor: 'var(--border)', color: 'var(--ink)' }}
          >
            {menuOpen ? <X className="h-5 w-5" /> : <Menu className="h-5 w-5" />}
          </button>
        </div>
      </div>

      {/* Mobile Drawer */}
      {menuOpen && (
        <div
          className="border-t px-4 py-4 md:hidden"
          style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
        >
          <nav className="flex flex-col gap-1" aria-label="قائمة الجوال">
            {NAV_LINKS.map((link) => (
              <a
                key={link.href}
                href={link.href}
                onClick={() => setMenuOpen(false)}
                className="rounded-xl px-4 py-3 text-sm font-semibold transition-colors hover:bg-[var(--surface-variant)]"
                style={{ color: 'var(--ink)' }}
              >
                {link.label}
              </a>
            ))}
            <a
              href="#download"
              onClick={() => setMenuOpen(false)}
              className="mt-2 inline-flex items-center justify-center gap-2 rounded-xl px-4 py-3 text-sm font-bold"
              style={{ backgroundColor: 'var(--primary)', color: 'var(--primary-fg)' }}
            >
              <Download className="h-4 w-4" />
              <span>تحميل التطبيق (APK)</span>
            </a>
          </nav>
        </div>
      )}
    </header>
  );
}
