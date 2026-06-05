package br.com.apprh.presentation.screens.jobs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Job
import br.com.apprh.domain.model.JobModality
import br.com.apprh.domain.repository.JobRepository
import br.com.apprh.domain.usecase.jobs.GetJobsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JobsUiState(
    val jobs: List<Job> = emptyList(),
    val filteredJobs: List<Job> = emptyList(),
    val isLoading: Boolean = true,
    val isRefreshing: Boolean = false,
    val searchQuery: String = "",
    val selectedModality: JobModality? = null,
    val error: String? = null
)

@OptIn(FlowPreview::class)
@HiltViewModel
class JobsViewModel @Inject constructor(
    private val getJobsUseCase: GetJobsUseCase,
    private val jobRepository: JobRepository
) : ViewModel() {

    private val _state = MutableStateFlow(JobsUiState())
    val state = _state.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        collectJobs()
        refresh()
        observeSearch()
    }

    private fun collectJobs() {
        viewModelScope.launch {
            getJobsUseCase().collect { jobs ->
                _state.update { it.copy(jobs = jobs, filteredJobs = applyFilter(jobs, it.searchQuery, it.selectedModality), isLoading = jobs.isEmpty() && it.isLoading) }
            }
        }
    }

    private fun observeSearch() {
        viewModelScope.launch {
            _searchQuery
                .debounce(300)
                .distinctUntilChanged()
                .collect { query ->
                    _state.update { state ->
                        state.copy(
                            searchQuery = query,
                            filteredJobs = applyFilter(state.jobs, query, state.selectedModality)
                        )
                    }
                }
        }
    }

    fun onSearchChange(query: String) {
        _searchQuery.value = query
    }

    fun onModalityFilter(modality: JobModality?) {
        _state.update { state ->
            state.copy(
                selectedModality = modality,
                filteredJobs = applyFilter(state.jobs, state.searchQuery, modality)
            )
        }
    }

    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true, error = null) }
            when (val result = jobRepository.refreshJobs()) {
                is NetworkResult.Error -> _state.update { it.copy(error = result.message) }
                else -> {}
            }
            _state.update { it.copy(isRefreshing = false, isLoading = false) }
        }
    }

    fun onFavoriteJob(jobId: String, isFavorited: Boolean) {
        viewModelScope.launch {
            if (isFavorited) jobRepository.unfavoriteJob(jobId)
            else jobRepository.favoriteJob(jobId)
        }
    }

    private fun applyFilter(
        jobs: List<Job>,
        query: String,
        modality: JobModality?
    ): List<Job> = jobs.filter { job ->
        (query.isBlank() || job.title.contains(query, ignoreCase = true) ||
            job.department.contains(query, ignoreCase = true)) &&
        (modality == null || job.modality == modality)
    }
}
