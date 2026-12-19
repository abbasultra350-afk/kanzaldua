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

    @Test
    fun `dua of the day notification formatting and direct copy receiver work`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val daily = com.example.reminder.DuaReminderHelper.pickDuaOfTheDayEntity()
        val formatted = com.example.reminder.DuaReminderHelper.formatPlainShareText(context, daily)
        assertTrue(formatted.contains(daily.textVocalized))
        assertTrue(formatted.contains("كَنْزُ الدُّعَاءِ"))

        val receiver = com.example.reminder.DuaCopyReceiver()
        val copyIntent = android.content.Intent(com.example.reminder.DuaCopyReceiver.ACTION_COPY_DUA).apply {
            putExtra(com.example.reminder.DuaCopyReceiver.EXTRA_COPY_TITLE, daily.title)
            putExtra(com.example.reminder.DuaCopyReceiver.EXTRA_COPY_TEXT, formatted)
        }
        receiver.onReceive(context, copyIntent)

        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        val copiedText = clipboard.primaryClip?.getItemAt(0)?.text?.toString()
        assertEquals(formatted, copiedText)
    }

    @Test
    fun `custom folders and personal notes persist and deleting folder keeps favorite`() = runTest {
        repository.ensureSeeded()
        repository.toggleFavorite("rizq_01")

        val folder = repository.createFolder("أدعية الصباح")
        assertEquals(1, repository.foldersWithCount.first().size)

        repository.updateFavoriteOrganization("rizq_01", folder.id, "أقرأه بعد صلاة الفجر")
        val savedAfterOrg = repository.favorites.first().first { it.id == "rizq_01" }
        assertEquals(folder.id, savedAfterOrg.folderId)
        assertEquals("أدعية الصباح", savedAfterOrg.folderName)
        assertEquals("أقرأه بعد صلاة الفجر", savedAfterOrg.personalNote)
        assertEquals(1, repository.foldersWithCount.first().first().duaCount)

        repository.renameFolder(folder.id, "أدعية الفجر")
        assertEquals("أدعية الفجر", repository.favorites.first().first { it.id == "rizq_01" }.folderName)

        // Deleting folder sets folderId to NULL without deleting the saved favorite or its note
        repository.deleteFolder(folder.id)
        assertTrue(repository.foldersWithCount.first().isEmpty())
        val afterDelete = repository.favorites.first().first { it.id == "rizq_01" }
        assertEquals(null, afterDelete.folderId)
        assertEquals("أقرأه بعد صلاة الفجر", afterDelete.personalNote)
    }

    @Test
    fun `quiet hours handles overnight, same-day, disabled, and equal bounds accurately`() {
        val utils = com.example.reminder.QuietHoursUtils
        // Disabled always returns false
        assertFalse(utils.isWithinQuietHours(hourOfDay = 23, enabled = false, startHour = 22, endHour = 7))
        // Overnight 22 -> 7
        assertTrue(utils.isWithinQuietHours(hourOfDay = 22, enabled = true, startHour = 22, endHour = 7))
        assertTrue(utils.isWithinQuietHours(hourOfDay = 2, enabled = true, startHour = 22, endHour = 7))
        assertTrue(utils.isWithinQuietHours(hourOfDay = 6, enabled = true, startHour = 22, endHour = 7))
        assertFalse(utils.isWithinQuietHours(hourOfDay = 7, enabled = true, startHour = 22, endHour = 7))
        assertFalse(utils.isWithinQuietHours(hourOfDay = 15, enabled = true, startHour = 22, endHour = 7))
        // Same-day 13 -> 15
        assertTrue(utils.isWithinQuietHours(hourOfDay = 13, enabled = true, startHour = 13, endHour = 15))
        assertTrue(utils.isWithinQuietHours(hourOfDay = 14, enabled = true, startHour = 13, endHour = 15))
        assertFalse(utils.isWithinQuietHours(hourOfDay = 15, enabled = true, startHour = 13, endHour = 15))
        // Equal start and end disables quiet window
        assertFalse(utils.isWithinQuietHours(hourOfDay = 10, enabled = true, startHour = 10, endHour = 10))
        // Arabic hour formatting
        assertEquals("12:00 ص", utils.formatArabicHour(0))
        assertEquals("7:00 ص", utils.formatArabicHour(7))
        assertEquals("12:00 م", utils.formatArabicHour(12))
        assertEquals("10:00 م", utils.formatArabicHour(22))
    }

    @Test
    fun `dua card share styles expose calm emerald, ivory, and night themes`() {
        val styles = com.example.ui.util.DuaCardStyle.entries
        assertEquals(3, styles.size)
        assertTrue(styles.all { it.label.isNotBlank() })
        assertEquals("الزمردي", com.example.ui.util.DuaCardStyle.EMERALD.label)
        assertEquals("العاجي", com.example.ui.util.DuaCardStyle.IVORY.label)
        assertEquals("الليلي", com.example.ui.util.DuaCardStyle.NIGHT.label)
    }
}
