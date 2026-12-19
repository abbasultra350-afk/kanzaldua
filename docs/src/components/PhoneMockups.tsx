import {
  Bell,
  Bookmark,
  BookOpen,
  Copy,
  Folder,
  FolderPlus,
  Heart,
  Home,
  LayoutGrid,
  Minus,
  Moon,
  Plus,
  Search,
  Settings,
  Share2,
  ShieldCheck,
  Wallet,
} from 'lucide-react';
import { ReactNode } from 'react';

export type MockupScreenId = 'home' | 'detail' | 'favorites' | 'reminders';

function PhoneShell({
  activeTab = 'home',
  children,
}: {
  activeTab?: 'home' | 'categories' | 'favorites' | 'settings';
  children: ReactNode;
}) {
  return (
    <div
      className="relative mx-auto w-full max-w-[300px] overflow-hidden rounded-[2.6rem] border-[7px] shadow-2xl transition-colors"
      style={{
        borderColor: '#1a2420',
        backgroundColor: 'var(--bg)',
        boxShadow: '0 24px 60px -18px rgba(7, 46, 30, 0.35)',
      }}
    >
      {/* Top Speaker / Status bar */}
      <div
        className="flex items-center justify-between px-5 pt-2.5 pb-1.5 text-[10px] font-semibold"
        style={{ color: 'var(--ink-muted)' }}
      >
        <span>9:41</span>
        <div className="h-4 w-16 rounded-full bg-[#1a2420]" />
        <div className="flex items-center gap-1">
          <span className="inline-block h-2 w-2 rounded-full" style={{ backgroundColor: 'var(--primary)' }} />
          <span>100%</span>
        </div>
      </div>

      {/* Screen body */}
      <div className="h-[465px] overflow-hidden px-3.5 py-2">{children}</div>

      {/* Bottom Navigation Bar matching KanzBottomBar */}
      <div
        className="grid grid-cols-4 border-t px-1 py-2 text-center"
        style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
      >
        {[
          { id: 'home', label: 'الرئيسية', icon: Home },
          { id: 'categories', label: 'التصنيفات', icon: LayoutGrid },
          { id: 'favorites', label: 'المفضلة', icon: Bookmark },
          { id: 'settings', label: 'الإعدادات', icon: Settings },
        ].map((tab) => {
          const Icon = tab.icon;
          const active = activeTab === tab.id;
          return (
            <div key={tab.id} className="flex flex-col items-center gap-0.5">
              <div
                className="flex h-6 w-11 items-center justify-center rounded-full transition-colors"
                style={{
                  backgroundColor: active ? 'var(--primary-container)' : 'transparent',
                  color: active ? 'var(--primary-container-fg)' : 'var(--ink-muted)',
                }}
              >
                <Icon className="h-3.5 w-3.5" />
              </div>
              <span
                className="text-[9.5px]"
                style={{
                  color: active ? 'var(--primary)' : 'var(--ink-muted)',
                  fontWeight: active ? 700 : 500,
                }}
              >
                {tab.label}
              </span>
            </div>
          );
        })}
      </div>
    </div>
  );
}

export function HomeMockupScreen() {
  return (
    <PhoneShell activeTab="home">
      <div className="flex h-full flex-col gap-2.5">
        {/* Header */}
        <div className="flex items-center justify-between">
          <div className="flex items-center gap-2">
            <img
              src="./images/app-logo.png"
              alt="شعار كنز الدعاء"
              className="h-8 w-8 rounded-lg object-cover border"
              style={{ borderColor: 'color-mix(in srgb, var(--gold-accent) 45%, transparent)' }}
            />
            <div>
              <p className="font-amiri text-[15px] font-bold leading-none" style={{ color: 'var(--primary)' }}>
                كَنْزُ الدُّعَاءِ
              </p>
              <p className="text-[9px] mt-0.5" style={{ color: 'var(--ink-muted)' }}>
                يعمل دون إنترنت
              </p>
            </div>
          </div>
          <div
            className="flex h-8 w-8 items-center justify-center rounded-full border"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)', color: 'var(--primary)' }}
          >
            <Bell className="h-3.5 w-3.5" />
          </div>
        </div>

        {/* Search Pill */}
        <div
          className="flex items-center gap-2 rounded-2xl border px-3 py-2 text-[10.5px]"
          style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)', color: 'var(--ink-muted)' }}
        >
          <Search className="h-3.5 w-3.5 shrink-0" style={{ color: 'var(--primary)' }} />
          <span>ما الدعاء الذي تبحث عنه؟</span>
        </div>

        {/* Hero Dua of the Day */}
        <div
          className="relative overflow-hidden rounded-2xl p-3.5 text-white shadow-sm"
          style={{ background: 'linear-gradient(135deg, #063D28, #0E6B47)' }}
        >
          <div className="flex items-center justify-between">
            <span className="flex items-center gap-1.5 text-[10px] font-bold text-[#E5C77B]">
              <span className="h-1.5 w-1.5 rounded-full bg-[#E5C77B]" />
              دعاء اليوم
            </span>
            <span className="rounded-full bg-white/15 px-2 py-0.5 text-[9px]">قرآن كريم</span>
          </div>
          <p className="font-amiri mt-2.5 text-[16px] leading-[1.85] text-white">
            رَبِّ إِنِّي لِمَا أَنْزَلْتَ إِلَيَّ مِنْ خَيْرٍ فَقِيرٌ
          </p>
          <p className="mt-1.5 text-[9.5px] text-white/80">القرآن الكريم — سورة القصص، الآية 24</p>
          <div className="mt-3 flex items-center justify-between">
            <span className="rounded-full bg-[#E5C77B] px-3 py-1 text-[9.5px] font-bold text-[#0A2E1E]">
              قراءة الدعاء
            </span>
            <div className="flex items-center gap-2 text-white/90">
              <Bookmark className="h-3.5 w-3.5" />
              <Share2 className="h-3.5 w-3.5" />
            </div>
          </div>
        </div>

        {/* Categories Mini Grid */}
        <div className="flex items-center justify-between pt-0.5">
          <span className="text-[11.5px] font-bold" style={{ color: 'var(--ink)' }}>
            التصنيفات الرئيسية
          </span>
          <span className="text-[9.5px] font-semibold" style={{ color: 'var(--primary)' }}>
            عرض الكل
          </span>
        </div>

        <div className="grid grid-cols-2 gap-2">
          {[
            { name: 'أدعية الرزق', count: '7 أدعية', icon: Wallet },
            { name: 'تفريج الكرب', count: '7 أدعية', icon: ShieldCheck },
            { name: 'أدعية الوالدين', count: '7 أدعية', icon: Heart },
            { name: 'الصباح والمساء', count: '7 أدعية', icon: BookOpen },
          ].map((cat) => {
            const Icon = cat.icon;
            return (
              <div
                key={cat.name}
                className="rounded-xl border p-2.5"
                style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
              >
                <div className="flex items-start justify-between">
                  <div
                    className="flex h-7 w-7 items-center justify-center rounded-lg"
                    style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary)' }}
                  >
                    <Icon className="h-3.5 w-3.5" />
                  </div>
                  <span
                    className="rounded-full px-1.5 py-0.5 text-[8.5px]"
                    style={{ backgroundColor: 'var(--surface-variant)', color: 'var(--ink-muted)' }}
                  >
                    {cat.count}
                  </span>
                </div>
                <p className="mt-2 text-[10.5px] font-bold" style={{ color: 'var(--ink)' }}>
                  {cat.name}
                </p>
              </div>
            );
          })}
        </div>
      </div>
    </PhoneShell>
  );
}

export function DetailMockupScreen() {
  return (
    <PhoneShell activeTab="categories">
      <div className="flex h-full flex-col gap-2.5">
        <div className="flex items-center justify-between py-0.5">
          <span className="text-[11px] font-bold" style={{ color: 'var(--ink)' }}>
            أدعية الرزق والبركة
          </span>
          <Bookmark className="h-4 w-4 fill-current" style={{ color: 'var(--gold)' }} />
        </div>

        {/* Sanctuary Reading Card */}
        <div
          className="rounded-2xl border p-4 text-center shadow-sm"
          style={{
            backgroundColor: 'var(--surface)',
            borderColor: 'color-mix(in srgb, var(--gold-accent) 45%, transparent)',
          }}
        >
          <span
            className="inline-block rounded-full px-2.5 py-0.5 text-[9.5px] font-bold"
            style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
          >
            سنة نبوية
          </span>
          <p className="mt-2 text-[12px] font-bold" style={{ color: 'var(--primary)' }}>
            سؤال العلم النافع والرزق الطيب
          </p>
          <div className="gold-hairline mx-auto my-2.5 h-[2px] w-14" />
          <p className="font-amiri text-[19px] leading-[1.95]" style={{ color: 'var(--ink)' }}>
            اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا
          </p>

          {/* Font stepper */}
          <div
            className="mx-auto mt-3 inline-flex items-center gap-2 rounded-full border px-2 py-1 text-[9.5px]"
            style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border)', color: 'var(--ink-muted)' }}
          >
            <Minus className="h-3 w-3" />
            <span>حجم الخط: متوسط</span>
            <Plus className="h-3 w-3" />
          </div>

          {/* Verification Box */}
          <div
            className="mt-3 rounded-xl border p-2.5 text-right"
            style={{
              backgroundColor: 'color-mix(in srgb, var(--gold-container) 65%, transparent)',
              borderColor: 'color-mix(in srgb, var(--gold) 25%, transparent)',
            }}
          >
            <p className="text-[9.5px] font-bold" style={{ color: 'var(--gold-container-fg)' }}>
              المصدر والتوثيق
            </p>
            <p className="mt-0.5 text-[10px] font-semibold" style={{ color: 'var(--ink)' }}>
              سنن ابن ماجه • حديث رقم 925
            </p>
            <p className="mt-0.5 text-[9px] font-bold" style={{ color: 'var(--primary)' }}>
              درجة الحديث: صحيح — صحّحه الألباني
            </p>
          </div>
        </div>

        {/* Actions */}
        <div className="grid grid-cols-3 gap-2 text-[10px] font-bold">
          <div
            className="flex items-center justify-center gap-1 rounded-xl py-2"
            style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
          >
            <Bookmark className="h-3 w-3 fill-current" />
            <span>محفوظ</span>
          </div>
          <div
            className="flex items-center justify-center gap-1 rounded-xl py-2"
            style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary-container-fg)' }}
          >
            <Copy className="h-3 w-3" />
            <span>نسخ</span>
          </div>
          <div
            className="flex items-center justify-center gap-1 rounded-xl border py-2"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)', color: 'var(--ink)' }}
          >
            <Share2 className="h-3 w-3" />
            <span>مشاركة</span>
          </div>
        </div>

        {/* Subtle personal note */}
        <div
          className="rounded-xl border p-2.5"
          style={{
            backgroundColor: 'var(--surface)',
            borderColor: 'color-mix(in srgb, var(--gold-accent) 40%, transparent)',
          }}
        >
          <div className="flex items-center justify-between">
            <span className="text-[10px] font-bold" style={{ color: 'var(--primary)' }}>
              ملاحظتي الشخصية
            </span>
            <span
              className="rounded-full px-2 py-0.5 text-[8.5px] font-semibold"
              style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
            >
              أدعية الصباح
            </span>
          </div>
          <p className="mt-1 text-[9.5px]" style={{ color: 'var(--ink-muted)' }}>
            أواظب عليه بعد صلاة الفجر يومياً.
          </p>
        </div>
      </div>
    </PhoneShell>
  );
}

export function FavoritesMockupScreen() {
  return (
    <PhoneShell activeTab="favorites">
      <div className="flex h-full flex-col gap-2.5">
        <div className="flex items-center justify-between">
          <div>
            <p className="text-[14px] font-bold" style={{ color: 'var(--ink)' }}>
              المفضلة
            </p>
            <p className="text-[9.5px]" style={{ color: 'var(--ink-muted)' }}>
              4 أدعية محفوظة
            </p>
          </div>
          <span
            className="rounded-full border px-2.5 py-1 text-[9px] font-semibold"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)', color: 'var(--ink)' }}
          >
            الأحدث حفظاً
          </span>
        </div>

        {/* Folder Chips */}
        <div className="flex items-center gap-1.5 overflow-hidden text-[9px] font-bold">
          <span
            className="shrink-0 rounded-full px-2.5 py-1"
            style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
          >
            الكل (4)
          </span>
          <span
            className="inline-flex shrink-0 items-center gap-1 rounded-full border px-2.5 py-1"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)', color: 'var(--ink)' }}
          >
            <Folder className="h-2.5 w-2.5" style={{ color: 'var(--primary)' }} />
            للصباح (2)
          </span>
          <span
            className="inline-flex shrink-0 items-center gap-1 rounded-full border px-2 py-1"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--primary)', color: 'var(--primary)' }}
          >
            <FolderPlus className="h-2.5 w-2.5" />
            مجلد جديد
          </span>
        </div>

        {/* Saved Dua Cards */}
        {[
          {
            badge: 'قرآن كريم',
            folder: 'للصباح',
            title: 'دعاء ذي النون عند الكرب',
            text: 'لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ',
            note: 'تُقرأ بطمأنينة عند الضيق والشدة.',
          },
          {
            badge: 'سنة نبوية',
            folder: 'للوالدين',
            title: 'سؤال الرزق الطيب والعلم النافع',
            text: 'اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا',
            note: 'دعاء مبارك في بداية كل صباح.',
          },
        ].map((item) => (
          <div
            key={item.title}
            className="rounded-2xl border p-3"
            style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
          >
            <div className="flex items-center justify-between gap-1">
              <div className="flex items-center gap-1.5">
                <span
                  className="rounded-full px-2 py-0.5 text-[8.5px] font-bold"
                  style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary-container-fg)' }}
                >
                  {item.badge}
                </span>
                <span
                  className="inline-flex items-center gap-1 rounded-full px-2 py-0.5 text-[8.5px] font-semibold"
                  style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
                >
                  <Folder className="h-2.5 w-2.5" />
                  {item.folder}
                </span>
              </div>
              <Bookmark className="h-3.5 w-3.5 fill-current" style={{ color: 'var(--gold)' }} />
            </div>
            <p className="mt-1.5 text-[11px] font-bold" style={{ color: 'var(--ink)' }}>
              {item.title}
            </p>
            <p className="font-amiri mt-1 text-[14.5px] leading-[1.7]" style={{ color: 'var(--ink)' }}>
              {item.text}
            </p>
            <div
              className="mt-2 rounded-lg border px-2 py-1.5 text-[9px]"
              style={{
                backgroundColor: 'var(--surface-elevated)',
                borderColor: 'color-mix(in srgb, var(--gold-accent) 30%, transparent)',
                color: 'var(--ink-muted)',
              }}
            >
              ملاحظة: {item.note}
            </div>
          </div>
        ))}
      </div>
    </PhoneShell>
  );
}

export function RemindersMockupScreen() {
  return (
    <PhoneShell activeTab="settings">
      <div className="flex h-full flex-col gap-2.5">
        <p className="text-[14px] font-bold" style={{ color: 'var(--ink)' }}>
          الإعدادات
        </p>

        <div
          className="rounded-2xl border p-3.5"
          style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
        >
          <div className="flex items-center justify-between gap-2">
            <div className="flex items-center gap-2">
              <Bell className="h-4 w-4" style={{ color: 'var(--primary)' }} />
              <div>
                <p className="text-[11px] font-bold" style={{ color: 'var(--ink)' }}>
                  إشعارات الدعاء المنبثقة
                </p>
                <p className="text-[8.5px]" style={{ color: 'var(--ink-muted)' }}>
                  صامتة تماماً دون صوت
                </p>
              </div>
            </div>
            <div
              className="flex h-5 w-9 items-center justify-start rounded-full p-0.5"
              style={{ backgroundColor: 'var(--primary)' }}
            >
              <span className="h-4 w-4 rounded-full bg-white shadow" />
            </div>
          </div>

          <div className="my-2.5 h-px" style={{ backgroundColor: 'var(--border-subtle)' }} />

          <p className="text-[9.5px] font-bold" style={{ color: 'var(--ink)' }}>
            تكرار عرض الدعاء
          </p>
          <div className="mt-2 flex flex-wrap gap-1.5 text-[9px] font-semibold">
            {['كل ساعة', 'كل 3 ساعات', 'كل 6 ساعات', 'يومياً'].map((item, idx) => (
              <span
                key={item}
                className="rounded-full border px-2.5 py-1"
                style={{
                  backgroundColor: idx === 1 ? 'var(--primary-container)' : 'transparent',
                  borderColor: idx === 1 ? 'var(--primary)' : 'var(--border)',
                  color: idx === 1 ? 'var(--primary-container-fg)' : 'var(--ink-muted)',
                }}
              >
                {item}
              </span>
            ))}
          </div>

          <div className="my-2.5 h-px" style={{ backgroundColor: 'var(--border-subtle)' }} />

          {/* Quiet Hours */}
          <div className="flex items-center justify-between">
            <div className="flex items-center gap-2">
              <Moon className="h-4 w-4" style={{ color: 'var(--primary)' }} />
              <div>
                <p className="text-[10.5px] font-bold" style={{ color: 'var(--ink)' }}>
                  ساعات الهدوء الليلية
                </p>
                <p className="text-[8.5px]" style={{ color: 'var(--ink-muted)' }}>
                  إيقاف التذكير تلقائياً أثناء النوم
                </p>
              </div>
            </div>
            <div
              className="flex h-5 w-9 items-center justify-start rounded-full p-0.5"
              style={{ backgroundColor: 'var(--primary)' }}
            >
              <span className="h-4 w-4 rounded-full bg-white shadow" />
            </div>
          </div>

          <div className="mt-2.5 grid grid-cols-2 gap-2 text-center">
            <div
              className="rounded-xl border px-2 py-2"
              style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border)' }}
            >
              <p className="text-[8.5px]" style={{ color: 'var(--ink-muted)' }}>
                من الساعة
              </p>
              <p className="mt-0.5 text-[11px] font-bold" style={{ color: 'var(--primary)' }}>
                10:00 م
              </p>
            </div>
            <div
              className="rounded-xl border px-2 py-2"
              style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border)' }}
            >
              <p className="text-[8.5px]" style={{ color: 'var(--ink-muted)' }}>
                إلى الساعة
              </p>
              <p className="mt-0.5 text-[11px] font-bold" style={{ color: 'var(--primary)' }}>
                7:00 ص
              </p>
            </div>
          </div>
        </div>

        {/* Floating Preview of Silent Dua Notification */}
        <div
          className="rounded-2xl border p-3 shadow-sm"
          style={{
            background: 'linear-gradient(135deg, #063D28, #0E6B47)',
            borderColor: 'rgba(229,199,123,0.45)',
          }}
        >
          <div className="flex items-center justify-between text-[9px] text-[#E5C77B]">
            <span className="font-bold">دعاء لك الآن • إشعار صامت</span>
            <span className="rounded-full bg-white/15 px-2 py-0.5 text-white">قرآن</span>
          </div>
          <p className="font-amiri mt-1.5 text-[14px] leading-[1.7] text-white">
            رَبِّ إِنِّي لِمَا أَنْزَلْتَ إِلَيَّ مِنْ خَيْرٍ فَقِيرٌ
          </p>
          <div className="mt-2 flex gap-2 text-[9px] font-bold">
            <span className="rounded-full bg-[#E5C77B] px-2.5 py-0.5 text-[#062E1E]">نسخ</span>
            <span className="rounded-full bg-white/15 px-2.5 py-0.5 text-white">مشاركة</span>
          </div>
        </div>
      </div>
    </PhoneShell>
  );
}
