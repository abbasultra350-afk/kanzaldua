package com.example.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class SourceType(val key: String, val arabicLabel: String) {
    QURAN("QURAN", "قرآن كريم"),
    SUNNAH("SUNNAH", "سنة نبوية"),
    GENERAL("GENERAL", "دعاء عام");

    companion object {
        fun fromKey(key: String): SourceType =
            entries.firstOrNull { it.key == key } ?: GENERAL
    }
}

@Entity(tableName = "categories")
data class DuaCategoryEntity(
    @PrimaryKey val id: String,
    val title: String,
    val subtitle: String,
    val iconKey: String,
    val sortOrder: Int
)

@Entity(
    tableName = "duas",
    foreignKeys = [
        ForeignKey(
            entity = DuaCategoryEntity::class,
            parentColumns = ["id"],
            childColumns = ["categoryId"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [
        Index(value = ["categoryId"]),
        Index(value = ["sourceType"])
    ]
)
data class DuaEntity(
    @PrimaryKey val id: String,
    val title: String,
    val textVocalized: String,
    val searchNormalizedText: String,
    val categoryId: String,
    val subCategory: String? = null,
    val sourceType: String,
    val sourceName: String,
    val referenceDetail: String? = null,
    val hadithGrade: String? = null,
    val gradeReference: String? = null,
    val keywords: String,
    val searchNormalizedKeywords: String,
    val dateAdded: Long,
    val isFeaturedCandidate: Boolean = false
) {
    val parsedSourceType: SourceType
        get() = SourceType.fromKey(sourceType)
}

@Entity(
    tableName = "favorites",
    foreignKeys = [
        ForeignKey(
            entity = DuaEntity::class,
            parentColumns = ["id"],
            childColumns = ["duaId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class FavoriteEntity(
    @PrimaryKey val duaId: String,
    val savedAt: Long
)

data class CategoryWithCount(
    val category: DuaCategoryEntity,
    val duaCount: Int
)

data class DuaUiModel(
    val dua: DuaEntity,
    val categoryTitle: String,
    val isFavorite: Boolean,
    val savedAt: Long? = null
) {
    val id: String get() = dua.id
    val sourceType: SourceType get() = dua.parsedSourceType
}

enum class FontScalePreset(val label: String, val scale: Float, val displaySp: Float) {
    SMALL("صغير", 0.88f, 19f),
    MEDIUM("متوسط", 1.0f, 22f),
    LARGE("كبير", 1.18f, 26f),
    XLARGE("كبير جداً", 1.36f, 30f);

    companion object {
        fun nearest(scale: Float): FontScalePreset =
            entries.minByOrNull { kotlin.math.abs(it.scale - scale) } ?: MEDIUM
    }
}

enum class ThemeMode(val key: String) {
    SYSTEM("SYSTEM"),
    LIGHT("LIGHT"),
    DARK("DARK");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: LIGHT
    }
}

data class UserPreferences(
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val fontScale: Float = FontScalePreset.MEDIUM.scale
)
