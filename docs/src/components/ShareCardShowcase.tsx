import { useState } from 'react';
import { Check, Eye, EyeOff } from 'lucide-react';
import { CARD_STYLES, CardStyleId, SAMPLE_DUAS, SITE_CONFIG } from '../config/siteConfig';

export function ShareCardShowcase() {
  const [activeStyleId, setActiveStyleId] = useState<CardStyleId>('EMERALD');
  const [activeDuaIndex, setActiveDuaIndex] = useState(0);
  const [showBranding, setShowBranding] = useState(true);

  const activeStyle = CARD_STYLES.find((s) => s.id === activeStyleId) ?? CARD_STYLES[0];
  const activeDua = SAMPLE_DUAS[activeDuaIndex];

  return (
    <section id="cards" className="py-16 sm:py-24">
      <div className="mx-auto max-w-6xl px-4 sm:px-6">
        <div className="grid items-center gap-10 lg:grid-cols-12">
          {/* Controls side */}
          <div className="lg:col-span-6 space-y-6">
            <div>
              <span
                className="inline-block rounded-full px-3.5 py-1 text-xs font-bold"
                style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
              >
                بطاقات الصور المزخرفة
              </span>
              <h2
                className="mt-3 text-2xl font-extrabold sm:text-4xl leading-snug"
                style={{ color: 'var(--ink)' }}
              >
                شارك الأدعية كصور إسلامية هادئة وجاهزة للنشر
              </h2>
              <p className="mt-3 text-sm sm:text-base leading-relaxed" style={{ color: 'var(--ink-muted)' }}>
                يتيح لك التطبيق تحويل أي دعاء بضغطة واحدة إلى بطاقة مصممة بدقة عالية مع التشكيل الكامل والمصدر الموثّق، بثلاثة أنماط متناسقة أو كنص منسّق.
              </p>
            </div>

            {/* Style selector */}
            <div className="space-y-2.5">
              <p className="text-sm font-bold" style={{ color: 'var(--ink)' }}>
                جرّب أنماط البطاقة الثلاثة:
              </p>
              <div className="grid grid-cols-3 gap-2.5">
                {CARD_STYLES.map((style) => {
                  const selected = style.id === activeStyleId;
                  return (
                    <button
                      key={style.id}
                      type="button"
                      onClick={() => setActiveStyleId(style.id)}
                      className="flex cursor-pointer items-center justify-center gap-2 rounded-2xl border px-3 py-3 text-sm font-bold transition-all"
                      style={{
                        backgroundColor: selected ? 'var(--primary-container)' : 'var(--surface)',
                        borderColor: selected ? 'var(--primary)' : 'var(--border)',
                        color: selected ? 'var(--primary-container-fg)' : 'var(--ink)',
                      }}
                    >
                      <span
                        className="flex h-5 w-5 items-center justify-center rounded-full border-2 shrink-0"
                        style={{ backgroundColor: style.bgTop, borderColor: style.frame }}
                      >
                        {selected && <Check className="h-3 w-3" style={{ color: style.frame }} />}
                      </span>
                      <span>{style.label}</span>
                    </button>
                  );
                })}
              </div>
            </div>

            {/* Dua sample selector */}
            <div className="space-y-2.5">
              <p className="text-sm font-bold" style={{ color: 'var(--ink)' }}>
                اختر نموذج دعاء للمعاينة:
              </p>
              <div className="flex flex-wrap gap-2">
                {SAMPLE_DUAS.map((dua, idx) => {
                  const selected = idx === activeDuaIndex;
                  return (
                    <button
                      key={dua.id}
                      type="button"
                      onClick={() => setActiveDuaIndex(idx)}
                      className="cursor-pointer rounded-full border px-3.5 py-2 text-xs font-semibold transition-colors"
                      style={{
                        backgroundColor: selected ? 'var(--primary)' : 'var(--surface)',
                        borderColor: selected ? 'var(--primary)' : 'var(--border)',
                        color: selected ? 'var(--primary-fg)' : 'var(--ink-muted)',
                      }}
                    >
                      {dua.sourceLabel}
                    </button>
                  );
                })}
              </div>
            </div>

            {/* Branding toggle */}
            <button
              type="button"
              onClick={() => setShowBranding((prev) => !prev)}
              className="inline-flex cursor-pointer items-center gap-2.5 rounded-xl border px-4 py-2.5 text-sm font-semibold transition-colors"
              style={{
                backgroundColor: 'var(--surface)',
                borderColor: 'var(--border)',
                color: 'var(--ink)',
              }}
            >
              {showBranding ? (
                <Eye className="h-4 w-4" style={{ color: 'var(--primary)' }} />
              ) : (
                <EyeOff className="h-4 w-4" style={{ color: 'var(--ink-muted)' }} />
              )}
              <span>{showBranding ? 'إظهار شعار واسم التطبيق: مفعّل' : 'إظهار شعار واسم التطبيق: مخفي'}</span>
            </button>
          </div>

          {/* Live Decorative Card Preview */}
          <div className="flex justify-center lg:col-span-6">
            <div
              className="relative aspect-[4/5] w-full max-w-[380px] overflow-hidden rounded-[2rem] p-4 shadow-2xl transition-all duration-500"
              style={{
                background: `linear-gradient(155deg, ${activeStyle.bgTop}, ${activeStyle.bgBottom})`,
              }}
            >
              {/* Soft corner glows */}
              <div
                className="pointer-events-none absolute -top-16 -right-16 h-48 w-48 rounded-full opacity-15 blur-2xl"
                style={{ backgroundColor: activeStyle.frame }}
              />
              <div
                className="pointer-events-none absolute -bottom-16 -left-16 h-52 w-52 rounded-full opacity-15 blur-2xl"
                style={{ backgroundColor: activeStyle.frame }}
              />

              {/* Outer & Inner hairline frames */}
              <div
                className="relative flex h-full w-full flex-col rounded-[1.4rem] border p-2.5"
                style={{ borderColor: `${activeStyle.frame}99` }}
              >
                <div
                  className="flex h-full w-full flex-col items-center justify-between rounded-[1rem] border px-5 py-7 text-center"
                  style={{ borderColor: `${activeStyle.frame}4d` }}
                >
                  {/* Header */}
                  <div className="flex flex-col items-center gap-2.5">
                    <span
                      className="rounded-full px-3.5 py-1 text-xs font-bold"
                      style={{ backgroundColor: activeStyle.badgeBg, color: activeStyle.badgeFg }}
                    >
                      {activeDua.sourceLabel}
                    </span>
                    <h3 className="text-sm font-bold leading-snug sm:text-base" style={{ color: activeStyle.title }}>
                      {activeDua.title}
                    </h3>
                    <span className="h-[2px] w-12 rounded-full" style={{ backgroundColor: `${activeStyle.frame}aa` }} />
                  </div>

                  {/* Main Arabic Vocalized Text */}
                  <p
                    className={`font-amiri leading-[1.95] transition-colors ${
                      activeDua.text.length > 120 ? 'text-xl sm:text-[22px]' : 'text-2xl sm:text-[28px]'
                    }`}
                    style={{ color: activeStyle.text }}
                  >
                    {activeDua.text}
                  </p>

                  {/* Source & Optional Branding */}
                  <div className="flex w-full flex-col items-center gap-3">
                    <p className="text-[11px] sm:text-xs leading-relaxed" style={{ color: activeStyle.meta }}>
                      {activeDua.sourceName}
                      {activeDua.reference ? ` — ${activeDua.reference}` : ''}
                      {activeDua.grade ? ` (${activeDua.grade})` : ''}
                    </p>

                    {showBranding && (
                      <>
                        <div className="h-px w-28" style={{ backgroundColor: `${activeStyle.frame}66` }} />
                        <div className="flex items-center gap-2">
                          <img
                            src="./images/app-logo.png"
                            alt="شعار التطبيق"
                            className="h-6 w-6 rounded-md object-cover"
                          />
                          <span className="font-amiri text-sm font-bold" style={{ color: activeStyle.title }}>
                            {SITE_CONFIG.appName}
                          </span>
                        </div>
                      </>
                    )}
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
    </section>
  );
}
