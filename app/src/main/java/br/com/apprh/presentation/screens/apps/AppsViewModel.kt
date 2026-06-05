package br.com.apprh.presentation.screens.apps

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.mock.MockData
import br.com.apprh.domain.model.AppCategory
import br.com.apprh.domain.model.CorporateApp
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppsUiState(
    val apps: List<CorporateApp> = emptyList(),
    val filteredApps: List<CorporateApp> = emptyList(),
    val selectedCategory: AppCategory? = null,
    val searchQuery: String = "",
    val isLoading: Boolean = false
)

@HiltViewModel
class AppsViewModel @Inject constructor() : ViewModel() {

    private val _state = MutableStateFlow(AppsUiState(isLoading = true))
    val state = _state.asStateFlow()

    init {
        loadApps()
    }

    private fun loadApps() {
        viewModelScope.launch {
            val apps = MockData.corporateApps
            _state.update { it.copy(apps = apps, filteredApps = apps, isLoading = false) }
        }
    }

    fun onSearchChange(query: String) {
        _state.update { state ->
            val filtered = filter(state.apps, query, state.selectedCategory)
            state.copy(searchQuery = query, filteredApps = filtered)
        }
    }

    fun onCategorySelect(category: AppCategory?) {
        _state.update { state ->
            val filtered = filter(state.apps, state.searchQuery, category)
            state.copy(selectedCategory = category, filteredApps = filtered)
        }
    }

    private fun filter(
        apps: List<CorporateApp>,
        query: String,
        category: AppCategory?
    ): List<CorporateApp> = apps.filter { app ->
        (query.isBlank() || app.name.contains(query, ignoreCase = true) ||
            app.description.contains(query, ignoreCase = true)) &&
        (category == null || app.category == category)
    }
}
