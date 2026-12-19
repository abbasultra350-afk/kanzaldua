package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.db.AppDatabase
import com.example.data.repository.DuaRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    private lateinit var database: AppDatabase
    private lateinit var repository: DuaRepository

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        repository = DuaRepository(database.duaDao())
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun `app name matches Kanz Al-Dua in Arabic`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("كَنْزُ الدُّعَاءِ", appName)
    }

    @Test
    fun `seed populates Room database and favorites toggle persists`() = runTest {
        repository.ensureSeeded()

        val categories = repository.categoriesWithCount.first()
        assertEquals(14, categories.size)
        assertTrue(categories.all { it.duaCount >= 4 })

        val added = repository.toggleFavorite("rizq_01")
        assertTrue(added)
        assertTrue(repository.favorites.first().any { it.id == "rizq_01" })

        // Re-running seed on subsequent launch must not throw FOREIGN KEY constraint or lose favorites
        repository.ensureSeeded()
        assertEquals(14, repository.categoriesWithCount.first().size)
        assertTrue(repository.favorites.first().any { it.id == "rizq_01" })

        val removed = repository.toggleFavorite("rizq_01")
        assertFalse(removed)
        assertTrue(repository.favorites.first().isEmpty())
    }

    @Test
    fun `reminder intervals resolve cleanly and dua rotation advances`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        assertEquals(
            com.example.data.model.ReminderInterval.EVERY_15_MIN,
            com.example.data.model.ReminderInterval.fromKey("EVERY_15_MIN")
        )
        assertEquals(
            com.example.data.model.ReminderInterval.EVERY_3_HOURS,
            com.example.data.model.ReminderInterval.fromKey("UNKNOWN")
        )
        val first = com.example.reminder.DuaReminderHelper.pickNextDua(context)
        val second = com.example.reminder.DuaReminderHelper.pickNextDua(context)
        assertTrue(first.id != second.id)
    }
}
