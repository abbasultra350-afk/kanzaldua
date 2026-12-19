package com.example.data.seed

import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData.buildDua

internal object DuaSeedGeneralPartB {

    private const val SOURCE_NAME = "صياغة خاصة بتطبيق كنز الدعاء"
    private const val REFERENCE_NOTE = "دعاء عام مباح غير منسوب إلى نصّ شرعي بعينه"
    private const val BASE_DAY = 1768000000000L
    private const val HOUR = 3_600_000L

    val duas: List<DuaEntity> = listOf(
        // 8. أدعية التوبة والاستغفار والمغفرة
        buildDua(
            id = "gen_repentance_01",
            title = "الرجوع إلى الله وطلب التوبة الصادقة",
            textVocalized = "اللهم إنا نرجع إليك بقلوب ترجـو عفوك، ونفوس تعترف بتقصيرها، وأرواح تطمع في رحمتك.\nاللهم اغفر لنا ما أسررنا وما أعلنا، وما أخطأنا فيه بعلم أو بغير علم، وتجاوز عن زلاتنا.\nوطهّر قلوبنا من الذنوب، وأعنّا على ترك المعاصي، وارزقنا توبةً صادقةً لا نعود بعدها إلى الخطأ.",
            categoryId = "repentance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "توبه استغفار مغفره عفو رحمه ذنوب معاصي زلات قلب نقي",
            dateAdded = BASE_DAY + 21 * HOUR
        ),
        buildDua(
            id = "gen_repentance_02",
            title = "فتح أبواب التوبة وإصلاح النيات والأعمال",
            textVocalized = "يا رب، لا تحرمنا سعة مغفرتك بسبب كثرة تقصيرنا، ولا تبعدنا عن رحمتك بسبب ضعفنا.\nاللهم افتح لنا أبواب التوبة، وأصلح نياتنا وأعمالنا، واجعل حاضرنا خيراً من ماضينا.\nوارزقنا قلباً نقياً، ولساناً ذاكراً، وعملاً صالحاً، ونهايةً ترضى عنها.",
            categoryId = "repentance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "مغفره تقصير رحمه توبه نيات اعمال قلب نقي ذاكر خاتمه",
            dateAdded = BASE_DAY + 20 * HOUR
        ),
        buildDua(
            id = "gen_repentance_03",
            title = "غسل القلوب من الذنوب وردّ الحقوق",
            textVocalized = "اللهم اغسل قلوبنا من آثار الذنوب، وامحُ من صحائفنا ما نرجو منك العفو عنه.\nاللهم أعنّا على رد الحقوق إلى أصحابها، وإصلاح ما أفسدناه، والاعتذار لمن أسأنا إليهم.\nواجعل توبتنا بدايةً لحياة أفضل، واملأ أيامنا بالطاعات والخيرات وحسن الخاتمة.",
            categoryId = "repentance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "توبه ذنوب عفو مغفره رد حقوق اصلاح اعتذار طاعات حسن خاتمه",
            dateAdded = BASE_DAY + 19 * HOUR
        ),

        // 9. أدعية الشفاء والعافية
        buildDua(
            id = "gen_healing_01",
            title = "تمام الشفاء وتخفيف آلام المرضى",
            textVocalized = "اللهم يا واسع الرحمة، نسألك شفاءً يطمئن به الجسد، وراحةً تسكن بها النفس، وعافيةً تدوم بها النعم.\nاللهم خفّف آلام المرضى، وأزل عنهم التعب، وارزقهم الصبر والقوة والرجاء.\nواجعل أيامهم القادمة مليئةً بالعافية والفرح، واكتب لهم من فضلك تمام الشفاء.",
            categoryId = "healing",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "شفاء عافيه مرض مريض الم تعب صبر قوه رجاء صحه",
            dateAdded = BASE_DAY + 18 * HOUR
        ),
        buildDua(
            id = "gen_healing_02",
            title = "حفظ الجسد والعافية في السمع والبصر",
            textVocalized = "يا رب، احفظ أجسادنا من الأسقام، وقلوبنا من الأحزان، وأرواحنا من اليأس والقنوط.\nاللهم ارزقنا عافيةً في أبداننا، وسلامةً في أسماعنا وأبصارنا، وقوةً على أداء واجباتنا.\nوألبس كل مريض ثوب الصحة، واجعل له من كل ألم راحةً ومن كل تعب فرجاً.",
            categoryId = "healing",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "عافيه بدن سمع بصر صحه شفاء اسقام مرض مريض الم فرج",
            dateAdded = BASE_DAY + 17 * HOUR
        ),
        buildDua(
            id = "gen_healing_03",
            title = "اللطف بالمرضى وتيسير العلاج",
            textVocalized = "اللهم إنا نسألك لطفاً يرافق المرضى في ساعات ألمهم، ورحمةً تشملهم في ضعفهم وتعبهم.\nاللهم قوّ عزائمهم، ويسّر علاجهم، وبارك في جهود من يرعاهم ويخفف عنهم.\nوارزقهم شفاءً وعافيةً وسكينةً، ولا تجعل المرض يطفئ نور الأمل في قلوبهم.",
            categoryId = "healing",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "لطف مرضي علاج شفاء عافيه سكينه امل الم تعب رحمه",
            dateAdded = BASE_DAY + 16 * HOUR
        ),

        // 10. أدعية الزواج والذرية الصالحة
        buildDua(
            id = "gen_marriage_01",
            title = "تيسير الزواج المبارك والمودة والرحمة",
            textVocalized = "اللهم ارزقنا أزواجاً صالحين وقلوباً رحيمةً ونفوساً طيبةً، واجعل بيننا مودةً ورحمةً وسكناً.\nاللهم يسّر لنا الزواج المبارك، وأبعد عنا الاختيار الذي يحمل لنا الشقاء والضرر.\nواجعل بيوتنا قائمةً على المحبة والاحترام والتفاهم والخوف منك.",
            categoryId = "marriage",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "زواج ازواج صالحين موده رحمه سكن تيسير محبه احترام تفاهم بيت اسره",
            dateAdded = BASE_DAY + 15 * HOUR
        ),
        buildDua(
            id = "gen_marriage_02",
            title = "سؤال الذرية الصالحة وقرة العين",
            textVocalized = "يا رب، ارزقنا ذريةً صالحةً طيبةً، واجعل أبناءنا من أهل الإيمان والأخلاق الحسنة والعمل النافع.\nاللهم ارزق من يتمنى الأبناء فرحةً تملأ قلبه، وأقرّ عينه بما تسكن إليه نفسه.\nواجعل ذريتنا بركةً في حياتنا، وسبباً لصلاح مجتمعنا، وعملاً صالحاً يبقى أثره بعد رحيلنا.",
            categoryId = "marriage",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "ذريه صالحه ابناء اولاد انجاب حمل قره عين فرحه بركه اسره",
            dateAdded = BASE_DAY + 14 * HOUR
        ),
        buildDua(
            id = "gen_marriage_03",
            title = "إصلاح العلاقات الزوجية والود والرضا",
            textVocalized = "اللهم أصلح علاقاتنا، وبارك لنا في أزواجنا وأبنائنا، واجعل بيوتنا مملوءةً بالود والرضا.\nاللهم علّمنا الصبر والتفاهم وحسن العشرة، وأبعد عنا أسباب الفرقة وسوء المعاملة.\nوارزق كل قلب يتمنى الزواج شريكاً صالحاً، وكل أسرة تنتظر الذرية فرحةً جميلةً.",
            categoryId = "marriage",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "زواج ازواج ابناء ود رضا صبر تفاهم حسن عشره شريك صالح ذريه اسره",
            dateAdded = BASE_DAY + 13 * HOUR
        ),

        // 11. أدعية قضاء الدين
        buildDua(
            id = "gen_debt_01",
            title = "قضاء الديون وأداء الأمانات والحقوق",
            textVocalized = "اللهم اقضِ ديوننا، ويسّر أمورنا، وافتح لنا أبواب الرزق الحلال الذي يعيننا على الوفاء بحقوق الناس.\nاللهم أبعد عنا العجز وضيق الحال، وارزقنا حسن التدبير والبركة في المال والعمل.\nوأعنّا على ردّ الأمانات والحقوق، ولا تجعلنا سبباً في ظلم أحد أو تأخير حقه.",
            categoryId = "debt",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "دين ديون قضاء الدين سداد رزق حلال وفاء حقوق امانات عجز ضيق مال",
            dateAdded = BASE_DAY + 12 * HOUR
        ),
        buildDua(
            id = "gen_debt_02",
            title = "تيسير سداد الديون والالتزامات",
            textVocalized = "يا رب، أنت تعلم ما أثقل صدورنا من ديون والتزامات، وما نحمله من هموم بسبب ضيق الحال.\nاللهم يسّر لنا سداد ما علينا، وارزقنا من فضلك رزقاً واسعاً حلالاً طيباً مباركاً.\nوافتح لنا أبواب الفرج، وأغننا بكرمك، وارزقنا القناعة وحسن التصرف.",
            categoryId = "debt",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "ديون دين سداد التزامات هموم ضيق حال رزق حلال فرج قناعه",
            dateAdded = BASE_DAY + 11 * HOUR
        ),
        buildDua(
            id = "gen_debt_03",
            title = "الخلاص من همّ الدين وبركة التنظيم المالي",
            textVocalized = "اللهم لا تجعل الدين همّاً يسرق راحتنا، ولا عبئاً يمنعنا من أداء واجباتنا وحقوق أهلينا.\nاللهم بارك لنا في أرزاقنا، ويسّر لنا أسباب الوفاء بعهودنا، وأعنّا على تنظيم أمورنا المالية.\nواجعل بعد ضيق الحال سعةً، وبعد العسر يسراً، وبعد التعب راحةً وطمأنينة.",
            categoryId = "debt",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "دين هم راحه ارزاق وفاء تنظيم مالي سعه عسر يسر طمانينه سداد ديون",
            dateAdded = BASE_DAY + 10 * HOUR
        ),

        // 12. أدعية الهداية والثبات
        buildDua(
            id = "gen_guidance_01",
            title = "الهداية إلى الحق والبصيرة والثبات",
            textVocalized = "اللهم اهدِ قلوبنا إلى الحق، وثبّتنا على طريق الخير، واجعل أعمالنا خالصةً لوجهك الكريم.\nاللهم أبعد عنا أسباب الضلال والفتنة، وارزقنا بصيرةً تميّز بين الحق والباطل.\nواجعلنا ممن يستمعون القول فيتبعون أحسنه، وممن يسيرون في حياتهم على هداك.",
            categoryId = "guidance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "هدايه ثبات حق خير ضلال فتنه بصيره اخلاص استقامه قلب",
            dateAdded = BASE_DAY + 9 * HOUR
        ),
        buildDua(
            id = "gen_guidance_02",
            title = "الاستقامة في السر والعلن والصحبة الصالحة",
            textVocalized = "يا رب، لا تجعل قلوبنا تميل عن طريقك بعد أن عرّفتنا الخير، ووفّقنا للاستقامة في السر والعلن.\nاللهم ارزقنا صحبةً صالحةً تعيننا على طاعتك، وعلماً نافعاً، وعملاً يرضيك، وخلقاً حسناً.\nوأعنّا على مقاومة الشهوات والفتن، واجعل محبتك أحبّ إلينا من كل شيء.",
            categoryId = "guidance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "استقامه ثبات هدايه صحبه صالحه علم نافع خلق شهوات فتن محبه الله",
            dateAdded = BASE_DAY + 8 * HOUR
        ),
        buildDua(
            id = "gen_guidance_03",
            title = "نور الإيمان والثبات حتى اللقاء",
            textVocalized = "اللهم اجعل الإيمان نوراً في قلوبنا، والصدق زينةً لألسنتنا، والصلاح طريقاً لأعمالنا.\nاللهم إذا ضعفت عزائمنا فقوّنا، وإذا أخطأنا فنبّهنا، وإذا ابتعدنا فردّنا إليك رداً جميلاً.\nوارزقنا الثبات حتى نلقاك، وحسن العمل، وصدق النية، وطيب الأثر بين الناس.",
            categoryId = "guidance",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "ايمان نور صدق صلاح ثبات هدايه نيه حسن عمل طيب اثر",
            dateAdded = BASE_DAY + 7 * HOUR
        ),

        // 13. أدعية الصباح والمساء
        buildDua(
            id = "gen_morning_01",
            title = "دعاء الصباح",
            textVocalized = "اللهم مع إشراقة هذا الصباح، نسألك يوماً مليئاً بالخير والبركة والتوفيق والرضا.\nاللهم احفظنا وأهلنا وأحبابنا، ويسّر لنا أمورنا، واصرف عنا كل سوء وشر.\nواجعل صباحنا بدايةً لأخبار سعيدة وأرزاق واسعة وأعمال صالحة.",
            categoryId = "morning_evening",
            subCategory = "دعاء عام للصباح",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "صباح اشراقه يوم خير بركه توفيق رضا حفظ ارزاق اخبار سعيده",
            dateAdded = BASE_DAY + 6 * HOUR
        ),
        buildDua(
            id = "gen_morning_02",
            title = "دعاء المساء",
            textVocalized = "اللهم في هذا المساء نستودعك قلوبنا وأهلنا وأحلامنا وكل ما نخشى عليه من الأذى.\nاللهم اغفر لنا تقصير يومنا، وأزل عن نفوسنا تعب الساعات، وارزقنا نوماً هادئاً وراحةً جميلة.\nواجعل ليلتنا آمنةً مطمئنةً، وغدنا أجمل مما نرجو ونتمنى.",
            categoryId = "morning_evening",
            subCategory = "دعاء عام للمساء",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "مساء استوداع اهل نوم هادي راحه ليله امنه مطمئنه غد مغفره",
            dateAdded = BASE_DAY + 5 * HOUR
        ),
        buildDua(
            id = "gen_morning_03",
            title = "دعاء لكل يوم",
            textVocalized = "اللهم بارك لنا في ساعات يومنا وليلتنا، واجعل أوقاتنا عامرةً بذكرك وشكرك وحسن عبادتك.\nاللهم ارزقنا خير هذا اليوم، واصرف عنا شر ما فيه، واكتب لنا فيه فرحاً ورزقاً وتيسيراً.\nواجعلنا في كل صباح أقرب إليك، وفي كل مساء أكثر حمداً ورضاً وامتناناً.",
            categoryId = "morning_evening",
            subCategory = "دعاء عام يومي",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "صباح مساء يوم ليله بركه ذكر شكر عباده فرح رزق تيسير حمد رضا",
            dateAdded = BASE_DAY + 4 * HOUR
        ),

        // 14. أدعية الدنيا والآخرة
        buildDua(
            id = "gen_dunya_01",
            title = "الخير والبركة في الدنيا والرحمة في الآخرة",
            textVocalized = "اللهم ارزقنا في دنيانا خيراً وبركةً وسعادةً، وفي آخرتنا رحمةً ومغفرةً ونجاةً من العذاب.\nاللهم اجعل أعمالنا الصالحة نوراً لنا، وأصلح أحوالنا، وبارك لنا في أعمارنا وأرزاقنا.\nواجعل خير أيامنا يوم نلقاك وأنت راضٍ عنا.",
            categoryId = "dunya_akhirah",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "دنيا اخره خير بركه سعاده رحمه مغفره نجاه عذاب اعمال صالحه رضا",
            dateAdded = BASE_DAY + 3 * HOUR
        ),
        buildDua(
            id = "gen_dunya_02",
            title = "الحياة الطيبة وحسن الخاتمة والجنة",
            textVocalized = "يا رب، نسألك حياةً طيبةً يسودها الإيمان والرضا، وخاتمةً حسنةً تملؤها المغفرة والرحمة.\nاللهم لا تشغلنا بنعيم الدنيا عن العمل للآخرة، ولا تحرمنا نصيبنا من الخير في حياتنا.\nواجعلنا من أهل الجنة، وارزقنا فيها نعيمًا لا ينفد، واجمعنا بمن نحب في رحمتك.",
            categoryId = "dunya_akhirah",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "حياه طيبه ايمان رضا خاتمه حسنه مغفره رحمه جنه نعيم دنيا اخره",
            dateAdded = BASE_DAY + 2 * HOUR
        ),
        buildDua(
            id = "gen_dunya_03",
            title = "صلاح الدين والدنيا وحسن الختام",
            textVocalized = "اللهم أصلح لنا ديننا ودنيانا، واجعل أيامنا مليئةً بالطاعات والخيرات والأعمال النافعة.\nاللهم اغفر لنا ولوالدينا ولمن نحب، وارحم ضعفنا، وتجاوز عن أخطائنا، واستر عيوبنا.\nواكتب لنا حسن الختام، ونعيم الجنان، ورضاك الذي لا يعقبه سخط أبداً.",
            categoryId = "dunya_akhirah",
            subCategory = "دعاء عام",
            sourceType = SourceType.GENERAL,
            sourceName = SOURCE_NAME,
            referenceDetail = REFERENCE_NOTE,
            keywords = "دين دنيا اخره طاعات خيرات مغفره والدين ستر عيوب حسن ختام جنان رضا",
            dateAdded = BASE_DAY + 1 * HOUR
        )
    )
}
