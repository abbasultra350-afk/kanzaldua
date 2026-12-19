package com.example.data.repository

import com.example.data.db.DuaDao
import com.example.data.model.CategoryWithCount
import com.example.data.model.DuaUiModel
import com.example.data.model.FavoriteEntity
import com.example.data.seed.DuaSeedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.withContext
import java.util.Calendar

class DuaRepository(private val duaDao: DuaDao) {

    val allDuas: Flow<List<DuaUiModel>> = combine(
        duaDao.observeAllDuas(),
        duaDao.observeCategories(),
        duaDao.observeFavorites()
    ) { duas, categories, favorites ->
        val categoryTitles = categories.associate { it.id to it.title }
        val favoriteMap = favorites.associate { it.duaId to it.savedAt }
        duas.map { entity ->
            DuaUiModel(
                dua = entity,
                categoryTitle = categoryTitles[entity.categoryId].orEmpty(),
                isFavorite = favoriteMap.containsKey(entity.id),
                savedAt = favoriteMap[entity.id]
            )
        }
    }

    val categoriesWithCount: Flow<List<CategoryWithCount>> = combine(
        duaDao.observeCategories(),
        duaDao.observeAllDuas()
    ) { categories, duas ->
        val counts = duas.groupingBy { it.categoryId }.eachCount()
        categories.map { category ->
            CategoryWithCount(
                category = category,
                duaCount = counts[category.id] ?: 0
            )
        }
    }

    val favorites: Flow<List<DuaUiModel>> = combine(
        duaDao.observeFavorites(),
        allDuas
    ) { favoriteRows, duas ->
        val duaMap = duas.associateBy { it.id }
        favoriteRows.mapNotNull { fav -> duaMap[fav.duaId] }
    }

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        duaDao.upsertCategories(DuaSeedData.categories)
        duaDao.upsertDuas(DuaSeedData.duas)
    }

    suspend fun toggleFavorite(duaId: String): Boolean = withContext(Dispatchers.IO) {
        val currentlySaved = duaDao.isFavorite(duaId)
        if (currentlySaved) {
            duaDao.deleteFavorite(duaId)
            false
        } else {
            duaDao.upsertFavorite(FavoriteEntity(duaId = duaId, savedAt = System.currentTimeMillis()))
            true
        }
    }

    fun pickDuaOfTheDay(all: List<DuaUiModel>): DuaUiModel? {
        if (all.isEmpty()) return null
        val candidates = all.filter { it.dua.isFeaturedCandidate }
            .sortedBy { it.dua.id }
            .ifEmpty { all.sortedBy { it.dua.id } }
        val dayOfYear = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
        return candidates[dayOfYear % candidates.size]
    }
}
