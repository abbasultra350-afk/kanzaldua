package com.example

import com.example.data.model.DuaUiModel
import com.example.data.model.SourceType
import com.example.data.seed.DuaSeedData
import com.example.data.util.ArabicSearchUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class KanzAlDuaSearchAndSeedTest {

    private val allUiModels: List<DuaUiModel> by lazy {
        val catMap = DuaSeedData.categories.associateBy { it.id }
        DuaSeedData.duas.map { dua ->
            DuaUiModel(
                dua = dua,
                categoryTitle = catMap[dua.categoryId]?.title.orEmpty(),
                isFavorite = false
            )
        }
    }

    @Test
    fun `seed contains all 14 categories with valid duas`() {
        assertEquals(14, DuaSeedData.categories.size)
        val counts = DuaSeedData.duas.groupingBy { it.categoryId }.eachCount()
        DuaSeedData.categories.forEach { category ->
            val count = counts[category.id] ?: 0
            assertTrue("Category ${category.id} must have at least 7 duas, got $count", count >= 7)
        }
        assertEquals(98, DuaSeedData.duas.size)

        val customGeneral = DuaSeedData.duas.filter { it.id.startsWith("gen_") }
        assertEquals(42, customGeneral.size)
        customGeneral.forEach { dua ->
            assertEquals(SourceType.GENERAL, dua.parsedSourceType)
            assertEquals("صياغة خاصة بتطبيق كنز الدعاء", dua.sourceName)
            assertTrue(dua.hadithGrade == null)
            assertTrue(dua.gradeReference == null)
        }
    }

    @Test
    fun `all duas have unique IDs and strict source verification fields`() {
        val ids = DuaSeedData.duas.map { it.id }
        assertEquals(ids.size, ids.toSet().size)

        DuaSeedData.duas.forEach { dua ->
            assertTrue(dua.title.isNotBlank())
            assertTrue(dua.textVocalized.isNotBlank())
            assertTrue(dua.sourceName.isNotBlank())

            when (dua.parsedSourceType) {
                SourceType.QURAN -> {
                    assertNotNull("Quran dua ${dua.id} must have Surah/Ayah detail", dua.referenceDetail)
                    assertTrue(dua.referenceDetail!!.contains("سورة"))
                }
                SourceType.SUNNAH -> {
                    assertNotNull("Sunnah dua ${dua.id} must have referenceDetail", dua.referenceDetail)
                    assertNotNull("Sunnah dua ${dua.id} must have hadithGrade", dua.hadithGrade)
                    assertNotNull("Sunnah dua ${dua.id} must have gradeReference", dua.gradeReference)
                }
                SourceType.GENERAL -> {
                    assertFalse(
                        "General dua ${dua.id} must not claim Quran or Sahih attribution",
                        dua.sourceName.contains("القرآن") || dua.sourceName.contains("صحيح")
                    )
                }
            }
        }
    }

    @Test
    fun `natural Arabic queries return relevant categories and duas`() {
        val cases = listOf(
            "أريد دعاءً للرزق" to "rizq",
            "دعاء عند الشعور بالحزن" to "relief",
            "دعاء للوالدين المتوفين" to "parents",
            "دعاء لحفظ الأبناء" to "children",
            "دعاء عند السفر" to "travel",
            "دعاء لتيسير العمل" to "work",
            "دعاء لسداد الديون" to "debt"
        )

        cases.forEach { (query, expectedCategoryId) ->
            val results = ArabicSearchUtils.search(allUiModels, query)
            assertTrue("Query '$query' should return results", results.isNotEmpty())
            assertTrue(
                "Query '$query' top 3 should include category '$expectedCategoryId'",
                results.take(3).any { it.dua.categoryId == expectedCategoryId }
            )
        }
    }

    @Test
    fun `tashkeel-insensitive substring search finds vocalized Quran verse`() {
        val results = ArabicSearchUtils.search(allUiModels, "لا اله الا انت سبحانك")
        assertTrue(results.any { it.id == "relief_01" })
    }
}
