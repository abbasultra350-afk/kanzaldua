package com.example.data.repository

import com.example.data.db.DuaDao
import com.example.data.model.CategoryWithCount
import com.example.data.model.DuaFolderEntity
import com.example.data.model.DuaUiModel
import com.example.data.model.FavoriteEntity
import com.example.data.model.FolderWithCount
import com.example.data.seed.DuaSeedData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.withContext
import java.util.Calendar
import java.util.UUID

class DuaRepository(private val duaDao: DuaDao) {

    val allDuas: Flow<List<DuaUiModel>> = combine(
        duaDao.observeAllDuas(),
        duaDao.observeCategories(),
        duaDao.observeFavorites(),
        duaDao.observeFolders()
    ) { duas, categories, favorites, folders ->
        val categoryTitles = categories.associate { it.id to it.title }
        val favoriteMap = favorites.associateBy { it.duaId }
        val folderNames = folders.associate { it.id to it.name }
        duas.map { entity ->
            val fav = favoriteMap[entity.id]
            DuaUiModel(
                dua = entity,
                categoryTitle = categoryTitles[entity.categoryId].orEmpty(),
                isFavorite = fav != null,
                savedAt = fav?.savedAt,
                folderId = fav?.folderId,
                folderName = fav?.folderId?.let { folderNames[it] },
                personalNote = fav?.personalNote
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

    val foldersWithCount: Flow<List<FolderWithCount>> = combine(
        duaDao.observeFolders(),
        duaDao.observeFavorites()
    ) { folders, favorites ->
        val counts = favorites.mapNotNull { it.folderId }.groupingBy { it }.eachCount()
        folders.map { folder ->
            FolderWithCount(
                folder = folder,
                duaCount = counts[folder.id] ?: 0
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

    suspend fun createFolder(name: String): DuaFolderEntity = withContext(Dispatchers.IO) {
        val trimmed = name.trim()
        val entity = DuaFolderEntity(
            id = "fld_${UUID.randomUUID().toString().take(8)}",
            name = trimmed,
            createdAt = System.currentTimeMillis()
        )
        duaDao.upsertFolder(entity)
        entity
    }

    suspend fun renameFolder(folderId: String, newName: String) = withContext(Dispatchers.IO) {
        val trimmed = newName.trim()
        if (trimmed.isNotEmpty()) {
            duaDao.renameFolder(folderId, trimmed)
        }
    }

    suspend fun deleteFolder(folderId: String) = withContext(Dispatchers.IO) {
        duaDao.deleteFolderById(folderId)
    }

    suspend fun updateFavoriteOrganization(
        duaId: String,
        folderId: String?,
        personalNote: String?
    ) = withContext(Dispatchers.IO) {
        val cleanNote = personalNote?.trim()?.takeIf { it.isNotEmpty() }
        if (!duaDao.isFavorite(duaId)) {
            duaDao.upsertFavorite(
                FavoriteEntity(
                    duaId = duaId,
                    savedAt = System.currentTimeMillis(),
                    folderId = folderId,
                    personalNote = cleanNote
                )
            )
        } else {
            duaDao.updateFavoriteMeta(duaId, folderId, cleanNote)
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
