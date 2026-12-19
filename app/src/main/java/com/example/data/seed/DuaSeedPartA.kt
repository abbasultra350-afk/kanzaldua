package com.example.data.seed

import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData.buildDua

internal object DuaSeedPartA {

    private const val BASE_DAY = 1765000000000L
    private const val DAY = 86_400_000L

    val duas: List<DuaEntity> = listOf(
        // 1. الرزق والبركة
        buildDua(
            id = "rizq_01",
            title = "سؤال الخير والرزق عند الفقر والحاجة",
            textVocalized = "رَبِّ إِنِّي لِمَا أَنْزَلْتَ إِلَيَّ مِنْ خَيْرٍ فَقِيرٌ",
            categoryId = "rizq",
            subCategory = "أدعية قرآنية للرزق",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة القصص، الآية 24",
            keywords = "رزق خير بركه حاجه فقر عمل مال دعاء موسي عليه السلام",
            dateAdded = BASE_DAY + 26 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "rizq_02",
            title = "سؤال العلم النافع والرزق الطيب",
            textVocalized = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا",
            categoryId = "rizq",
            subCategory = "بعد صلاة الفجر",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن ابن ماجه",
            referenceDetail = "حديث رقم 925",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح ابن ماجه",
            keywords = "رزق طيب علم نافع عمل متقبل بركه صباح فجر توفيق مال حلال",
            dateAdded = BASE_DAY + 28 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "rizq_03",
            title = "الكفاية بالحلال والغنى عن الناس",
            textVocalized = "اللَّهُمَّ اكْفِنِي بِحَلَالِكَ عَنْ حَرَامِكَ، وَأَغْنِنِي بِفَضْلِكَ عَمَّنْ سِوَاكَ",
            categoryId = "rizq",
            subCategory = "الحلال والبركة",
            sourceType = SourceType.SUNNAH,
            sourceName = "جامع الترمذي",
            referenceDetail = "حديث رقم 3563",
            hadithGrade = "حسن",
            gradeReference = "حسّنه الترمذي والألباني في صحيح الترمذي",
            keywords = "رزق حلال بركه غني دين قضاء الدين مال فضل كفايه",
            dateAdded = BASE_DAY + 20 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "rizq_04",
            title = "دعاء عام للبركة في الرزق والوقت",
            textVocalized = "اللَّهُمَّ بَارِكْ لِي فِيمَا رَزَقْتَنِي، وَافْتَحْ لِي أَبْوَابَ الْخَيْرِ وَالْبَرَكَةِ، وَارْزُقْنِي رِزْقًا حَلَالًا وَاسِعًا مُبَارَكًا فِيهِ، وَاجْعَلْنِي مِنَ الشَّاكِرِينَ لِنِعَمِكَ.",
            categoryId = "rizq",
            subCategory = "بركة الرزق",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "رزق واسع بركه مال حلال شكر نعم خير",
            dateAdded = BASE_DAY + 5 * DAY
        ),

        // 2. تفريج الكرب والهم والحزن
        buildDua(
            id = "relief_01",
            title = "دعاء ذي النون عند الكرب والضيق",
            textVocalized = "لَا إِلَهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ",
            categoryId = "relief",
            subCategory = "كشف الغم",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الأنبياء، الآية 87",
            keywords = "كرب هم حزن غم ضيق فرج يونس ذو النون شده",
            dateAdded = BASE_DAY + 29 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "relief_02",
            title = "الاستعاذة من الهم والحزن وضلع الدين",
            textVocalized = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ، وَالْعَجْزِ وَالْكَسَلِ، وَالْجُبْنِ وَالْبُخْلِ، وَضَلَعِ الدَّيْنِ وَغَلَبَةِ الرِّجَالِ",
            categoryId = "relief",
            subCategory = "دفع الهم والحزن",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري",
            referenceDetail = "حديث رقم 6369",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه البخاري في صحيحه",
            keywords = "هم حزن كرب عجز كسل دين قضاء الدين غلبه غم ضيق",
            dateAdded = BASE_DAY + 25 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "relief_03",
            title = "الاستغاثة برحمة الله لإصلاح الشأن",
            textVocalized = "اللَّهُمَّ رَحْمَتَكَ أَرْجُو، فَلَا تَكِلْنِي إِلَى نَفْسِي طَرْفَةَ عَيْنٍ، وَأَصْلِحْ لِي شَأْنِي كُلَّهُ، لَا إِلَهَ إِلَّا أَنْتَ",
            categoryId = "relief",
            subCategory = "دعاء المكروب",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود",
            referenceDetail = "حديث رقم 5090",
            hadithGrade = "حسن",
            gradeReference = "حسّنه الألباني في صحيح أبي داود",
            keywords = "كرب هم رحمه حزن ضيق فرج اصلاح الشان توكل",
            dateAdded = BASE_DAY + 19 * DAY
        ),
        buildDua(
            id = "relief_04",
            title = "دعاء عام لتفريج الكرب وانشراح الصدر",
            textVocalized = "اللَّهُمَّ فَرِّجْ هَمِّي، وَنَفِّسْ كَرْبِي، وَأَبْدِلْ حُزْنِي طُمَأْنِينَةً وَرِضًا، وَاجْعَلْ لِي مِنْ كُلِّ ضِيقٍ مَخْرَجًا، وَمِنْ كُلِّ بَلَاءٍ عَافِيَةً.",
            categoryId = "relief",
            subCategory = "طلب الفرج",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "تفريج كرب هم حزن فرج ضيق طمانينه رضا مخرج",
            dateAdded = BASE_DAY + 4 * DAY
        ),

        // 3. الوالدين وبرهما
        buildDua(
            id = "parents_01",
            title = "الدعاء للوالدين بالرحمة",
            textVocalized = "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            categoryId = "parents",
            subCategory = "البر والرحمة",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الإسراء، الآية 24",
            keywords = "والدين بر امي ابي رحمه احياء متوفين ميت تربيه",
            dateAdded = BASE_DAY + 27 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "parents_02",
            title = "طلب المغفرة للوالدين والمؤمنين",
            textVocalized = "رَبَّنَا اغْفِرْ لِي وَلِوَالِدَيَّ وَلِلْمُؤْمِنِينَ يَوْمَ يَقُومُ الْحِسَابُ",
            categoryId = "parents",
            subCategory = "المغفرة للوالدين",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة إبراهيم، الآية 41",
            keywords = "والدين مغفره امي ابي متوفين ميت ابراهيم حساب",
            dateAdded = BASE_DAY + 22 * DAY
        ),
        buildDua(
            id = "parents_03",
            title = "دعاء للميت بالمغفرة والرحمة",
            textVocalized = "اللَّهُمَّ اغْفِرْ لَهُ وَارْحَمْهُ، وَعَافِهِ وَاعْفُ عَنْهُ، وَأَكْرِمْ نُزُلَهُ، وَوَسِّعْ مُدْخَلَهُ، وَاغْسِلْهُ بِالْمَاءِ وَالثَّلْجِ وَالْبَرَدِ، وَنَقِّهِ مِنَ الْخَطَايَا كَمَا نَقَّيْتَ الثَّوْبَ الْأَبْيَضَ مِنَ الدَّنَسِ",
            categoryId = "parents",
            subCategory = "للوالدين المتوفين",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 963",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "ميت متوفي متوفين والدين ابي امي قبر رحمه مغفره جنازه",
            dateAdded = BASE_DAY + 21 * DAY
        ),
        buildDua(
            id = "parents_04",
            title = "دعاء جامع للوالدين الأحياء والمتوفين",
            textVocalized = "اللَّهُمَّ اغْفِرْ لِوَالِدَيَّ، وَارْحَمْهُمَا، وَاجْزِهِمَا عَنِّي خَيْرَ الْجَزَاءِ؛ مَنْ كَانَ مِنْهُمَا حَيًّا فَأَطِلْ عُمْرَهُ عَلَى طَاعَتِكَ وَعَافِيَتِكَ، وَمَنْ تُوُفِّيَ مِنْهُمَا فَأَنِرْ قَبْرَهُ وَاجْعَلْهُ فِي نَعِيمٍ مُقِيمٍ.",
            categoryId = "parents",
            subCategory = "بر الوالدين",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "والدين بر امي ابي احياء متوفين قبر عافيه طاعه رحمه",
            dateAdded = BASE_DAY + 6 * DAY
        ),

        // 4. الأبناء والأسرة
        buildDua(
            id = "children_01",
            title = "صلاح الذرية وإقامة الصلاة",
            textVocalized = "رَبِّ اجْعَلْنِي مُقِيمَ الصَّلَاةِ وَمِنْ ذُرِّيَّتِي رَبَّنَا وَتَقَبَّلْ دُعَاءِ",
            categoryId = "children",
            subCategory = "صلاح الأبناء",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة إبراهيم، الآية 40",
            keywords = "ابناء ذريه اولاد صلاه صلاح اسره قبول دعاء تربيه",
            dateAdded = BASE_DAY + 24 * DAY
        ),
        buildDua(
            id = "children_02",
            title = "تعويذ الأبناء وحفظهم من كل شر",
            textVocalized = "أُعِيذُكُمَا بِكَلِمَاتِ اللَّهِ التَّامَّةِ، مِنْ كُلِّ شَيْطَانٍ وَهَامَّةٍ، وَمِنْ كُلِّ عَيْنٍ لَامَّةٍ",
            categoryId = "children",
            subCategory = "حفظ الأبناء وتحصينهم",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح البخاري",
            referenceDetail = "حديث رقم 3371",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه البخاري في صحيحه (بلفظ تعويذ الحسن والحسين)",
            keywords = "حفظ ابناء اولاد اطفال تحصين عين حسد شيطان اسره تعويذ",
            dateAdded = BASE_DAY + 23 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "children_03",
            title = "المودة في الأزواج وقرة العين بالذرية",
            textVocalized = "رَبَّنَا هَبْ لَنَا مِنْ أَزْوَاجِنَا وَذُرِّيَّاتِنَا قُرَّةَ أَعْيُنٍ وَاجْعَلْنَا لِلْمُتَّقِينَ إِمَامًا",
            categoryId = "children",
            subCategory = "الأسرة الصالحة",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الفرقان، الآية 74",
            keywords = "ابناء اسره ازواج ذريه قره اعين زواج صلاح اولاد موده",
            dateAdded = BASE_DAY + 18 * DAY
        ),
        buildDua(
            id = "children_04",
            title = "دعاء عام لحفظ الأبناء وهدايتهم",
            textVocalized = "اللَّهُمَّ احْفَظْ أَبْنَاءَنَا وَأَهْلَنَا بِحِفْظِكَ، وَأَنْبِتْهُمْ نَبَاتًا حَسَنًا، وَبَارِكْ فِي أَعْمَارِهِمْ وَعُقُولِهِمْ، وَاهْدِهِمْ لِصِرَاطِكَ الْمُسْتَقِيمِ، وَاجْعَلْهُمْ بَارِّينَ صَالِحِينَ نَافِعِينَ.",
            categoryId = "children",
            subCategory = "حفظ وهداية",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "حفظ ابناء اولاد اطفال هدايه صلاح اسره بر",
            dateAdded = BASE_DAY + 7 * DAY
        ),

        // 5. السكينة وراحة القلب والطمأنينة
        buildDua(
            id = "tranquility_01",
            title = "سؤال انشراح الصدر وتيسير الأمر",
            textVocalized = "رَبِّ اشْرَحْ لِي صَدْرِي، وَيَسِّرْ لِي أَمْرِي، وَاحْلُلْ عُقْدَةً مِنْ لِسَانِي، يَفْقَهُوا قَوْلِي",
            categoryId = "tranquility",
            subCategory = "انشراح الصدر",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة طه، الآيات 25–28",
            keywords = "سكينه راحه قلب انشراح صدر طمانينه تيسير قلق كلام عمل",
            dateAdded = BASE_DAY + 30 * DAY,
            isFeaturedCandidate = true
        ),
        buildDua(
            id = "tranquility_02",
            title = "الاستعاذة من القلب الخالي من الخشوع",
            textVocalized = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنْ عِلْمٍ لَا يَنْفَعُ، وَمِنْ قَلْبٍ لَا يَخْشَعُ، وَمِنْ نَفْسٍ لَا تَشْبَعُ، وَمِنْ دَعْوَةٍ لَا يُسْتَجَابُ لَهَا",
            categoryId = "tranquility",
            subCategory = "خشوع القلب وسكينته",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2722",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "قلب خشوع سكينه طمانينه علم نافع نفس قناعه دعاء",
            dateAdded = BASE_DAY + 17 * DAY
        ),
        buildDua(
            id = "tranquility_03",
            title = "طلب تقوى النفس وتزكيتها",
            textVocalized = "اللَّهُمَّ آتِ نَفْسِي تَقْوَاهَا، وَزَكِّهَا أَنْتَ خَيْرُ مَنْ زَكَّاهَا، أَنْتَ وَلِيُّهَا وَمَوْلَاهَا",
            categoryId = "tranquility",
            subCategory = "تزكية النفس",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2722",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "سكينه نفس تقوي تزكيه راحه قلب طمانينه خشوع",
            dateAdded = BASE_DAY + 16 * DAY
        ),
        buildDua(
            id = "tranquility_04",
            title = "دعاء عام للطمأنينة وهدوء البال",
            textVocalized = "اللَّهُمَّ أَنْزِلْ عَلَى قَلْبِي سَكِينَةً تُذْهِبُ الْقَلَقَ، وَطُمَأْنِينَةً تَمْلَأُ الصَّدْرَ رِضًا، وَثَبِّتْنِي عَلَى حُسْنِ الظَّنِّ بِكَ وَالتَّوَكُّلِ عَلَيْكَ.",
            categoryId = "tranquility",
            subCategory = "طمأنينة القلب",
            sourceType = SourceType.GENERAL,
            sourceName = "دعاء عام مباح",
            referenceDetail = "غير منسوب إلى نصّ شرعي بعينه",
            keywords = "سكينه طمانينه راحه قلب قلق توتر رضا هدوء بال توكل",
            dateAdded = BASE_DAY + 3 * DAY
        ),

        // 6. السفر والحفظ
        buildDua(
            id = "travel_01",
            title = "دعاء ركوب الدابة أو المركبة",
            textVocalized = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ، وَإِنَّا إِلَى رَبِّنَا لَمُنْقَلِبُونَ",
            categoryId = "travel",
            subCategory = "الركوب والطريق",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الزخرف، الآيتان 13–14",
            keywords = "سفر ركوب سياره طائره طريق حفظ رحله امان",
            dateAdded = BASE_DAY + 15 * DAY
        ),
        buildDua(
            id = "travel_02",
            title = "دعاء السفر المأثور",
            textVocalized = "اللَّهُمَّ إِنَّا نَسْأَلُكَ فِي سَفَرِنَا هَذَا الْبِرَّ وَالتَّقْوَى، وَمِنَ الْعَمَلِ مَا تَرْضَى، اللَّهُمَّ هَوِّنْ عَلَيْنَا سَفَرَنَا هَذَا وَاطْوِ عَنَّا بُعْدَهُ، اللَّهُمَّ أَنْتَ الصَّاحِبُ فِي السَّفَرِ، وَالْخَلِيفَةُ فِي الْأَهْلِ",
            categoryId = "travel",
            subCategory = "أدعية السفر",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 1342",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "سفر رحله مسافر حفظ اهل طريق بر تقوي امان",
            dateAdded = BASE_DAY + 14 * DAY
        ),
        buildDua(
            id = "travel_03",
            title = "الذكر عند الخروج من المنزل",
            textVocalized = "بِسْمِ اللَّهِ، تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            categoryId = "travel",
            subCategory = "الخروج والحفظ",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود وجامع الترمذي",
            referenceDetail = "أبو داود (5095)، الترمذي (3426)",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح أبي داود وصحيح الترمذي",
            keywords = "خروج منزل حفظ توكل سفر طريق امان كفايه وقايه",
            dateAdded = BASE_DAY + 13 * DAY
        ),
        buildDua(
            id = "travel_04",
            title = "التعوذ بكلمات الله التامات عند النزول",
            textVocalized = "أَعُوذُ بِكَلِمَاتِ اللَّهِ التَّامَّاتِ مِنْ شَرِّ مَا خَلَقَ",
            categoryId = "travel",
            subCategory = "الحفظ في المنزل والمكان",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح مسلم",
            referenceDetail = "حديث رقم 2708",
            hadithGrade = "صحيح",
            gradeReference = "أخرجه مسلم في صحيحه",
            keywords = "حفظ سفر نزول مكان وقايه امان استعاذه شر",
            dateAdded = BASE_DAY + 12 * DAY
        ),

        // 7. العمل والتوفيق والنجاح
        buildDua(
            id = "work_01",
            title = "سؤال التوفيق والرحمة والرشد",
            textVocalized = "رَبَّنَا آتِنَا مِنْ لَدُنْكَ رَحْمَةً وَهَيِّئْ لَنَا مِنْ أَمْرِنَا رَشَدًا",
            categoryId = "work",
            subCategory = "الرشد والتيسير",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة الكهف، الآية 10",
            keywords = "عمل توفيق نجاح رشد تيسير رحمه مشروع قرار وظيفه",
            dateAdded = BASE_DAY + 11 * DAY
        ),
        buildDua(
            id = "work_02",
            title = "دعاء تيسير الأمور الصعبة",
            textVocalized = "اللَّهُمَّ لَا سَهْلَ إِلَّا مَا جَعَلْتَهُ سَهْلًا، وَأَنْتَ تَجْعَلُ الْحَزْنَ إِذَا شِئْتَ سَهْلًا",
            categoryId = "work",
            subCategory = "تيسير العمل والاختبار",
            sourceType = SourceType.SUNNAH,
            sourceName = "صحيح ابن حبان",
            referenceDetail = "حديث رقم 974",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه ابن حجر العسقلاني والألباني",
            keywords = "عمل تيسير سهل نجاح توفيق امتحان دراسه وظيفه صعب",
            dateAdded = BASE_DAY + 27 * DAY
        ),
        buildDua(
            id = "work_03",
            title = "سؤال الزيادة في العلم والفهم",
            textVocalized = "رَبِّ زِدْنِي عِلْمًا",
            categoryId = "work",
            subCategory = "طلب العلم والنجاح",
            sourceType = SourceType.QURAN,
            sourceName = "القرآن الكريم",
            referenceDetail = "سورة طه، الآية 114",
            keywords = "علم دراسه نجاح توفيق فهم امتحان عمل تعلم",
            dateAdded = BASE_DAY + 10 * DAY
        ),
        buildDua(
            id = "work_04",
            title = "طلب العون والتوفيق والسداد",
            textVocalized = "رَبِّ أَعِنِّي وَلَا تُعِنْ عَلَيَّ، وَانْصُرْنِي وَلَا تَنْصُرْ عَلَيَّ، وَاهْدِنِي وَيَسِّرِ الْهُدَى لِي",
            categoryId = "work",
            subCategory = "طلب الإعانة",
            sourceType = SourceType.SUNNAH,
            sourceName = "سنن أبي داود وجامع الترمذي",
            referenceDetail = "أبو داود (1510)، الترمذي (3551)",
            hadithGrade = "صحيح",
            gradeReference = "صحّحه الألباني في صحيح الترمذي",
            keywords = "عمل توفيق نجاح اعانه تيسير نصر هدايه سداد وظيفه",
            dateAdded = BASE_DAY + 9 * DAY
        )
    )
}
