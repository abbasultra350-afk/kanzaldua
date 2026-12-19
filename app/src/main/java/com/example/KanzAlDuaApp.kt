package com.example

import android.app.Application
import com.example.data.db.AppDatabase
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.DuaRepository

class KanzAlDuaApp : Application() {

    lateinit var duaRepository: DuaRepository
        private set

    lateinit var preferencesRepository: UserPreferencesRepository
        private set

    override fun onCreate() {
        super.onCreate()
        val database = AppDatabase.getInstance(this)
        duaRepository = DuaRepository(database.duaDao())
        preferencesRepository = UserPreferencesRepository(this)
    }
}
