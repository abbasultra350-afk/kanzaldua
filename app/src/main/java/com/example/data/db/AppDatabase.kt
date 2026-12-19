package com.example.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.model.DuaCategoryEntity
import com.example.data.model.DuaEntity
import com.example.data.model.DuaFolderEntity
import com.example.data.model.FavoriteEntity

@Database(
    entities = [
        DuaCategoryEntity::class,
        DuaEntity::class,
        DuaFolderEntity::class,
        FavoriteEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun duaDao(): DuaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `folders` (
                        `id` TEXT NOT NULL,
                        `name` TEXT NOT NULL,
                        `createdAt` INTEGER NOT NULL,
                        PRIMARY KEY(`id`)
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `favorites_new` (
                        `duaId` TEXT NOT NULL,
                        `savedAt` INTEGER NOT NULL,
                        `folderId` TEXT,
                        `personalNote` TEXT,
                        PRIMARY KEY(`duaId`),
                        FOREIGN KEY(`duaId`) REFERENCES `duas`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE,
                        FOREIGN KEY(`folderId`) REFERENCES `folders`(`id`) ON UPDATE NO ACTION ON DELETE SET NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    INSERT INTO `favorites_new` (`duaId`, `savedAt`, `folderId`, `personalNote`)
                    SELECT `duaId`, `savedAt`, NULL, NULL FROM `favorites`
                    """.trimIndent()
                )
                db.execSQL("DROP TABLE `favorites`")
                db.execSQL("ALTER TABLE `favorites_new` RENAME TO `favorites`")
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_favorites_folderId` ON `favorites` (`folderId`)")
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kanz_al_dua.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration(false)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
