package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.model.CategoryWithCount
import com.example.data.model.DuaUiModel
import com.example.data.model.FolderWithCount
import com.example.data.model.FontScalePreset
import com.example.data.model.SourceType
import com.example.data.model.ThemeMode
import com.example.data.model.UserPreferences
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.repository.DuaRepository
import com.example.data.util.ArabicSearchUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class FavoritesSort {
    RECENT,
    ALPHABETICAL
}

data class KanzUiState(
    val isLoading: Boolean = true,
    val isPrefsLoaded: Boolean = false,
    val categories: List<CategoryWithCount> = emptyList(),
    val allDuas: List<DuaUiModel> = emptyList(),
    val favorites: List<DuaUiModel> = emptyList(),
    val folders: List<FolderWithCount> = emptyList(),
    val duaOfTheDay: DuaUiModel? = null,
    val recentlyAdded: List<DuaUiModel> = emptyList(),
    val curatedHighlights: List<DuaUiModel> = emptyList(),
    val searchQuery: String = "",
    val searchSourceFilter: SourceType? = null,
    val searchResults: List<DuaUiModel> = emptyList(),
    val preferences: UserPreferences = UserPreferences()
)

class KanzViewModel(
    private val duaRepository: DuaRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    private val _searchSourceFilter = MutableStateFlow<SourceType?>(null)
    private val _isSeedComplete = MutableStateFlow(false)
    private val _isPrefsLoaded = MutableStateFlow(false)

    val uiState: StateFlow<KanzUiState> = combine(
        duaRepository.categoriesWithCount,
        duaRepository.allDuas,
        duaRepository.favorites,
        duaRepository.foldersWithCount,
        _searchQuery,
        _searchSourceFilter,
        preferencesRepository.preferences,
        _isSeedComplete,
        _isPrefsLoaded
    ) { values ->
        @Suppress("UNCHECKED_CAST")
        val categories = values[0] as List<CategoryWithCount>
        @Suppress("UNCHECKED_CAST")
        val allDuas = values[1] as List<DuaUiModel>
        @Suppress("UNCHECKED_CAST")
        val favorites = values[2] as List<DuaUiModel>
        @Suppress("UNCHECKED_CAST")
        val folders = values[3] as List<FolderWithCount>
        val query = values[4] as String
        val searchFilter = values[5] as SourceType?
        val prefs = values[6] as UserPreferences
        val seedDone = values[7] as Boolean
        val prefsLoaded = values[8] as Boolean

        val rawSearch = if (query.isBlank()) {
            emptyList()
        } else {
            ArabicSearchUtils.search(allDuas, query)
        }
        val filteredSearch = if (searchFilter != null) {
            rawSearch.filter { it.sourceType == searchFilter }
        } else {
            rawSearch
        }

        val duaOfTheDay = duaRepository.pickDuaOfTheDay(allDuas)
        val recentlyAdded = allDuas
            .sortedByDescending { it.dua.dateAdded }
            .take(5)
        val curatedHighlights = allDuas
            .filter { it.dua.isFeaturedCandidate && it.id != duaOfTheDay?.id }
            .sortedByDescending { it.dua.dateAdded }
            .take(5)

        KanzUiState(
            isLoading = !seedDone && allDuas.isEmpty(),
            isPrefsLoaded = prefsLoaded,
            categories = categories,
            allDuas = allDuas,
            favorites = favorites,
            folders = folders,
            duaOfTheDay = duaOfTheDay,
            recentlyAdded = recentlyAdded,
            curatedHighlights = curatedHighlights,
            searchQuery = query,
            searchSourceFilter = searchFilter,
            searchResults = filteredSearch,
            preferences = prefs
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = KanzUiState()
    )

    init {
        viewModelScope.launch {
            duaRepository.ensureSeeded()
            _isSeedComplete.value = true
        }
        viewModelScope.launch {
            preferencesRepository.preferences.collect {
                if (!_isPrefsLoaded.value) _isPrefsLoaded.value = true
            }
        }
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onSearchSourceFilterChange(filter: SourceType?) {
        _searchSourceFilter.value = filter
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _searchSourceFilter.value = null
    }

    fun toggleFavorite(duaId: String, onResult: ((Boolean) -> Unit)? = null) {
        viewModelScope.launch {
            val saved = duaRepository.toggleFavorite(duaId)
            onResult?.invoke(saved)
        }
    }

    fun createFolder(name: String, onCreated: ((String) -> Unit)? = null) {
        viewModelScope.launch {
            val created = duaRepository.createFolder(name)
            onCreated?.invoke(created.id)
        }
    }

    fun renameFolder(folderId: String, newName: String, onDone: (() -> Unit)? = null) {
        viewModelScope.launch {
            duaRepository.renameFolder(folderId, newName)
            onDone?.invoke()
        }
    }

    fun deleteFolder(folderId: String, onDone: (() -> Unit)? = null) {
        viewModelScope.launch {
            duaRepository.deleteFolder(folderId)
            onDone?.invoke()
        }
    }

    fun updateFavoriteOrganization(
        duaId: String,
        folderId: String?,
        personalNote: String?,
        onDone: (() -> Unit)? = null
    ) {
        viewModelScope.launch {
            duaRepository.updateFavoriteOrganization(duaId, folderId, personalNote)
            onDone?.invoke()
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(mode)
        }
    }

    fun setFontScale(scale: Float) {
        viewModelScope.launch {
            preferencesRepository.setFontScale(scale)
        }
    }

    fun setRemindersEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setRemindersEnabled(enabled)
        }
    }

    fun setReminderInterval(interval: com.example.data.model.ReminderInterval) {
        viewModelScope.launch {
            preferencesRepository.setReminderInterval(interval)
        }
    }

    fun setQuietHoursEnabled(enabled: Boolean) {
        viewModelScope.launch {
            preferencesRepository.setQuietHoursEnabled(enabled)
        }
    }

    fun setQuietStartHour(hour: Int) {
        viewModelScope.launch {
            preferencesRepository.setQuietStartHour(hour)
        }
    }

    fun setQuietEndHour(hour: Int) {
        viewModelScope.launch {
            preferencesRepository.setQuietEndHour(hour)
        }
    }

    fun markNotificationPromptShown() {
        viewModelScope.launch {
            preferencesRepository.markNotificationPromptShown()
        }
    }

    fun recordPopupShown(timestampMillis: Long = System.currentTimeMillis()) {
        viewModelScope.launch {
            preferencesRepository.setLastPopupShownAt(timestampMillis)
        }
    }

    fun stepFontScale(increase: Boolean) {
        val current = uiState.value.preferences.fontScale
        val presets = FontScalePreset.entries
        val currentIdx = presets.indexOf(FontScalePreset.nearest(current))
        val targetIdx = if (increase) {
            (currentIdx + 1).coerceAtMost(presets.lastIndex)
        } else {
            (currentIdx - 1).coerceAtLeast(0)
        }
        setFontScale(presets[targetIdx].scale)
    }

    fun relatedDuasFor(dua: DuaUiModel, allDuas: List<DuaUiModel>): List<DuaUiModel> {
        val sameCategory = allDuas.filter { it.id != dua.id && it.dua.categoryId == dua.dua.categoryId }
        if (sameCategory.size >= 3) return sameCategory.take(4)

        val currentTokens = dua.dua.searchNormalizedKeywords
            .split(" ")
            .filter { it.length >= 3 }
            .toSet()
        val crossCategory = allDuas
            .filter { it.id != dua.id && it.dua.categoryId != dua.dua.categoryId }
            .map { candidate ->
                val overlap = candidate.dua.searchNormalizedKeywords
                    .split(" ")
                    .count { it in currentTokens }
                candidate to overlap
            }
            .filter { it.second > 0 }
            .sortedByDescending { it.second }
            .map { it.first }
        return (sameCategory + crossCategory).distinctBy { it.id }.take(4)
    }
}

class KanzViewModelFactory(
    private val duaRepository: DuaRepository,
    private val preferencesRepository: UserPreferencesRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(KanzViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return KanzViewModel(duaRepository, preferencesRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}
