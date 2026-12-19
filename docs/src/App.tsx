import { useEffect, useState } from 'react';
import {
  BellOff,
  BookOpen,
  Briefcase,
  CheckCircle2,
  CloudSun,
  Compass,
  Download,
  FolderHeart,
  Gem,
  HeartHandshake,
  Info,
  RefreshCcw,
  Route,
  Scale,
  Search,
  ShieldCheck,
  ShieldPlus,
  Smartphone,
  Sparkles,
  SunMoon,
  Users,
  Wallet,
  WifiOff,
  VolumeX,
  Image as ImageIcon,
  ExternalLink,
} from 'lucide-react';
import { APP_CATEGORIES, SITE_CONFIG } from './config/siteConfig';
import { Navbar } from './components/Navbar';
import {
  DetailMockupScreen,
  FavoritesMockupScreen,
  HomeMockupScreen,
  MockupScreenId,
  RemindersMockupScreen,
} from './components/PhoneMockups';
import { ShareCardShowcase } from './components/ShareCardShowcase';
import { InfoModal } from './components/InfoModal';

const CATEGORY_ICONS: Record<string, typeof Wallet> = {
  wallet: Wallet,
  'cloud-sun': CloudSun,
  'heart-handshake': HeartHandshake,
  users: Users,
  sparkles: Sparkles,
  compass: Compass,
  briefcase: Briefcase,
  refresh: RefreshCcw,
  'shield-plus': ShieldPlus,
  gem: Gem,
  scale: Scale,
  route: Route,
  'sun-moon': SunMoon,
  'book-open': BookOpen,
};

const SCREENS: {
  id: MockupScreenId;
  label: string;
  title: string;
  description: string;
}[] = [
  {
    id: 'home',
    label: 'الرئيسية',
    title: 'واجهة هادئة تبدأ بدعاء اليوم',
    description:
      'وصول سريع إلى دعاء اليوم المتجدد، وشريط بحث ذكي يتجاوز التشكيل والهمزات، وتصنيفات مصوّرة واضحة دون أي تشتيت.',
  },
  {
    id: 'detail',
    label: 'قراءة الدعاء',
    title: 'نصوص مشكّلة بخط أميري مع التوثيق',
    description:
      'تحكم سلس في حجم الخط مع بطاقة توثيق واضحة تعرض اسم السورة والآية أو مصدر الحديث ورقمه ودرجة صحته.',
  },
  {
    id: 'favorites',
    label: 'المفضلة والمجلدات',
    title: 'مكتبتك الخاصة بمجلدات وملاحظات',
    description:
      'أنشئ مجلدات مخصصة لتصنيف أدعيتك المحفوظة، وأضف ملاحظاتك وتأملاتك الشخصية التي تبقى محفوظة على جهازك فقط.',
  },
  {
    id: 'reminders',
    label: 'التذكير الصامت',
    title: 'تذكير دوري مع ساعات هدوء ليلية',
    description:
      'اختر الفاصل الزمني لعرض نافذة دعاء صامتة دون صوت، وحدّد ساعات الهدوء لإيقاف الإشعارات تلقائياً أثناء النوم.',
  },
];

const PRIVACY_PARAGRAPHS = [
  'يحترم تطبيق «كَنْزُ الدُّعَاءِ» خصوصيتك بالكامل ولا يطلب إنشاء حساب أو تسجيل دخول.',
  'جميع الأدعية والتصنيفات والمجلدات والملاحظات الشخصية وتفضيلات القراءة تُحفظ محلياً على جهازك فقط.',
  'لا يجمع التطبيق أو يرسل أي بيانات شخصية أو سجلات بحث إلى خوادم خارجية، ولا يحتوي على إعلانات أو أدوات تتبع.',
  'الموقع التعريفي كذلك ثابت وآمن ولا يجمع أي بيانات عن الزوار.',
];

const METHODOLOGY_PARAGRAPHS = [
  '١. الأدعية القرآنية: تُعرض بنصّها بالتشكيل مع ذكر اسم السورة ورقم الآية بوضوح.',
  '٢. الأدعية النبوية المأثورة: تُعرض مع مصدر الحديث ورقمه ودرجة صحته وفق مرجع موثوق (كصحيح البخاري وصحيح مسلم وما صحّحه أهل العلم في السنن).',
  '٣. الأدعية العامة: تُميّز بوضوح على أنها أدعية عامة مباحة غير منسوبة إلى نصّ شرعي بعينه.',
  'تبقى النصوص المأثورة ثابتة دون أي تعديل آلي، ولا يضم التطبيق أي خصائص صوتية أو مشغلات.',
];

export default function App() {
  const [isDark, setIsDark] = useState<boolean>(() =>
    typeof document !== 'undefined' ? document.documentElement.classList.contains('dark') : false
  );
  const [activeScreen, setActiveScreen] = useState<MockupScreenId>('home');
  const [modalType, setModalType] = useState<'privacy' | 'methodology' | null>(null);
  const [apkNotice, setApkNotice] = useState<string | null>(null);

  useEffect(() => {
    const root = document.documentElement;
    if (isDark) {
      root.classList.add('dark');
      localStorage.setItem('kanz_site_theme', 'dark');
    } else {
      root.classList.remove('dark');
      localStorage.setItem('kanz_site_theme', 'light');
    }
  }, [isDark]);

  const activeScreenMeta = SCREENS.find((s) => s.id === activeScreen) ?? SCREENS[0];

  const handleApkDownloadClick = async (e: React.MouseEvent<HTMLAnchorElement>) => {
    // Only probe relative local APK paths; external URLs download directly.
    if (!SITE_CONFIG.apkDownloadUrl.startsWith('.')) return;
    e.preventDefault();
    setApkNotice(null);
    try {
      const response = await fetch(SITE_CONFIG.apkDownloadUrl, { method: 'HEAD' });
      if (response.ok) {
        const tempLink = document.createElement('a');
        tempLink.href = SITE_CONFIG.apkDownloadUrl;
        tempLink.download = SITE_CONFIG.apkFileName;
        document.body.appendChild(tempLink);
        tempLink.click();
        tempLink.remove();
      } else {
        setApkNotice(
          `لم يُرفع ملف ${SITE_CONFIG.apkFileName} بعد داخل مجلد التحميلات. فور إضافته في docs/public/downloads/ أو ربط رابط GitHub Releases سيعمل الزر مباشرة.`
        );
      }
    } catch {
      // Fallback to direct anchor navigation (e.g. file:// or strict CORS)
      window.location.href = SITE_CONFIG.apkDownloadUrl;
    }
  };

  return (
    <div id="top" className="min-h-screen transition-colors" style={{ backgroundColor: 'var(--bg)', color: 'var(--ink)' }}>
      <Navbar isDark={isDark} onToggleTheme={() => setIsDark((prev) => !prev)} />

      <main>
        {/* 1. HERO SECTION */}
        <section className="relative overflow-hidden border-b" style={{ borderColor: 'var(--border-subtle)' }}>
          {/* Atmospheric architectural backdrop */}
          <div className="pointer-events-none absolute inset-0">
            <img
              src="./images/hero-atmosphere.jpg"
              alt=""
              aria-hidden="true"
              className="h-full w-full object-cover opacity-20 dark:opacity-10"
            />
            <div
              className="absolute inset-0"
              style={{
                background:
                  'linear-gradient(180deg, color-mix(in srgb, var(--bg) 45%, transparent) 0%, var(--bg) 94%)',
              }}
            />
          </div>

          <div className="relative mx-auto grid max-w-6xl items-center gap-10 px-4 py-12 sm:px-6 sm:py-20 lg:grid-cols-12">
            {/* Hero Text */}
            <div className="space-y-6 text-center lg:col-span-7 lg:text-right">
              <div className="inline-flex items-center gap-2 rounded-full border px-3.5 py-1.5 text-xs font-bold shadow-xs"
                style={{
                  backgroundColor: 'var(--surface)',
                  borderColor: 'color-mix(in srgb, var(--gold-accent) 45%, transparent)',
                  color: 'var(--primary)',
                }}
              >
                <WifiOff className="h-3.5 w-3.5" />
                <span>يعمل دون إنترنت • بلا إعلانات • بلا صوتيات</span>
              </div>

              <div className="space-y-3">
                <h1
                  className="font-amiri text-5xl font-bold tracking-tight sm:text-6xl lg:text-7xl"
                  style={{ color: 'var(--primary)' }}
                >
                  {SITE_CONFIG.appName}
                </h1>
                <p className="text-lg font-bold sm:text-2xl" style={{ color: 'var(--ink)' }}>
                  {SITE_CONFIG.tagline}
                </p>
                <p
                  className="mx-auto max-w-2xl text-sm leading-8 sm:text-base lg:mx-0"
                  style={{ color: 'var(--ink-muted)' }}
                >
                  {SITE_CONFIG.heroSubtitle}
                </p>
              </div>

              {/* Download CTAs */}
              <div className="flex flex-col items-center justify-center gap-3 sm:flex-row lg:justify-start">
                <a
                  href={SITE_CONFIG.apkDownloadUrl}
                  download={SITE_CONFIG.apkFileName}
                  onClick={handleApkDownloadClick}
                  className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl px-6 py-4 text-sm font-bold shadow-lg transition-transform hover:scale-[1.02] active:scale-[0.98] sm:w-auto sm:text-base"
                  style={{
                    backgroundColor: 'var(--primary)',
                    color: 'var(--primary-fg)',
                    boxShadow: '0 14px 30px -10px color-mix(in srgb, var(--primary) 55%, transparent)',
                  }}
                >
                  <Download className="h-5 w-5" />
                  <span>تحميل مباشر (APK)</span>
                  <span className="rounded-full bg-white/15 px-2 py-0.5 text-[11px]">
                    v{SITE_CONFIG.version}
                  </span>
                </a>

                {SITE_CONFIG.googlePlayEnabled && SITE_CONFIG.googlePlayUrl ? (
                  <a
                    href={SITE_CONFIG.googlePlayUrl}
                    target="_blank"
                    rel="noreferrer"
                    className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl border px-6 py-4 text-sm font-bold transition-colors hover:bg-[var(--surface-variant)] sm:w-auto"
                    style={{
                      backgroundColor: 'var(--surface)',
                      borderColor: 'var(--border)',
                      color: 'var(--ink)',
                    }}
                  >
                    <ExternalLink className="h-4 w-4" style={{ color: 'var(--primary)' }} />
                    <span>تحميل من Google Play</span>
                  </a>
                ) : (
                  <div
                    className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl border px-5 py-3.5 text-sm font-semibold sm:w-auto"
                    style={{
                      backgroundColor: 'var(--surface)',
                      borderColor: 'var(--border)',
                      color: 'var(--ink-muted)',
                    }}
                    aria-disabled="true"
                  >
                    <GooglePlayIcon className="h-5 w-5 opacity-75" />
                    <div className="flex flex-col text-right leading-tight">
                      <span className="text-[10px] opacity-80">قريباً على</span>
                      <span className="text-xs font-bold" style={{ color: 'var(--ink)' }}>
                        Google Play
                      </span>
                    </div>
                  </div>
                )}
              </div>

              {apkNotice && (
                <div
                  className="mx-auto flex max-w-xl items-start gap-2.5 rounded-2xl border p-3.5 text-right text-xs leading-6 lg:mx-0"
                  style={{
                    backgroundColor: 'var(--gold-container)',
                    borderColor: 'color-mix(in srgb, var(--gold) 35%, transparent)',
                    color: 'var(--gold-container-fg)',
                  }}
                >
                  <Info className="mt-0.5 h-4 w-4 shrink-0" />
                  <span>{apkNotice}</span>
                </div>
              )}

              {/* Quick Meta Strip */}
              <div
                className="flex flex-wrap items-center justify-center gap-x-5 gap-y-2 pt-1 text-xs font-semibold lg:justify-start"
                style={{ color: 'var(--ink-muted)' }}
              >
                <span className="inline-flex items-center gap-1.5">
                  <Smartphone className="h-4 w-4" style={{ color: 'var(--primary)' }} />
                  {SITE_CONFIG.minAndroid}
                </span>
                <span className="inline-flex items-center gap-1.5">
                  <CheckCircle2 className="h-4 w-4" style={{ color: 'var(--primary)' }} />
                  {SITE_CONFIG.fileSizeHint}
                </span>
                <button
                  type="button"
                  onClick={() => setModalType('methodology')}
                  className="cursor-pointer underline decoration-dotted underline-offset-4 hover:opacity-80"
                  style={{ color: 'var(--primary)' }}
                >
                  منهجية التوثيق الشرعي
                </button>
              </div>
            </div>

            {/* Hero Phone Mockup */}
            <div className="relative flex justify-center lg:col-span-5">
              <div
                className="pointer-events-none absolute top-1/2 left-1/2 h-80 w-80 -translate-x-1/2 -translate-y-1/2 rounded-full opacity-25 blur-3xl"
                style={{ backgroundColor: 'var(--gold-accent)' }}
              />
              <HomeMockupScreen />
            </div>
          </div>
        </section>

        {/* 2. STATS BAR */}
        <section className="py-8 sm:py-10">
          <div className="mx-auto max-w-6xl px-4 sm:px-6">
            <div
              className="grid grid-cols-2 gap-4 rounded-3xl border p-5 sm:grid-cols-4 sm:p-7"
              style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
            >
              {SITE_CONFIG.stats.map((stat) => (
                <div key={stat.label} className="text-center space-y-1">
                  <p className="text-3xl font-extrabold sm:text-4xl" style={{ color: 'var(--primary)' }}>
                    {stat.value}
                  </p>
                  <p className="text-xs font-semibold sm:text-sm" style={{ color: 'var(--ink-muted)' }}>
                    {stat.label}
                  </p>
                </div>
              ))}
            </div>
          </div>
        </section>

        {/* 3. CORE FEATURES & AUTHENTICITY METHODOLOGY */}
        <section id="features" className="py-14 sm:py-20">
          <div className="mx-auto max-w-6xl px-4 sm:px-6 space-y-12">
            <div className="mx-auto max-w-2xl text-center space-y-3">
              <span
                className="inline-block rounded-full px-3.5 py-1 text-xs font-bold"
                style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary-container-fg)' }}
              >
                لماذا «كَنْزُ الدُّعَاءِ»؟
              </span>
              <h2 className="text-2xl font-extrabold sm:text-4xl" style={{ color: 'var(--ink)' }}>
                مصمّم للسكينة والوضوح والتوثيق الدقيق
              </h2>
              <p className="text-sm sm:text-base leading-relaxed" style={{ color: 'var(--ink-muted)' }}>
                مكتبة متخصصة للقراءة والبحث والتنظيم بعيداً عن الإعلانات والزحام والمشغلات الصوتية.
              </p>
            </div>

            {/* Feature cards */}
            <div className="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
              {[
                {
                  icon: Search,
                  title: 'بحث عربي ذكي بلا عوائق',
                  desc: 'ابحث بكلمة أو حاجة مثل «الرزق» أو «الحزن» أو «سداد الدين» دون الحاجة لكتابة التشكيل أو الهمزات.',
                },
                {
                  icon: ImageIcon,
                  title: 'بطاقات صور مزخرفة للمشاركة',
                  desc: 'حوّل أي دعاء إلى بطاقة أنيقة بالنمط الزمردي أو العاجي أو الليلي مع خيار إظهار اسم التطبيق أو إخفائه.',
                },
                {
                  icon: FolderHeart,
                  title: 'مجلدات مخصصة وملاحظات شخصية',
                  desc: 'نظّم أدعيتك المحفوظة في مجلدات خاصة بك وأرفق مع كل دعاء ملاحظة أو تأملاً شخصياً يبقى على جهازك.',
                },
                {
                  icon: BellOff,
                  title: 'تذكير صامت وساعات هدوء ليلية',
                  desc: 'إشعارات ونافذة منبثقة دون صوت كل فترة تختارها، مع إيقاف تلقائي خلال ساعات نومك.',
                },
                {
                  icon: WifiOff,
                  title: 'يعمل بالكامل دون اتصال',
                  desc: 'كل النصوص والتصنيفات والمفضلة تعمل محلياً بسرعة فائقة في أي مكان دون الحاجة إلى إنترنت.',
                },
                {
                  icon: VolumeX,
                  title: 'قراءة صافية بلا صوتيات أو إعلانات',
                  desc: 'تركيز كامل على نص الدعاء وتشكيله ومصدره الشرعي، بلا أي إعلانات مزعجة أو مشغلات صوتية.',
                },
              ].map((feat) => {
                const Icon = feat.icon;
                return (
                  <div
                    key={feat.title}
                    className="rounded-2xl border p-5 transition-transform hover:-translate-y-0.5"
                    style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
                  >
                    <div
                      className="flex h-11 w-11 items-center justify-center rounded-xl"
                      style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary)' }}
                    >
                      <Icon className="h-5 w-5" />
                    </div>
                    <h3 className="mt-4 text-base font-bold" style={{ color: 'var(--ink)' }}>
                      {feat.title}
                    </h3>
                    <p className="mt-2 text-sm leading-7" style={{ color: 'var(--ink-muted)' }}>
                      {feat.desc}
                    </p>
                  </div>
                );
              })}
            </div>

            {/* 3-Tier Authenticity Banner */}
            <div
              className="rounded-3xl border p-6 sm:p-8"
              style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
            >
              <div className="mb-6 flex flex-col gap-2 sm:flex-row sm:items-end sm:justify-between">
                <div>
                  <h3 className="text-xl font-bold" style={{ color: 'var(--ink)' }}>
                    تمييز واضح بين ثلاثة أنواع من المصادر
                  </h3>
                  <p className="mt-1 text-sm" style={{ color: 'var(--ink-muted)' }}>
                    نلتزم بالأمانة العلمية فلا يُخلَط النصّ الشرعي بالأدعية العامة المباحة.
                  </p>
                </div>
                <button
                  type="button"
                  onClick={() => setModalType('methodology')}
                  className="cursor-pointer self-start rounded-full border px-4 py-2 text-xs font-bold sm:self-auto"
                  style={{ borderColor: 'var(--primary)', color: 'var(--primary)' }}
                >
                  قراءة المنهجية الكاملة
                </button>
              </div>

              <div className="grid gap-4 md:grid-cols-3">
                {[
                  {
                    badge: 'قرآن كريم',
                    bg: 'var(--primary-container)',
                    fg: 'var(--primary-container-fg)',
                    icon: BookOpen,
                    desc: 'تُعرض الآيات بنصّها بالتشكيل مع توثيق اسم السورة ورقم الآية.',
                  },
                  {
                    badge: 'سنة نبوية',
                    bg: 'var(--gold-container)',
                    fg: 'var(--gold-container-fg)',
                    icon: ShieldCheck,
                    desc: 'تُذكر مع المصدر ورقم الحديث ودرجة صحته والمرجع الموثوق.',
                  },
                  {
                    badge: 'دعاء عام',
                    bg: 'var(--teal-container)',
                    fg: 'var(--teal-container-fg)',
                    icon: Info,
                    desc: 'تمييز صريح بأنه دعاء عام مباح غير منسوب إلى نصّ شرعي بعينه.',
                  },
                ].map((tier) => {
                  const Icon = tier.icon;
                  return (
                    <div
                      key={tier.badge}
                      className="rounded-2xl border p-5"
                      style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border)' }}
                    >
                      <div className="flex items-center gap-2.5">
                        <span
                          className="inline-flex h-8 w-8 items-center justify-center rounded-lg"
                          style={{ backgroundColor: tier.bg, color: tier.fg }}
                        >
                          <Icon className="h-4 w-4" />
                        </span>
                        <span
                          className="rounded-full px-3 py-0.5 text-xs font-bold"
                          style={{ backgroundColor: tier.bg, color: tier.fg }}
                        >
                          {tier.badge}
                        </span>
                      </div>
                      <p className="mt-3 text-sm leading-6" style={{ color: 'var(--ink-muted)' }}>
                        {tier.desc}
                      </p>
                    </div>
                  );
                })}
              </div>
            </div>
          </div>
        </section>

        {/* 4. APP SCREENS GALLERY */}
        <section
          id="screens"
          className="border-y py-16 sm:py-24"
          style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border-subtle)' }}
        >
          <div className="mx-auto max-w-6xl px-4 sm:px-6">
            <div className="mx-auto max-w-2xl text-center space-y-3">
              <span
                className="inline-block rounded-full px-3.5 py-1 text-xs font-bold"
                style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary-container-fg)' }}
              >
                صور من داخل التطبيق
              </span>
              <h2 className="text-2xl font-extrabold sm:text-4xl" style={{ color: 'var(--ink)' }}>
                استعرض تجربة القراءة والتنظيم قبل التحميل
              </h2>
              <p className="text-sm sm:text-base" style={{ color: 'var(--ink-muted)' }}>
                بدّل بين الشاشات الرئيسية لتتعرف على التصميم الفعلي في الوضعين الفاتح والليلي.
              </p>
            </div>

            {/* Screen Selector Tabs */}
            <div className="mt-8 flex items-center justify-center">
              <div className="no-scrollbar flex max-w-full gap-2 overflow-x-auto pb-1">
                {SCREENS.map((screen) => {
                  const selected = screen.id === activeScreen;
                  return (
                    <button
                      key={screen.id}
                      type="button"
                      onClick={() => setActiveScreen(screen.id)}
                      className="shrink-0 cursor-pointer rounded-full border px-4 py-2.5 text-sm font-bold transition-all"
                      style={{
                        backgroundColor: selected ? 'var(--primary)' : 'var(--surface)',
                        borderColor: selected ? 'var(--primary)' : 'var(--border)',
                        color: selected ? 'var(--primary-fg)' : 'var(--ink-muted)',
                      }}
                    >
                      {screen.label}
                    </button>
                  );
                })}
              </div>
            </div>

            {/* Active Screen Display */}
            <div className="mt-10 grid items-center gap-8 lg:grid-cols-12">
              <div className="flex justify-center lg:col-span-6">
                {activeScreen === 'home' && <HomeMockupScreen />}
                {activeScreen === 'detail' && <DetailMockupScreen />}
                {activeScreen === 'favorites' && <FavoritesMockupScreen />}
                {activeScreen === 'reminders' && <RemindersMockupScreen />}
              </div>

              <div className="space-y-5 text-center lg:col-span-6 lg:text-right">
                <span
                  className="inline-block rounded-full px-3 py-1 text-xs font-bold"
                  style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
                >
                  {activeScreenMeta.label}
                </span>
                <h3 className="text-2xl font-extrabold sm:text-3xl" style={{ color: 'var(--ink)' }}>
                  {activeScreenMeta.title}
                </h3>
                <p className="text-sm sm:text-base leading-8" style={{ color: 'var(--ink-muted)' }}>
                  {activeScreenMeta.description}
                </p>

                {/* Quick desktop jump cards */}
                <div className="grid grid-cols-2 gap-2.5 pt-2">
                  {SCREENS.map((screen) => {
                    const selected = screen.id === activeScreen;
                    return (
                      <button
                        key={screen.id}
                        type="button"
                        onClick={() => setActiveScreen(screen.id)}
                        className="cursor-pointer rounded-2xl border p-3 text-right transition-colors"
                        style={{
                          backgroundColor: selected ? 'var(--primary-container)' : 'var(--surface)',
                          borderColor: selected ? 'var(--primary)' : 'var(--border)',
                        }}
                      >
                        <p
                          className="text-xs font-bold"
                          style={{ color: selected ? 'var(--primary-container-fg)' : 'var(--ink)' }}
                        >
                          {screen.label}
                        </p>
                      </button>
                    );
                  })}
                </div>
              </div>
            </div>
          </div>
        </section>

        {/* 5. DECORATIVE SHARE CARDS SHOWCASE */}
        <ShareCardShowcase />

        {/* 6. 14 CATEGORIES GRID */}
        <section
          id="categories"
          className="border-t py-16 sm:py-24"
          style={{ backgroundColor: 'var(--surface-elevated)', borderColor: 'var(--border-subtle)' }}
        >
          <div className="mx-auto max-w-6xl px-4 sm:px-6 space-y-10">
            <div className="mx-auto max-w-2xl text-center space-y-3">
              <span
                className="inline-block rounded-full px-3.5 py-1 text-xs font-bold"
                style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary-container-fg)' }}
              >
                14 تصنيفاً رئيسياً
              </span>
              <h2 className="text-2xl font-extrabold sm:text-4xl" style={{ color: 'var(--ink)' }}>
                مكتبة شاملة لمختلف أحوال اليوم والحياة
              </h2>
              <p className="text-sm sm:text-base" style={{ color: 'var(--ink-muted)' }}>
                يضم كل تصنيف 7 أدعية متنوعة بين القرآن الكريم والسنة الصحيحة والأدعية العامة المباحة.
              </p>
            </div>

            <div className="grid grid-cols-1 gap-3.5 sm:grid-cols-2 lg:grid-cols-3 xl:grid-cols-4">
              {APP_CATEGORIES.map((category) => {
                const Icon = CATEGORY_ICONS[category.iconKey] ?? BookOpen;
                return (
                  <div
                    key={category.id}
                    className="flex items-start gap-3 rounded-2xl border p-4 transition-colors hover:border-[var(--primary)]"
                    style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
                  >
                    <div
                      className="flex h-10 w-10 shrink-0 items-center justify-center rounded-xl"
                      style={{ backgroundColor: 'var(--primary-container)', color: 'var(--primary)' }}
                    >
                      <Icon className="h-[18px] w-[18px]" />
                    </div>
                    <div className="min-w-0">
                      <h3 className="text-sm font-bold leading-snug" style={{ color: 'var(--ink)' }}>
                        {category.title}
                      </h3>
                      <p className="mt-1 text-xs leading-5" style={{ color: 'var(--ink-muted)' }}>
                        {category.subtitle}
                      </p>
                    </div>
                  </div>
                );
              })}
            </div>
          </div>
        </section>

        {/* 7. DOWNLOAD & INSTALL SECTION */}
        <section id="download" className="py-16 sm:py-24">
          <div className="mx-auto max-w-5xl px-4 sm:px-6 space-y-8">
            <div
              className="relative overflow-hidden rounded-[2rem] border p-7 text-white shadow-2xl sm:p-12"
              style={{ borderColor: 'rgba(229,199,123,0.4)' }}
            >
              <img
                src="./images/download-banner.jpg"
                alt=""
                aria-hidden="true"
                className="absolute inset-0 h-full w-full object-cover"
              />
              <div
                className="absolute inset-0"
                style={{
                  background: 'linear-gradient(135deg, rgba(6,46,30,0.86), rgba(11,93,62,0.72))',
                }}
              />

              <div className="relative flex flex-col items-center gap-6 text-center">
                <img
                  src="./images/app-logo.png"
                  alt={`أيقونة ${SITE_CONFIG.appName}`}
                  className="h-20 w-20 rounded-2xl border-2 object-cover shadow-xl"
                  style={{ borderColor: 'rgba(229,199,123,0.7)' }}
                />

                <div className="space-y-2 max-w-xl">
                  <h2 className="font-amiri text-3xl font-bold sm:text-5xl text-white">
                    حمّل «{SITE_CONFIG.appName}» الآن
                  </h2>
                  <p className="text-sm leading-7 text-white/85 sm:text-base">
                    ابدأ استخدام المكتبة مباشرة على هاتف Android الخاص بك مجاناً وبلا إعلانات، مع تحديثات قادمة عبر متجر Google Play.
                  </p>
                </div>

                {/* Primary Buttons */}
                <div className="flex w-full flex-col items-center justify-center gap-3 sm:w-auto sm:flex-row">
                  <a
                    href={SITE_CONFIG.apkDownloadUrl}
                    download={SITE_CONFIG.apkFileName}
                    onClick={handleApkDownloadClick}
                    className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl bg-[#E5C77B] px-7 py-4 text-sm font-extrabold text-[#062E1E] shadow-lg transition-transform hover:scale-[1.02] active:scale-[0.98] sm:w-auto sm:text-base"
                  >
                    <Download className="h-5 w-5" />
                    <span>تنزيل ملف APK مباشرة</span>
                  </a>

                  {SITE_CONFIG.googlePlayEnabled && SITE_CONFIG.googlePlayUrl ? (
                    <a
                      href={SITE_CONFIG.googlePlayUrl}
                      target="_blank"
                      rel="noreferrer"
                      className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl border border-white/30 bg-white/10 px-6 py-4 text-sm font-bold text-white backdrop-blur-sm transition-colors hover:bg-white/20 sm:w-auto"
                    >
                      <GooglePlayIcon className="h-5 w-5" />
                      <span>Google Play</span>
                    </a>
                  ) : (
                    <div
                      className="inline-flex w-full items-center justify-center gap-2.5 rounded-2xl border border-white/25 bg-white/10 px-6 py-3.5 text-white/90 backdrop-blur-sm sm:w-auto"
                      aria-disabled="true"
                    >
                      <GooglePlayIcon className="h-5 w-5" />
                      <div className="flex flex-col text-right leading-tight">
                        <span className="text-[10px] text-white/75">قريباً بإذن الله على</span>
                        <span className="text-sm font-bold">Google Play</span>
                      </div>
                    </div>
                  )}
                </div>

                {apkNotice && (
                  <div className="max-w-lg rounded-xl border border-[#E5C77B]/50 bg-black/35 px-4 py-3 text-xs leading-6 text-[#F5E2AD]">
                    {apkNotice}
                  </div>
                )}

                <div className="flex flex-wrap items-center justify-center gap-4 pt-1 text-xs text-white/80">
                  <span>الإصدار: {SITE_CONFIG.version}</span>
                  <span>•</span>
                  <span>النظام: {SITE_CONFIG.minAndroid}</span>
                  <span>•</span>
                  <span>الحجم: {SITE_CONFIG.fileSizeHint}</span>
                  <span>•</span>
                  <span>التحديث: {SITE_CONFIG.lastUpdated}</span>
                </div>
              </div>
            </div>

            {/* 3-Step Install Guide */}
            <div className="grid gap-4 sm:grid-cols-3">
              {[
                {
                  step: '١',
                  title: 'نزّل ملف APK',
                  desc: 'اضغط على زر «تنزيل ملف APK مباشرة» وانتظر اكتمال التحميل على هاتفك.',
                },
                {
                  step: '٢',
                  title: 'افتح الملف للتثبيت',
                  desc: 'افتح الملف من قائمة التنزيلات، واسمح للمتصفح بالتثبيت من مصادر غير معروفة عند الطلب.',
                },
                {
                  step: '٣',
                  title: 'ابدأ القراءة بسكينة',
                  desc: 'استمتع بـ 98 دعاءً موثّقاً دون إنترنت مع إمكانية تفعيل التذكير الصامت وساعات الهدوء.',
                },
              ].map((item) => (
                <div
                  key={item.step}
                  className="rounded-2xl border p-5"
                  style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
                >
                  <span
                    className="inline-flex h-8 w-8 items-center justify-center rounded-full text-sm font-extrabold"
                    style={{ backgroundColor: 'var(--gold-container)', color: 'var(--gold-container-fg)' }}
                  >
                    {item.step}
                  </span>
                  <h3 className="mt-3 text-sm font-bold" style={{ color: 'var(--ink)' }}>
                    {item.title}
                  </h3>
                  <p className="mt-1.5 text-xs leading-6" style={{ color: 'var(--ink-muted)' }}>
                    {item.desc}
                  </p>
                </div>
              ))}
            </div>
          </div>
        </section>
      </main>

      {/* FOOTER */}
      <footer
        className="border-t py-10"
        style={{ backgroundColor: 'var(--surface)', borderColor: 'var(--border)' }}
      >
        <div className="mx-auto flex max-w-6xl flex-col items-center justify-between gap-6 px-4 text-center sm:flex-row sm:px-6 sm:text-right">
          <div className="flex items-center gap-3">
            <img
              src="./images/app-logo.png"
              alt={`شعار ${SITE_CONFIG.appName}`}
              className="h-10 w-10 rounded-xl object-cover"
            />
            <div>
              <p className="font-amiri text-lg font-bold" style={{ color: 'var(--primary)' }}>
                {SITE_CONFIG.appName}
              </p>
              <p className="text-xs" style={{ color: 'var(--ink-muted)' }}>
                {SITE_CONFIG.tagline} • الإصدار {SITE_CONFIG.version}
              </p>
            </div>
          </div>

          <div className="flex flex-wrap items-center justify-center gap-4 text-xs font-semibold" style={{ color: 'var(--ink-muted)' }}>
            <button
              type="button"
              onClick={() => setModalType('methodology')}
              className="cursor-pointer hover:text-[var(--primary)]"
            >
              منهجية التوثيق
            </button>
            <button
              type="button"
              onClick={() => setModalType('privacy')}
              className="cursor-pointer hover:text-[var(--primary)]"
            >
              سياسة الخصوصية
            </button>
            <a
              href={SITE_CONFIG.githubRepoUrl}
              target="_blank"
              rel="noreferrer"
              className="hover:text-[var(--primary)]"
            >
              GitHub
            </a>
          </div>
        </div>
      </footer>

      {modalType === 'privacy' && (
        <InfoModal
          title="سياسة الخصوصية"
          content={PRIVACY_PARAGRAPHS}
          onClose={() => setModalType(null)}
        />
      )}

      {modalType === 'methodology' && (
        <InfoModal
          title="منهجية التوثيق الشرعي"
          content={METHODOLOGY_PARAGRAPHS}
          onClose={() => setModalType(null)}
        />
      )}
    </div>
  );
}

function GooglePlayIcon({ className }: { className?: string }) {
  return (
    <svg viewBox="0 0 24 24" className={className} fill="currentColor" aria-hidden="true">
      <path d="M3.609 1.814L13.792 12 3.61 22.186a1.48 1.48 0 0 1-.498-1.106V2.92c0-.422.178-.818.497-1.106zM14.852 13.06l2.893 2.894-11.49 6.46 8.597-9.354zm3.946-1.91l2.752 1.547c.78.44.78 1.566 0 2.006l-2.752 1.547-3.218-3.22 3.218-3.22zm-12.543-9.564l11.49 6.46-2.893 2.894-8.597-9.354z" />
    </svg>
  );
}
