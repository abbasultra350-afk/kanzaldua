export type SourceKind = 'QURAN' | 'SUNNAH' | 'GENERAL';

export interface CategoryItem {
  id: string;
  title: string;
  subtitle: string;
  iconKey: string;
}

export interface SampleDua {
  id: string;
  title: string;
  text: string;
  category: string;
  sourceType: SourceKind;
  sourceLabel: string;
  sourceName: string;
  reference: string;
  grade?: string;
}

/**
 * ملف الإعدادات المركزي للموقع.
 * لتحديث رابط التحميل أو تفعيل رابط Google Play مستقبلاً، يكفي تعديل القيم أدناه فقط.
 */
export const SITE_CONFIG = {
  appName: 'كَنْزُ الدُّعَاءِ',
  tagline: 'مكتبتك الهادئة للأدعية الموثّقة',
  heroSubtitle:
    'مكتبة إسلامية منظّمة للقراءة والبحث والتنظيم، تجمع أدعية القرآن الكريم والسنة الصحيحة والأدعية العامة المباحة — تعمل دون إنترنت وبلا إعلانات أو صوتيات.',
  version: '1.0.0',
  minAndroid: 'Android 7.0+',
  packageId: 'com.aistudio.kanzaldua.xmkrvq',
  fileSizeHint: '≈ 15 ميجابايت',
  lastUpdated: 'ديسمبر 2026',

  // مسار ملف APK داخل مجلد docs/public/downloads/ أو رابط مباشر من GitHub Releases
  apkDownloadUrl: './downloads/kanz-al-dua.apk',
  apkFileName: 'kanz-al-dua.apk',

  // غيّر googlePlayEnabled إلى true وضع رابط التطبيق عند نشره على متجر Google Play
  googlePlayEnabled: false,
  googlePlayUrl: '',

  // رابط المستودع على GitHub
  githubRepoUrl: 'https://github.com/abbasultra350-afk/kanz',

  stats: [
    { value: '98', label: 'دعاءً مشكّلاً' },
    { value: '14', label: 'تصنيفاً منظماً' },
    { value: '3', label: 'مسارات توثيق' },
    { value: '0', label: 'إعلانات أو صوتيات' },
  ],
} as const;

export const APP_CATEGORIES: CategoryItem[] = [
  { id: 'rizq', title: 'أدعية الرزق والبركة', subtitle: 'طلب الرزق الحلال والبركة والقناعة', iconKey: 'wallet' },
  { id: 'relief', title: 'تفريج الكرب والهم والحزن', subtitle: 'أدعية الفرج عند الضيق والشدة', iconKey: 'cloud-sun' },
  { id: 'parents', title: 'أدعية الوالدين وبرهما', subtitle: 'الرحمة والمغفرة للأحياء والمتوفين', iconKey: 'heart-handshake' },
  { id: 'children', title: 'أدعية الأبناء والأسرة', subtitle: 'صلاح الذرية وحفظ الأبناء ومودة الأسرة', iconKey: 'users' },
  { id: 'tranquility', title: 'السكينة وراحة القلب', subtitle: 'الطمأنينة وانشراح الصدر وزوال القلق', iconKey: 'sparkles' },
  { id: 'travel', title: 'أدعية السفر والحفظ', subtitle: 'الاستوداع والحفظ في الطريق والخروج', iconKey: 'compass' },
  { id: 'work', title: 'العمل والتوفيق والنجاح', subtitle: 'تيسير الأمور والسداد والعلم النافع', iconKey: 'briefcase' },
  { id: 'repentance', title: 'التوبة والاستغفار والمغفرة', subtitle: 'الإنابة وطلب العفو ومحو الذنوب', iconKey: 'refresh' },
  { id: 'healing', title: 'أدعية الشفاء والعافية', subtitle: 'طلب الشفاء من المرض وحفظ العافية', iconKey: 'shield-plus' },
  { id: 'marriage', title: 'الزواج والذرية الصالحة', subtitle: 'التيسير والبركة للزوجين والذرية الطيبة', iconKey: 'gem' },
  { id: 'debt', title: 'أدعية قضاء الدين', subtitle: 'السداد والكفاية بالحلال والغنى عن الناس', iconKey: 'scale' },
  { id: 'guidance', title: 'أدعية الهداية والثبات', subtitle: 'ثبات القلب على الدين والتقوى والسداد', iconKey: 'route' },
  { id: 'morning_evening', title: 'أدعية الصباح والمساء', subtitle: 'أدعية الاستفتاح والحفظ يومياً', iconKey: 'sun-moon' },
  { id: 'dunya_akhirah', title: 'أدعية الدنيا والآخرة', subtitle: 'جوامع الدعاء بخيري الدنيا والآخرة', iconKey: 'book-open' },
];

export const SAMPLE_DUAS: SampleDua[] = [
  {
    id: 'rizq_01',
    title: 'سؤال الخير والرزق عند الفقر والحاجة',
    text: 'رَبِّ إِنِّي لِمَا أَنْزَلْتَ إِلَيَّ مِنْ خَيْرٍ فَقِيرٌ',
    category: 'أدعية الرزق والبركة',
    sourceType: 'QURAN',
    sourceLabel: 'قرآن كريم',
    sourceName: 'القرآن الكريم',
    reference: 'سورة القصص، الآية 24',
  },
  {
    id: 'rizq_02',
    title: 'سؤال العلم النافع والرزق الطيب',
    text: 'اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا',
    category: 'أدعية الرزق والبركة',
    sourceType: 'SUNNAH',
    sourceLabel: 'سنة نبوية',
    sourceName: 'سنن ابن ماجه',
    reference: 'حديث رقم 925',
    grade: 'صحيح — صحّحه الألباني',
  },
  {
    id: 'relief_01',
    title: 'دعاء ذي النون عند الكرب والضيق',
    text: 'لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ',
    category: 'تفريج الكرب والهم والحزن',
    sourceType: 'QURAN',
    sourceLabel: 'قرآن كريم',
    sourceName: 'القرآن الكريم',
    reference: 'سورة الأنبياء، الآية 87',
  },
  {
    id: 'rizq_04',
    title: 'دعاء عام للبركة في الرزق والوقت',
    text: 'اللَّهُمَّ بَارِكْ لِي فِيمَا رَزَقْتَنِي، وَافْتَحْ لِي أَبْوَابَ الْخَيْرِ وَالْبَرَكَةِ، وَارْزُقْنِي رِزْقًا حَلَالًا وَاسِعًا مُبَارَكًا فِيهِ، وَاجْعَلْنِي مِنَ الشَّاكِرِينَ لِنِعَمِكَ.',
    category: 'أدعية الرزق والبركة',
    sourceType: 'GENERAL',
    sourceLabel: 'دعاء عام',
    sourceName: 'دعاء عام مباح',
    reference: 'غير منسوب إلى نصّ شرعي بعينه',
  },
];

export const CARD_STYLES = [
  {
    id: 'EMERALD',
    label: 'الزمردي',
    bgTop: '#063D28',
    bgBottom: '#0E6B47',
    frame: '#E5C77B',
    text: '#FFFFFF',
    title: '#F0D999',
    meta: '#D6EAE0',
    badgeBg: 'rgba(255,255,255,0.16)',
    badgeFg: '#F5E2AD',
  },
  {
    id: 'IVORY',
    label: 'العاجي',
    bgTop: '#FCF9F2',
    bgBottom: '#F3ECE0',
    frame: '#B58E3E',
    text: '#18221D',
    title: '#0B5D3E',
    meta: '#4F5D56',
    badgeBg: '#D9EFE5',
    badgeFg: '#0B5D3E',
  },
  {
    id: 'NIGHT',
    label: 'الليلي',
    bgTop: '#0B1410',
    bgBottom: '#182C23',
    frame: '#DFBF72',
    text: '#F0F4F1',
    title: '#E7CD8B',
    meta: '#AABCB2',
    badgeBg: '#3B2E13',
    badgeFg: '#EBD291',
  },
] as const;

export type CardStyleId = (typeof CARD_STYLES)[number]['id'];
