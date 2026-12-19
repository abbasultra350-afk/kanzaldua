package com.example.data.util

import com.example.data.model.DuaUiModel

object ArabicSearchUtils {

    private val DIACRITICS_REGEX = Regex("[\u0610-\u061A\u064B-\u065F\u0670\u06D6-\u06ED\u0640]")
    private val PUNCTUATION_REGEX = Regex("[.,،؛:!?؟«»\"'()\\[\\]{}\\-–—/\\\\]+")
    private val WHITESPACE_REGEX = Regex("\\s+")

    // Common Arabic filler/stop words stripped from natural-language searches
    private val STOP_WORDS = setOf(
        "اريد", "ابغي", "ابحث", "عن", "دعاء", "ادعيه", "ادعية", "دعوه",
        "عند", "الشعور", "شعور", "ب", "في", "من", "الي", "على", "علي",
        "مع", "ان", "هذا", "هذه", "لي", "لنا", "ل", "يا", "ما", "هو", "هي",
        "افضل", "اقوي", "جلب", "طلب", "صيغه", "تيسير"
    )

    // Synonym expansion to support natural Arabic queries like "سداد الديون" -> "دين", "المتوفين" -> "ميت"
    private val SYNONYM_MAP = mapOf(
        "الديون" to listOf("دين", "قضاء"),
        "ديون" to listOf("دين", "قضاء"),
        "دين" to listOf("دين", "قضاء", "هم", "سداد"),
        "سداد" to listOf("قضاء", "دين"),
        "حزن" to listOf("هم", "كرب", "غم", "ضيق"),
        "حزين" to listOf("حزن", "هم", "كرب"),
        "مهموم" to listOf("هم", "كرب", "حزن"),
        "متوفين" to listOf("ميت", "وفاه", "رحمه", "والدين"),
        "متوفي" to listOf("ميت", "رحمه", "مغفره"),
        "المتوفين" to listOf("ميت", "رحمه", "والدين"),
        "الوالدين" to listOf("والد", "امي", "ابي", "بر", "رحمه"),
        "والدي" to listOf("والدين", "امي", "ابي"),
        "ابي" to listOf("والدين", "ميت", "رحمه"),
        "امي" to listOf("والدين", "ميت", "رحمه"),
        "اولاد" to listOf("ابناء", "ذريه", "اولاد", "حفظ"),
        "اطفال" to listOf("ابناء", "ذريه", "حفظ"),
        "ابنائي" to listOf("ابناء", "ذريه", "اسره", "حفظ"),
        "رزق" to listOf("مال", "بركه", "غني", "حلال"),
        "وظيفه" to listOf("عمل", "توفيق", "نجاح", "رزق"),
        "شغل" to listOf("عمل", "توفيق", "رزق"),
        "امتحان" to listOf("توفيق", "نجاح", "علم", "تيسير"),
        "دراسه" to listOf("علم", "نجاح", "توفيق"),
        "قلق" to listOf("سكينه", "طمانينه", "راحه", "قلب", "هم"),
        "توتر" to listOf("سكينه", "طمانينه", "راحه"),
        "خوف" to listOf("حفظ", "امان", "طمانينه", "سكينه"),
        "مرض" to listOf("شفاء", "عافيه", "بلاء", "الم"),
        "مريض" to listOf("شفاء", "عافيه", "الم"),
        "ذنب" to listOf("توبه", "استغفار", "مغفره"),
        "ذنوب" to listOf("توبه", "استغفار", "مغفره"),
        "استغفر" to listOf("استغفار", "توبه", "مغفره"),
        "زوجه" to listOf("زواج", "ذريه", "ازواج", "اسره"),
        "زوج" to listOf("زواج", "ذريه", "اسره"),
        "انجاب" to listOf("ذريه", "اولاد", "زواج"),
        "حمل" to listOf("ذريه", "ابناء"),
        "رحله" to listOf("سفر", "طريق", "حفظ"),
        "مسافر" to listOf("سفر", "حفظ"),
        "ثبات" to listOf("هدايه", "قلب", "دين"),
        "صلاح" to listOf("هدايه", "ثبات", "تقوي"),
        "صباح" to listOf("اصبحنا", "اذكار"),
        "مساء" to listOf("امسينا", "اذكار")
    )

    fun normalize(input: String): String {
        if (input.isBlank()) return ""
        val withoutDiacritics = input.replace(DIACRITICS_REGEX, "")
        val unified = buildString(withoutDiacritics.length) {
            for (ch in withoutDiacritics) {
                when (ch) {
                    'أ', 'إ', 'آ', 'ٱ' -> append('ا')
                    'ة' -> append('ه')
                    'ى' -> append('ي')
                    'ؤ' -> append('و')
                    'ئ' -> append('ي')
                    else -> append(ch.lowercaseChar())
                }
            }
        }
        return unified
            .replace(PUNCTUATION_REGEX, " ")
            .replace(WHITESPACE_REGEX, " ")
            .trim()
    }

    private fun stripLeadingPrefix(token: String): String {
        var current = token
        if (current.length > 4 && current.startsWith("وال")) {
            current = current.removePrefix("وال")
        } else if (current.length > 4 && current.startsWith("بال")) {
            current = current.removePrefix("بال")
        } else if (current.length > 4 && current.startsWith("كال")) {
            current = current.removePrefix("كال")
        } else if (current.length > 4 && current.startsWith("لل")) {
            current = current.removePrefix("لل")
        } else if (current.length > 3 && current.startsWith("ال")) {
            current = current.removePrefix("ال")
        } else if (current.length > 3 && (current.startsWith("و") || current.startsWith("ب") || current.startsWith("ل"))) {
            current = current.substring(1)
        }
        return current
    }

    fun extractQueryTokens(rawQuery: String): List<String> {
        val normalized = normalize(rawQuery)
        if (normalized.isBlank()) return emptyList()
        val rawTokens = normalized.split(" ").filter { it.isNotBlank() }
        val filtered = rawTokens.filterNot { it in STOP_WORDS || (it.length == 1) }
        val baseTokens = if (filtered.isNotEmpty()) filtered else rawTokens
        return baseTokens.flatMap { token ->
            val stemmed = stripLeadingPrefix(token)
            val variants = linkedSetOf(token)
            if (stemmed.length >= 2) variants.add(stemmed)
            variants
        }.distinct()
    }

    fun search(allDuas: List<DuaUiModel>, rawQuery: String): List<DuaUiModel> {
        val normalizedQuery = normalize(rawQuery)
        if (normalizedQuery.isBlank()) return emptyList()

        val coreTokens = extractQueryTokens(rawQuery)
        val expandedTokens = linkedSetOf<String>().apply {
            addAll(coreTokens)
            for (token in coreTokens) {
                SYNONYM_MAP[token]?.let { addAll(it) }
                val stripped = stripLeadingPrefix(token)
                SYNONYM_MAP[stripped]?.let { addAll(it) }
            }
        }

        // Remove filler words like "دعاء" from exact phrase match check if other words exist
        val meaningfulPhrase = normalizedQuery
            .split(" ")
            .filterNot { it in STOP_WORDS }
            .joinToString(" ")
            .trim()

        return allDuas.mapNotNull { item ->
            val dua = item.dua
            val titleNorm = normalize(dua.title)
            val catNorm = normalize(item.categoryTitle)
            val subNorm = normalize(dua.subCategory.orEmpty())
            val keywordsNorm = dua.searchNormalizedKeywords
            val textNorm = dua.searchNormalizedText
            val sourceNorm = normalize(dua.sourceName + " " + dua.referenceDetail.orEmpty())

            var score = 0

            // Exact full phrase or stripped phrase match boosts dramatically
            if (textNorm.contains(normalizedQuery)) score += 60
            if (titleNorm.contains(normalizedQuery)) score += 55
            if (meaningfulPhrase.length >= 2) {
                if (titleNorm.contains(meaningfulPhrase)) score += 45
                if (catNorm.contains(meaningfulPhrase)) score += 40
                if (keywordsNorm.contains(meaningfulPhrase)) score += 35
                if (textNorm.contains(meaningfulPhrase)) score += 30
            }

            var coreHits = 0
            for (token in coreTokens) {
                var tokenMatched = false
                if (titleNorm.contains(token)) {
                    score += 24
                    tokenMatched = true
                }
                if (catNorm.contains(token)) {
                    score += 20
                    tokenMatched = true
                }
                if (subNorm.contains(token)) {
                    score += 18
                    tokenMatched = true
                }
                if (keywordsNorm.contains(token)) {
                    score += 16
                    tokenMatched = true
                }
                if (textNorm.contains(token)) {
                    score += 10
                    tokenMatched = true
                }
                if (sourceNorm.contains(token)) {
                    score += 6
                    tokenMatched = true
                }
                if (tokenMatched) coreHits++
            }

            // Secondary synonyms
            for (syn in expandedTokens) {
                if (syn in coreTokens) continue
                if (catNorm.contains(syn)) score += 11
                if (titleNorm.contains(syn)) score += 10
                if (keywordsNorm.contains(syn)) score += 9
                if (subNorm.contains(syn)) score += 8
                if (textNorm.contains(syn)) score += 4
            }

            // Slight boost if multiple distinct tokens match
            if (coreHits >= 2) score += coreHits * 8

            if (score > 0) item to score else null
        }
            .sortedWith(compareByDescending<Pair<DuaUiModel, Int>> { it.second }.thenBy { it.first.dua.title })
            .map { it.first }
    }
}
