package com.example.data.seed

import com.example.data.model.DuaCategoryEntity
import com.example.data.model.DuaEntity
import com.example.data.model.SourceType
import com.example.data.util.ArabicSearchUtils

object DuaSeedData {

    val categories: List<DuaCategoryEntity> = listOf(
        DuaCategoryEntity(
            id = "rizq",
            title = "أدعية الرزق والبركة",
            subtitle = "طلب الرزق الحلال والبركة والقناعة",
            iconKey = "rizq",
            sortOrder = 1
        ),
        DuaCategoryEntity(
            id = "relief",
            title = "تفريج الكرب والهم والحزن",
            subtitle = "أدعية الفرج عند الضيق والشدة",
            iconKey = "relief",
            sortOrder = 2
        ),
        DuaCategoryEntity(
            id = "parents",
            title = "أدعية الوالدين وبرهما",
            subtitle = "الرحمة والمغفرة للوالدين الأحياء والمتوفين",
            iconKey = "parents",
            sortOrder = 3
        ),
        DuaCategoryEntity(
            id = "children",
            title = "أدعية الأبناء والأسرة",
            subtitle = "صلاح الذرية وحفظ الأبناء ومودة الأسرة",
            iconKey = "children",
            sortOrder = 4
        ),
        DuaCategoryEntity(
            id = "tranquility",
            title = "السكينة وراحة القلب",
            subtitle = "الطمأنينة وانشراح الصدر وزوال القلق",
            iconKey = "tranquility",
            sortOrder = 5
        ),
        DuaCategoryEntity(
            id = "travel",
            title = "أدعية السفر والحفظ",
            subtitle = "الاستوداع والحفظ في الطريق والخروج",
            iconKey = "travel",
            sortOrder = 6
        ),
        DuaCategoryEntity(
            id = "work",
            title = "العمل والتوفيق والنجاح",
            subtitle = "تيسير الأمور والسداد والعلم النافع",
            iconKey = "work",
            sortOrder = 7
        ),
        DuaCategoryEntity(
            id = "repentance",
            title = "التوبة والاستغفار والمغفرة",
            subtitle = "الإنابة وطلب العفو ومحو الذنوب",
            iconKey = "repentance",
            sortOrder = 8
        ),
        DuaCategoryEntity(
            id = "healing",
            title = "أدعية الشفاء والعافية",
            subtitle = "طلب الشفاء من المرض وحفظ العافية",
            iconKey = "healing",
            sortOrder = 9
        ),
        DuaCategoryEntity(
            id = "marriage",
            title = "الزواج والذرية الصالحة",
            subtitle = "التيسير والبركة للزوجين والذرية الطيبة",
            iconKey = "marriage",
            sortOrder = 10
        ),
        DuaCategoryEntity(
            id = "debt",
            title = "أدعية قضاء الدين",
            subtitle = "السداد والكفاية بالحلال والغنى عن الناس",
            iconKey = "debt",
            sortOrder = 11
        ),
        DuaCategoryEntity(
            id = "guidance",
            title = "أدعية الهداية والثبات",
            subtitle = "ثبات القلب على الدين والتقوى والسداد",
            iconKey = "guidance",
            sortOrder = 12
        ),
        DuaCategoryEntity(
            id = "morning_evening",
            title = "أدعية الصباح والمساء",
            subtitle = "أدعية الاستفتاح والحفظ عند الصباح والمساء",
            iconKey = "morning_evening",
            sortOrder = 13
        ),
        DuaCategoryEntity(
            id = "dunya_akhirah",
            title = "أدعية الدنيا والآخرة",
            subtitle = "جوامع الدعاء بخيري الدنيا والآخرة",
            iconKey = "dunya_akhirah",
            sortOrder = 14
        )
    )

    val duas: List<DuaEntity> by lazy {
        DuaSeedPartA.duas +
            DuaSeedPartB.duas +
            DuaSeedGeneralPartA.duas +
            DuaSeedGeneralPartB.duas
    }

    internal fun buildDua(
        id: String,
        title: String,
        textVocalized: String,
        categoryId: String,
        subCategory: String? = null,
        sourceType: SourceType,
        sourceName: String,
        referenceDetail: String? = null,
        hadithGrade: String? = null,
        gradeReference: String? = null,
        keywords: String,
        dateAdded: Long,
        isFeaturedCandidate: Boolean = false
    ): DuaEntity = DuaEntity(
        id = id,
        title = title,
        textVocalized = textVocalized,
        searchNormalizedText = ArabicSearchUtils.normalize(textVocalized),
        categoryId = categoryId,
        subCategory = subCategory,
        sourceType = sourceType.key,
        sourceName = sourceName,
        referenceDetail = referenceDetail,
        hadithGrade = hadithGrade,
        gradeReference = gradeReference,
        keywords = keywords,
        searchNormalizedKeywords = ArabicSearchUtils.normalize(keywords),
        dateAdded = dateAdded,
        isFeaturedCandidate = isFeaturedCandidate
    )
}
