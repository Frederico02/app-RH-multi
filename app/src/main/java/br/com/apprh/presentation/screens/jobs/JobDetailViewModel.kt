package br.com.apprh.presentation.screens.jobs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Job
import br.com.apprh.domain.repository.JobRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class JobDetailUiState(
    val job: Job? = null,
    val isLoading: Boolean = true,
    val isApplying: Boolean = false,
    val applySuccess: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class JobDetailViewModel @Inject constructor(
    private val jobRepository: JobRepository
) : ViewModel() {

    private val _state = MutableStateFlow(JobDetailUiState())
    val state = _state.asStateFlow()

    fun loadJob(jobId: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            when (val result = jobRepository.getJobById(jobId)) {
                is NetworkResult.Success -> _state.update { it.copy(job = result.data, isLoading = false) }
                is NetworkResult.Error -> _state.update { it.copy(error = result.message, isLoading = false) }
                else -> {}
            }
        }
    }

    fun applyToJob() {
        val jobId = _state.value.job?.id ?: return
        viewModelScope.launch {
            _state.update { it.copy(isApplying = true) }
            when (val result = jobRepository.applyToJob(jobId)) {
                is NetworkResult.Success -> _state.update { it.copy(isApplying = false, applySuccess = true) }
                is NetworkResult.Error -> _state.update { it.copy(isApplying = false, error = result.message) }
                else -> {}
            }
        }
    }

    fun toggleFavorite() {
        val job = _state.value.job ?: return
        viewModelScope.launch {
            if (job.isFavorited) jobRepository.unfavoriteJob(job.id)
            else jobRepository.favoriteJob(job.id)
            _state.update { it.copy(job = job.copy(isFavorited = !job.isFavorited)) }
        }
    }
}
