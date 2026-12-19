package com.example.data.db

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.data.model.DuaCategoryEntity
import com.example.data.model.DuaEntity
import com.example.data.model.DuaFolderEntity
import com.example.data.model.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DuaDao {

    @Query("SELECT * FROM categories ORDER BY sortOrder ASC")
    fun observeCategories(): Flow<List<DuaCategoryEntity>>

    @Query("SELECT * FROM duas ORDER BY dateAdded DESC, title ASC")
    fun observeAllDuas(): Flow<List<DuaEntity>>

    @Query("SELECT * FROM duas WHERE categoryId = :categoryId ORDER BY sourceType ASC, title ASC")
    fun observeDuasByCategory(categoryId: String): Flow<List<DuaEntity>>

    @Query("SELECT * FROM duas WHERE id = :duaId LIMIT 1")
    fun observeDuaById(duaId: String): Flow<DuaEntity?>

    @Query("SELECT * FROM favorites ORDER BY savedAt DESC")
    fun observeFavorites(): Flow<List<FavoriteEntity>>

    @Query("SELECT * FROM folders ORDER BY createdAt ASC, name ASC")
    fun observeFolders(): Flow<List<DuaFolderEntity>>

    @Query("SELECT COUNT(*) FROM duas")
    suspend fun getDuaCount(): Int

    @Query("SELECT COUNT(*) FROM categories")
    suspend fun getCategoryCount(): Int

    @Upsert
    suspend fun upsertCategories(categories: List<DuaCategoryEntity>)

    @Upsert
    suspend fun upsertDuas(duas: List<DuaEntity>)

    @Upsert
    suspend fun upsertFavorite(favorite: FavoriteEntity)

    @Upsert
    suspend fun upsertFolder(folder: DuaFolderEntity)

    @Query("UPDATE folders SET name = :name WHERE id = :folderId")
    suspend fun renameFolder(folderId: String, name: String)

    @Query("DELETE FROM folders WHERE id = :folderId")
    suspend fun deleteFolderById(folderId: String)

    @Query("UPDATE favorites SET folderId = :folderId, personalNote = :personalNote WHERE duaId = :duaId")
    suspend fun updateFavoriteMeta(duaId: String, folderId: String?, personalNote: String?)

    @Query("DELETE FROM favorites WHERE duaId = :duaId")
    suspend fun deleteFavorite(duaId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE duaId = :duaId)")
    suspend fun isFavorite(duaId: String): Boolean
}
