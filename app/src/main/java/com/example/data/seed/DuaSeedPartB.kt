package com.example.data.seed

import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData.buildDua

internal object DuaSeedPartB {

    private const val BASE_DAY = 1765000000000L
    private const val DAY = 86_400_000L

    val duas: List<DuaEntity> = listOf(
        // 8. التوبة والاستغفار والمغفرة
        buildDua(
            id = "repentance_01",
            title = "سيد الاستغفار",
            textVocalized = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَى عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي، فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ",
            categoryId = "repentance",
            subCategory = "الاستغفار الجامع",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري",
            referenceDetail = "حديث رقم 6306",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه البخاري في صحيحه",
            keywords = "سيد الاستغفار توبه استغفار مغفره ذنب ذنوب صباح مساء",
            dateAdded = BASE_DAY + 31 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "repentance_02",
            title = "الاعتراف بالتقصير وطلب المغفرة",
            textVocalized = "رَبَّنَا ظَلَمْنَا أَنْفُسَنَا وَإِنْ لَمْ تَغْفِرْ لَنَا وَتَرْحَمْنَا لَنَكُونَنَّ مِنَ الْخَاسِرِينَ",
            categoryId = "repentance",
            subCategory = "دعاء التائبين",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الأعراف، الآية 23",
            keywords = "توبه استغفار مغفره ذنب رحمه ادم عليه السلام ندم",
            dateAdded = BASE_DAY + 15 * DAY
        ),
        buildDua(
            id = "repentance_03",
            title = "الاستغفار والمغفرة بين يدي الله",
            textVocalized = "اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي ظُلْمًا كَثِيرًا، وَلَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ، فَاغْفِرْ لِي مَغْفِرَةً مِنْ عِنْدِكَ وَارْحَمْنِي، إِنَّكَ أَنْتَ الْغَفُورُ الرَّحِيمُ",
            categoryId = "repentance",
            subCategory = "المغفرة والرحمة",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري وصحيح مسلم",
            referenceDetail = "البخاري (834)، مسلم (2705)",
            hadithGrade = "متفق عليه",
            gradeReference = "رواه الشيخان البخاري ومسلم",
            keywords = "مغفره توبه استغفار ذنوب رحمه غفور صلاه",
            dateAdded = BASE_DAY + 14 * DAY
        ),
        buildDua(
            id = "repentance_04",
            title = "طلب العفو والصفح",
            textVocalized = "اللَّهُمَّ إِنَّكَ عَفُوٌّ تُحِبُّ الْعَفْوَ فَاعْفُ عَنِّي",
            categoryId = "repentance",
            subCategory = "سؤال العفو",
            sourceType = SourceType.SUNNAH,
            sourceName = "جامع الترمذي",
            referenceDetail = "حديث رقم 3513",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الترمذي والألباني في صحيح الترمذي",
            keywords = "عفو مغفره توبه استغفار ليله القدر رمضان ذنب",
            dateAdded = BASE_DAY + 13 * DAY
        ),

        // 9. الشفاء والعافية
        buildDua(
            id = "healing_01",
            title = "دعاء الشفاء للمريض",
            textVocalized = "اللَّهُمَّ رَبَّ النَّاسِ، أَذْهِبِ الْبَاسَ، اشْفِهِ وَأَنْتَ الشَّافِي، لَا شِفَاءَ إِلَّا شِفَاؤُكَ، شِفَاءً لَا يُغَادِرُ سَقَمًا",
            categoryId = "healing",
            subCategory = "رقية المريض",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري وصحيح مسلم",
            referenceDetail = "البخاري (5743)، مسلم (2191)",
            hadithGrade = "متفق عليه",
            gradeReference = "رواه الشيخان البخاري ومسلم",
            keywords = "شفاء مريض مرض عافيه سقم بلاء الم دواء رقيه",
            dateAdded = BASE_DAY + 26 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "healing_02",
            title = "دعاء أيوب عليه السلام عند الضر والمرض",
            textVocalized = "أَنِّي مَسَّنِيَ الضُّرُّ وَأَنْتَ أَرْحَمُ الرَّاحِمِينَ",
            categoryId = "healing",
            subCategory = "أدعية قرآنية للشفاء",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الأنبياء، الآية 83",
            keywords = "شفاء ضر مرض بلاء ايوب عليه السلام رحمه عافيه",
            dateAdded = BASE_DAY + 18 * DAY
        ),
        buildDua(
            id = "healing_03",
            title = "دعاء عند الإحساس بالألم في الجسد",
            textVocalized = "بِسْمِ اللَّهِ (ثَلَاثًا)، أَعُوذُ بِاللَّهِ وَقُدْرَتِهِ مِنْ شَرِّ مَا أَجِدُ وَأُحَاذِرُ (سَبْعَ مَرَّاتٍ)",
            categoryId = "healing",
            subCategory = "عند الألم",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2202",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "الم وجع شفاء مرض جسد تعوذ عافيه رقيه",
            dateAdded = BASE_DAY + 17 * DAY
        ),
        buildDua(
            id = "healing_04",
            title = "سؤال العافية في البدن والسمع والبصر",
            textVocalized = "اللَّهُمَّ عَافِنِي فِي بَدَنِي، اللَّهُمَّ عَافِنِي فِي سَمْعِي، اللَّهُمَّ عَافِنِي فِي بَصَرِي، لَا إِلَهَ إِلَّا أَنْتَ",
            categoryId = "healing",
            subCategory = "دوام العافية",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود",
            referenceDetail = "حديث رقم 5090",
            hadithGrade = "حسن",
            gradeReference = "حسّنه الألباني في صحيح أبي داود",
            keywords = "عافيه بدن سمع بصر صحه شفاء صباح مساء",
            dateAdded = BASE_DAY + 16 * DAY
        ),

        // 10. الزواج والذرية الصالحة
        buildDua(
            id = "marriage_01",
            title = "طلب الذرية الطيبة",
            textVocalized = "رَبِّ هَبْ لِي مِنْ لَدُنْكَ ذُرِّيَّةً طَيِّبَةً إِنَّكَ سَمِيعُ الدُّعَاءِ",
            categoryId = "marriage",
            subCategory = "الذرية الصالحة",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة آل عمران، الآية 38",
            keywords = "ذريه طيبه انجاب حمل اولاد ابناء زواج زكريا عليه السلام",
            dateAdded = BASE_DAY + 20 * DAY
        ),
        buildDua(
            id = "marriage_02",
            title = "دعاء زكريا عليه السلام لطلب الذرية",
            textVocalized = "رَبِّ لَا تَذَرْنِي فَرْدًا وَأَنْتَ خَيْرُ الْوَارِثِينَ",
            categoryId = "marriage",
            subCategory = "طلب الولد الصالح",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الأنبياء، الآية 89",
            keywords = "زواج ذريه انجاب اولاد وحده فرد وارثين اسره",
            dateAdded = BASE_DAY + 19 * DAY
        ),
        buildDua(
            id = "marriage_03",
            title = "دعاء التهنئة والبركة للزوجين",
            textVocalized = "بَارَكَ اللَّهُ لَكَ، وَبَارَكَ عَلَيْكَ، وَجَمَعَ بَيْنَكُمَا فِي خَيْرٍ",
            categoryId = "marriage",
            subCategory = "البركة في الزواج",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود وجامع الترمذي",
            referenceDetail = "أبو داود (2130)، الترمذي (1091)",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح أبي داود وصحيح الترمذي",
            keywords = "زواج زوجين بركه عرس موده نكاح خير اسره",
            dateAdded = BASE_DAY + 12 * DAY
        ),
        buildDua(
            id = "marriage_04",
            title = "دعاء عام لتيسير الزواج الصالح",
            textVocalized = "اللَّهُمَّ ارْزُقْنِي زَوْجًا صَالِحًا يَسْكُنُ إِلَيْهِ قَلْبِي، وَيَكُونُ عَوْنًا لِي عَلَى طَاعَتِكَ وَمَرْضَاتِكَ، وَبَارِكْ لَنَا فِي حَيَاتِنَا وَارْزُقْنَا ذُرِّيَّةً صَالِحَةً طَيِّبَةً.",
            categoryId = "marriage",
            subCategory = "تيسير الزواج",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "زواج تيسير زوج صالح زوجه صالحه ذريه موده اسره",
            dateAdded = BASE_DAY + 2 * DAY
        ),

        // 11. قضاء الدين
        buildDua(
            id = "debt_01",
            title = "طلب الغنى عن الحرام وسداد الدين",
            textVocalized = "اللَّهُمَّ اكْفِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَأَغْنِنِي بِفَضْلِكَ عَمَّنْ سِوَاكَ",
            categoryId = "debt",
            subCategory = "سداد الديون",
            sourceType = SourceType.SUNNAH,
            sourceName = "جامع الترمذي",
            referenceDetail = "حديث رقم 3563",
            hadithGrade = "حسن",
            gradeReference = "حسّنه الترمذي والألباني (ورد في قصة المكاتب لطلب سداد الدين)",
            keywords = "دين قضاء الدين سداد ديون حلال غني رزق مال فضل",
            dateAdded = BASE_DAY + 24 * DAY
        ),
        buildDua(
            id = "debt_02",
            title = "الاستعاذة من ضلع الدين وغلبة الرجال",
            textVocalized = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ، وَضَلَعِ الدَّيْنِ وَغَلَبَةِ الرِّجَالِ",
            categoryId = "debt",
            subCategory = "دفع ثقل الدين",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري",
            referenceDetail = "حديث رقم 6369 (جزء من الحديث الجامع)",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه البخاري في صحيحه",
            keywords = "دين ديون قضاء الدين سداد هم حزن ضلع الدين غلبه",
            dateAdded = BASE_DAY + 15 * DAY
        ),
        buildDua(
            id = "debt_03",
            title = "الاستعاذة من المأثم والمغرم",
            textVocalized = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْمَأْثَمِ وَالْمَغْرَمِ",
            categoryId = "debt",
            subCategory = "الوقاية من الدين",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري وصحيح مسلم",
            referenceDetail = "البخاري (832)، مسلم (589)",
            hadithGrade = "متفق عليه",
            gradeReference = "رواه الشيخان البخاري ومسلم",
            keywords = "مغرم دين ديون ماثم سداد قضاء الدين وقايه",
            dateAdded = BASE_DAY + 14 * DAY
        ),
        buildDua(
            id = "debt_04",
            title = "دعاء عام لتيسير سداد الديون",
            textVocalized = "اللَّهُمَّ اقْضِ عَنَّا الدَّيْنَ وَأَغْنِنَا مِنَ الْفَقْرِ، وَسَخِّرْ لَنَا أَبْوَابَ الْحَلَالِ الطَّيِّبِ، وَارْزُقْنَا الْبَرَكَةَ فِي الْقَلِيلِ وَالْكَثِيرِ حَتَّى نُؤَدِّيَ كُلَّ حَقٍّ لِأَهْلِهِ.",
            categoryId = "debt",
            subCategory = "سداد الديون",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "سداد ديون قضاء الدين دين فقر حلال بركه مال حق",
            dateAdded = BASE_DAY + 1 * DAY
        ),

        // 12. الهداية والثبات
        buildDua(
            id = "guidance_01",
            title = "الثبات على الهداية وعدم زيغ القلب",
            textVocalized = "رَبَّنَا لَا تُزِغْ قُلُوبَنَا بَعْدَ إِذْ هَدَيْتَنَا وَهَبْ لَنَا مِنْ لَدُنْكَ رَحْمَةً إِنَّكَ أَنْتَ الْوَهَّابُ",
            categoryId = "guidance",
            subCategory = "ثبات القلب",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة آل عمران، الآية 8",
            keywords = "هدايه ثبات قلب زيغ رحمه استقامه دين",
            dateAdded = BASE_DAY + 25 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "guidance_02",
            title = "يا مقلب القلوب ثبت قلبي",
            textVocalized = "يَا مُقَلِّبَ الْقُلُوبِ ثَبِّتْ قَلْبِي عَلَى دِينِكَ",
            categoryId = "guidance",
            subCategory = "الثبات على الدين",
            sourceType = SourceType.SUNNAH,
            sourceName = "جامع الترمذي",
            referenceDetail = "حديث رقم 2140",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح الترمذي",
            keywords = "ثبات قلب هدايه دين استقامه مقلب القلوب فتنه",
            dateAdded = BASE_DAY + 23 * DAY
        ),
        buildDua(
            id = "guidance_03",
            title = "سؤال الهدى والتقى والعفاف والغنى",
            textVocalized = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْهُدَى وَالتُّقَى وَالْعَفَافَ وَالْغِنَى",
            categoryId = "guidance",
            subCategory = "جوامع الهداية",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2721",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "هدي تقوي عفاف غني هدايه ثبات عفه قناعه",
            dateAdded = BASE_DAY + 21 * DAY
        ),
        buildDua(
            id = "guidance_04",
            title = "الاستعاذة من زوال النعمة وتحول العافية",
            textVocalized = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ زَوَالِ نِعْمَتِكَ، وَتَحَوُّلِ عَافِيَتِكَ، وَفُجَاءَةِ نِقْمَتِكَ، وَجَمِيعِ سَخَطِكَ",
            categoryId = "guidance",
            subCategory = "حفظ النعم والاستقامة",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2739",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "نعمه عافيه ثبات هدايه زوال شكر رضا سخط",
            dateAdded = BASE_DAY + 11 * DAY
        ),

        // 13. الصباح والمساء
        buildDua(
            id = "morning_01",
            title = "دعاء الصباح الجامع",
            textVocalized = "أَصْبَحْنَا وَأَصْبَحَ الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذَا الْيَوْمِ وَخَيْرَ مَا بَعْدَهُ، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذَا الْيَوْمِ وَشَرِّ مَا بَعْدَهُ",
            categoryId = "morning_evening",
            subCategory = "أدعية الصباح",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2723",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "صباح اصبحنا اذكار يوم خير حفظ بدايه اليوم",
            dateAdded = BASE_DAY + 28 * DAY
        ),
        buildDua(
            id = "morning_02",
            title = "دعاء المساء الجامع",
            textVocalized = "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَى كُلِّ شَيْءٍ قَدِيرٌ، رَبِّ أَسْأَلُكَ خَيْرَ مَا فِي هَذِهِ اللَّيْلَةِ وَخَيْرَ مَا بَعْدَهَا، وَأَعُوذُ بِكَ مِنْ شَرِّ مَا فِي هَذِهِ اللَّيْلَةِ وَشَرِّ مَا بَعْدَهَا",
            categoryId = "morning_evening",
            subCategory = "أدعية المساء",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2723",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "مساء امسينا اذكار ليله خير حفظ نهايه اليوم",
            dateAdded = BASE_DAY + 27 * DAY
        ),
        buildDua(
            id = "morning_03",
            title = "دعاء الحفظ في الصباح والمساء",
            textVocalized = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            categoryId = "morning_evening",
            subCategory = "الصباح والمساء (ثلاث مرات)",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود وجامع الترمذي",
            referenceDetail = "أبو داود (5088)، الترمذي (3388)",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح أبي داود وصحيح الترمذي",
            keywords = "صباح مساء حفظ وقايه امان ضرر سميع عليم اذكار",
            dateAdded = BASE_DAY + 19 * DAY
        ),
        buildDua(
            id = "morning_04",
            title = "إعلان الرضا بالله والإسلام والنبي ﷺ",
            textVocalized = "رَضِيتُ بِاللَّهِ رَبًّا، وَبِالْإِسْلَامِ دِينًا، وَبِمُحَمَّدٍ صَلَّى اللَّهُ عَلَيْهِ وَسَلَّمَ نَبِيًّا",
            categoryId = "morning_evening",
            subCategory = "الصباح والمساء",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود",
            referenceDetail = "حديث رقم 5072",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح أبي داود",
            keywords = "رضا صباح مساء اسلام نبي محمد اذكار طمانينه",
            dateAdded = BASE_DAY + 18 * DAY
        ),

        // 14. الدنيا والآخرة
        buildDua(
            id = "dunya_01",
            title = "ربنا آتنا في الدنيا حسنة وفي الآخرة حسنة",
            textVocalized = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            categoryId = "dunya_akhirah",
            subCategory = "أجمع الأدعية",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة البقرة، الآية 201",
            keywords = "دنيا اخره حسنه جامع خير عذاب النار وقايه",
            dateAdded = BASE_DAY + 32 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "dunya_02",
            title = "إصلاح الدين والدنيا والآخرة",
            textVocalized = "اللَّهُمَّ أَصْلِحْ لِي دِينِي الَّذِي هُوَ عِصْمَةُ أَمْرِي، وَأَصْلِحْ لِي دُنْيَايَ الَّتِي فِيهَا مَعَاشِي، وَأَصْلِحْ لِي آخِرَتِي الَّتِي فِيهَا مَعَادِي، وَاجْعَلِ الْحَيَاةَ زِيَادَةً لِي فِي كُلِّ خَيْرٍ، وَاجْعَلِ الْمَوْتَ رَاحَةً لِي مِنْ كُلِّ شَرٍّ",
            categoryId = "dunya_akhirah",
            subCategory = "صلاح الدارين",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2720",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "دين دنيا اخره اصلاح معاش معاد خير حياه موت جامع",
            dateAdded = BASE_DAY + 22 * DAY
        ),
        buildDua(
            id = "dunya_03",
            title = "سؤال العفو والعافية في الدنيا والآخرة",
            textVocalized = "اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي الدُّنْيَا وَالْآخِرَةِ، اللَّهُمَّ إِنِّي أَسْأَلُكَ الْعَفْوَ وَالْعَافِيَةَ فِي دِينِي وَدُنْيَايَ وَأَهْلِي وَمَالِي",
            categoryId = "dunya_akhirah",
            subCategory = "العفو والعافية",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود وابن ماجه",
            referenceDetail = "أبو داود (5074)، ابن ماجه (3871)",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح أبي داود وصحيح ابن ماجه",
            keywords = "عفو عافيه دنيا اخره اهل مال دين صباح مساء حفظ",
            dateAdded = BASE_DAY + 20 * DAY
        ),
        buildDua(
            id = "dunya_04",
            title = "الدعاء الخماسي الجامع",
            textVocalized = "اللَّهُمَّ اغْفِرْ لِي، وَارْحَمْنِي، وَاهْدِنِي، وَعَافِنِي، وَارْزُقْنِي",
            categoryId = "dunya_akhirah",
            subCategory = "جوامع الكلم",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2697",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "مغفره رحمه هدايه عافيه رزق دنيا اخره جامع",
            dateAdded = BASE_DAY + 19 * DAY
        )
    )
}
