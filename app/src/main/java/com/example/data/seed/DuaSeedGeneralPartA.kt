package com.example.data.seed

import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData.buildDua

internal object DuaSeedGeneralPartA {

    private const val SOURCE_NAME = "صياغة خاصة بتطبيق كنز الدعاء"
    private const val REFERENCE_NOTE = "دعاء عام مباح غير منسوب إلى نصّ شرعي بعينه"
    private const val BASE_DAY = 1768000000000L
    private const val HOUR = 3_600_000L

    val duas: List<DuaEntity> = listOf(
        // 1. أدعية الرزق والبركة
        buildDua(
            id = "gen_rizq_01",
            title = "طلب الرزق الحلال وبركة العمر والعمل",
            textVocalized = "اللهم يا واسع الفضل والعطاء، ارزقنا رزقاً حلالاً طيباً مباركاً فيه، وافتح لنا أبواب الخير من حيث لا نحتسب.\nاللهم أغننا بفضلك عمّن سواك، وبارك لنا فيما رزقتنا، واجعل أموالنا عوناً لنا على طاعتك وفعل الخير.\nوأبعد عنا الفقر والحاجة، وارزقنا القناعة والرضا وبركة العمر والعمل.",
            categoryId = "rizq",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "رزق بركه حلال طيب عطاء خير فقر حاجه قناعه رضا عمر عمل مال",
            dateAdded = BASE_DAY + 42 * HOUR
        ),
        buildDua(
            id = "gen_rizq_02",
            title = "تيسير أبواب الرزق والسكينة فيه",
            textVocalized = "اللهم ارزقنا رزقاً لا نشقى في طلبه، ولا نفتتن به بعد حصوله، واجعل فيه الخير والبركة والسكينة.\nاللهم يسّر لنا أبواب الرزق، وسخّر لنا من فضلك ما يعيننا على قضاء حوائجنا وتحقيق آمالنا.\nواجعلنا من الشاكرين لنعمك، ولا تجعل الدنيا أكبر همّنا ولا مبلغ علمنا.",
            categoryId = "rizq",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "رزق تيسير بركه سكينه حوائج امال شكر نعم خير",
            dateAdded = BASE_DAY + 41 * HOUR
        ),
        buildDua(
            id = "gen_rizq_03",
            title = "البركة في القليل والكثير وصرف الحرام",
            textVocalized = "يا رب، نسألك من خزائن رحمتك رزقاً واسعاً، وعطاءً جميلاً، وبركةً تملأ أيامنا وحياتنا.\nاللهم بارك لنا في القليل حتى يكفينا، وفي الكثير حتى ينفعنا، واصرف عنا الحرام والشبهات.\nواجعل رزقنا سبباً للسعادة وصلة الرحم ومساعدة المحتاجين ونيل رضاك.",
            categoryId = "rizq",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "رزق واسع بركه قليل كثير حرام شبهات سعاده صله رحم محتاجين",
            dateAdded = BASE_DAY + 40 * HOUR
        ),

        // 2. أدعية تفريج الكرب والهم والحزن
        buildDua(
            id = "gen_relief_01",
            title = "تبديل الحزن فرحاً والضيق فرجاً",
            textVocalized = "اللهم يا مفرّج الهموم، ويا كاشف الغموم، أزل عن قلوبنا ما أثقلها، وعن صدورنا ما ضيّقها.\nاللهم بدّل حزننا فرحاً، وضيقنا فرجاً، وخوفنا أمناً، واجعل لنا من كل عسر يسراً.\nوارزقنا قوة الصبر وحسن الظن بك، ولا تتركنا لضعفنا وحيرتنا طرفة عين.",
            categoryId = "relief",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "كرب هم غم حزن ضيق فرج خوف امن عسر يسر صبر",
            dateAdded = BASE_DAY + 39 * HOUR
        ),
        buildDua(
            id = "gen_relief_02",
            title = "الفرج القريب والخروج من الحيرة",
            textVocalized = "يا رب، إن ضاقت بنا الدنيا فأنت أوسع من كل ضيق، وإن أغلقت الأبواب فأنت فاتح أبواب رحمتك.\nاللهم أخرجنا من ظلمات الحيرة إلى نور الطمأنينة، وأبدل تعب قلوبنا راحةً وسلاماً.\nواكتب لنا فرجاً قريباً ينسينا مرارة الأيام، ويملأ أرواحنا أملاً وشكراً.",
            categoryId = "relief",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "ضيق حيره فرج قريب طمانينه راحه سلام امل شكر هم حزن كرب",
            dateAdded = BASE_DAY + 38 * HOUR
        ),
        buildDua(
            id = "gen_relief_03",
            title = "جبر الخواطر وتخفيف الأعباء",
            textVocalized = "اللهم إنا نستودعك أحزاناً لا يعلمها سواك، وأمنيات طال انتظارها، وقلوباً أنهكها التعب.\nفخفّف عنا ما لا نستطيع حمله، ويسّر لنا ما استعصى علينا، واجبر خواطرنا جبراً جميلاً.\nولا تجعل مصائب الدنيا تكسر رجاءنا في رحمتك، واجعل بعد كل محنة منحةً وخيراً.",
            categoryId = "relief",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "احزان حزن امنيات تعب جبر خواطر محنه مصائب رجاء رحمه فرج هم",
            dateAdded = BASE_DAY + 37 * HOUR
        ),

        // 3. أدعية الوالدين وبرهما
        buildDua(
            id = "gen_parents_01",
            title = "حفظ الوالدين والعون على برّهما",
            textVocalized = "اللهم احفظ والدينا بعينك التي لا تنام، وألبسهما ثوب الصحة والعافية، وأطل في الخير أعمارَهما.\nاللهم اجزهما عنا خير الجزاء، وارزقهما راحة القلب وسعادة الروح وطمأنينة النفس.\nوأعنّا على برّهما والإحسان إليهما، واجعلنا سبباً في فرحتهما ورضاهما.",
            categoryId = "parents",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "والدين بر احسان صحه عافيه امي ابي حفظ سعاده رضا طمانينه",
            dateAdded = BASE_DAY + 36 * HOUR
        ),
        buildDua(
            id = "gen_parents_02",
            title = "الرحمة والمغفرة ورفع مقام الوالدين",
            textVocalized = "يا رب، كما تعبا في تربيتنا ورعايتنا، فارزقهما من رحمتك أوسعها، ومن فضلك أكمله، ومن عطائك أجمله.\nاللهم اغفر لهما ما تقدّم من ذنبهما، وتجاوز عن تقصيرهما، وارفع مقامهما في الدنيا والآخرة.\nواجعل أيامهما مليئة بالسكينة والبركة، ولا تحرمهما لذة العافية وراحة البال.",
            categoryId = "parents",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "والدين تربيه رحمه مغفره سكينه بركه عافيه راحه بال امي ابي",
            dateAdded = BASE_DAY + 35 * HOUR
        ),
        buildDua(
            id = "gen_parents_03",
            title = "دعاء شامل للوالدين الأحياء والمتوفين",
            textVocalized = "اللهم إن كان والدانا أحياءً فاحفظهما وأسعدهما وبارك لهما في صحتهما وأوقاتهما.\nوإن كانا قد انتقلا إلى رحمتك، فاغفر لهما وارحمهما، واجعل لهما نوراً وسعةً ونعيمًا.\nاللهم اجمعنا بهما في مستقر رحمتك، واجعل برّنا بهما عملاً لا ينقطع أجره.",
            categoryId = "parents",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "والدين احياء متوفين ميت رحمه مغفره بر اجر نور نعيم امي ابي",
            dateAdded = BASE_DAY + 34 * HOUR
        ),

        // 4. أدعية الأبناء والأسرة
        buildDua(
            id = "gen_children_01",
            title = "حفظ الأبناء وصلاح أخلاقهم",
            textVocalized = "اللهم احفظ أبناءنا وأهلنا من كل سوء، واملأ قلوبهم بالإيمان والمحبة والرحمة.\nاللهم أنبتهم نباتاً حسناً، وأصلح أخلاقهم، ووفّقهم لكل خير، وأبعد عنهم رفقاء السوء وطرق الضلال.\nواجعلهم قرة أعين لنا، ومن أهل الصلاح والعلم والعمل النافع.",
            categoryId = "children",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "ابناء اولاد اهل حفظ ايمان اخلاق رفقاء سوء قره اعين صلاح علم اسره",
            dateAdded = BASE_DAY + 33 * HOUR
        ),
        buildDua(
            id = "gen_children_02",
            title = "المودة والرحمة في الأسرة والبيوت",
            textVocalized = "يا رب، اجعل بيوتنا عامرةً بالمودة والرحمة، وأبعد عنها الخصام والشقاق وسوء الظن.\nاللهم ألّف بين قلوب أفراد أسرتنا، وارزقنا حسن المعاملة ولين الكلام والصبر عند الاختلاف.\nواجعل اجتماعنا على الخير دائماً، واحفظ محبتنا من كل ما يفسدها.",
            categoryId = "children",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "بيوت اسره موده رحمه خصام الفه محبه حسن معامله صبر",
            dateAdded = BASE_DAY + 32 * HOUR
        ),
        buildDua(
            id = "gen_children_03",
            title = "استوداع الأبناء وحفظهم في مستقبلهم",
            textVocalized = "اللهم استودعناك أبناءنا في خروجهم وعودتهم، وفي صحتهم ومستقبلهم وأيامهم القادمة.\nفاحفظهم من المخاطر والآفات، ووفّقهم في دراستهم وأعمالهم، وافتح لهم أبواب الخير والنجاح.\nواجعلهم صالحين مصلحين، سعداء في حياتهم، قريبين منك في كل أحوالهم.",
            categoryId = "children",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "استوداع ابناء اولاد اطفال حفظ مخاطر دراسه نجاح مستقبل صلاح",
            dateAdded = BASE_DAY + 31 * HOUR
        ),

        // 5. أدعية السكينة وراحة القلب والطمأنينة
        buildDua(
            id = "gen_tranquility_01",
            title = "إنزال السكينة وإبعاد القلق والتفكير",
            textVocalized = "اللهم أنزل على قلوبنا سكينةً تطمئن بها أرواحنا، وراحةً تذهب بها همومنا، ونوراً يبدّد حيرتنا.\nاللهم أبعد عنا القلق وكثرة التفكير، وارزقنا نفساً راضيةً وقلباً مطمئناً وروحاً هادئة.\nواجعلنا نثق بتدبيرك، ونرضى بما قسمت، ونحسن الظن بما تخبئه لنا الأيام.",
            categoryId = "tranquility",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "سكينه راحه قلب طمانينه قلق تفكير رضا ثقه تدبير هموم",
            dateAdded = BASE_DAY + 30 * HOUR
        ),
        buildDua(
            id = "gen_tranquility_02",
            title = "نور الصدر وجمال الرضا بالحاضر",
            textVocalized = "يا رب، اجعل في صدورنا نوراً، وفي أفكارنا هدوءاً، وفي أيامنا أملاً لا ينطفئ.\nاللهم لا تجعلنا أسرى للخوف من المستقبل، ولا للحزن على الماضي، وارزقنا جمال الرضا في الحاضر.\nوأعنّا على تجاوز ما يؤلمنا، واملأ قلوبنا بحبك ورحمتك وسلامك.",
            categoryId = "tranquility",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "نور صدر هدوء امل خوف مستقبل حزن ماضي رضا سلام سكينه قلب",
            dateAdded = BASE_DAY + 29 * HOUR
        ),
        buildDua(
            id = "gen_tranquility_03",
            title = "راحة لا يعقبها قلق وتطهير القلب",
            textVocalized = "اللهم ارزقنا راحةً لا يعقبها قلق، وفرحاً لا يخالطه حزن، وسكينةً تسكن بها نفوسنا.\nاللهم طهّر قلوبنا من الضغينة، وأفكارنا من التشاؤم، وأيامنا من كل ما يعكر صفوها.\nواجعل لنا في كل لحظة سبباً للابتسام، وفي كل ابتلاء باباً للصبر والأجر.",
            categoryId = "tranquility",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "راحه قلق فرح حزن سكينه ضغينه تشاؤم ابتسام صبر اجر قلب",
            dateAdded = BASE_DAY + 28 * HOUR
        ),

        // 6. أدعية السفر والحفظ
        buildDua(
            id = "gen_travel_01",
            title = "الحفظ في السفر والإقامة والعودة بالسلامة",
            textVocalized = "اللهم احفظنا في سفرنا وإقامتنا، وكن لنا رفيقاً في طرقنا، وحارساً لنا من كل مكروه.\nاللهم يسّر لنا الطريق، وبارك لنا في الوقت، واصرف عنا الحوادث والمخاطر وكل سوء.\nوأعدنا إلى أهلنا سالمين مطمئنين، واجعل سفرنا مليئاً بالخير والتوفيق.",
            categoryId = "travel",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "سفر اقامه طريق حوادث مخاطر سلامه حفظ عوده اهل توفيق",
            dateAdded = BASE_DAY + 27 * HOUR
        ),
        buildDua(
            id = "gen_travel_02",
            title = "استوداع النفس والأهل والحفظ في كل مكان",
            textVocalized = "يا رب، نستودعك أنفسنا وأهلنا وأحبابنا في كل مكان، فاحفظنا بحفظك ورعايتك.\nاللهم احمنا من الشرور الظاهرة والباطنة، ومن الحوادث والأمراض والمخاطر، ويسّر لنا أسباب السلامة.\nواجعلنا في كل طريق آمنين، وفي كل مكان محفوظين، وبفضلك مطمئنين.",
            categoryId = "travel",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "استوداع حفظ رعايه اهل احباب شرور حوادث امراض سلامه امان طريق سفر",
            dateAdded = BASE_DAY + 26 * HOUR
        ),
        buildDua(
            id = "gen_travel_03",
            title = "سفر الخير والبركة وتيسير المشقة",
            textVocalized = "اللهم اجعل سفرنا سفر خير وبركة، واكتب لنا فيه المنفعة والسلامة والعودة الطيبة.\nاللهم سخّر لنا من يعيننا، ويسّر لنا ما نحتاج إليه، وأبعد عنا التعب والمشقة والضرر.\nواجعل خطواتنا محفوظةً برحمتك، ونهايتنا فرحاً وسلاماً وشكراً لك.",
            categoryId = "travel",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "سفر خير بركه منفعه سلامه عوده مشقه تعب حفظ رحمه رحله",
            dateAdded = BASE_DAY + 25 * HOUR
        ),

        // 7. أدعية العمل والتوفيق والنجاح
        buildDua(
            id = "gen_work_01",
            title = "التوفيق والإخلاص والإتقان في العمل",
            textVocalized = "اللهم وفّقنا في أعمالنا، وبارك لنا في جهودنا، وافتح لنا أبواب النجاح والرزق الحلال.\nاللهم ارزقنا الإخلاص والإتقان، وحسن التدبير، وسداد الرأي، واجعل أعمالنا نافعةً لنا وللناس.\nوأبعد عنا الكسل والعجز والتردد، وارزقنا همةً عاليةً وعزيمةً صادقة.",
            categoryId = "work",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "عمل توفيق نجاح رزق اخلاص اتقان تدبير سداد كسل عجز همه عزيمه وظيفه",
            dateAdded = BASE_DAY + 24 * HOUR
        ),
        buildDua(
            id = "gen_work_02",
            title = "تيسير الصعاب والفرص الطيبة والقرارات الحكيمة",
            textVocalized = "يا رب، يسّر لنا الصعاب، وقرّب لنا ما فيه الخير، واصرف عنا كل طريق يحمل لنا الضرر.\nاللهم اجعل تعبنا مثمراً، وسعينا مباركاً، وطموحاتنا محققةً فيما يرضيك وينفعنا.\nوارزقنا فرصاً طيبةً، وقرارات حكيمةً، وقلوباً لا تيأس من رحمتك.",
            categoryId = "work",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "عمل تيسير صعاب خير سعي طموحات فرص قرارات نجاح توفيق",
            dateAdded = BASE_DAY + 23 * HOUR
        ),
        buildDua(
            id = "gen_work_03",
            title = "القبول وبركة الوقت وتيسير المهام",
            textVocalized = "اللهم ارزقنا عملاً صالحاً ورزقاً مباركاً ونجاحاً يقرّبنا منك ولا يشغلنا عن طاعتك.\nاللهم اجعل لنا قبولاً في الأرض، وبركةً في الوقت، وتيسيراً في المهام، وتوفيقاً في كل خطوة.\nواكتب لنا ثمرةً طيبةً لجهودنا، واصرف عنا الغرور والرياء وحب الظهور.",
            categoryId = "work",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "عمل صالح رزق نجاح قبول بركه وقت تيسير مهام توفيق غرور رياء",
            dateAdded = BASE_DAY + 22 * HOUR
        )
    )
}
