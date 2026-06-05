package br.com.apprh.presentation.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.User
import br.com.apprh.domain.repository.ProfileRepository
import br.com.apprh.domain.usecase.auth.LogoutUseCase
import br.com.apprh.domain.usecase.profile.GetProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ProfileUiState(
    val user: User? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val profileRepository: ProfileRepository,
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ProfileUiState())
    val state = _state.asStateFlow()

    private val _logoutEvent = MutableSharedFlow<Unit>()
    val logoutEvent = _logoutEvent.asSharedFlow()

    init {
        collectProfile()
        refresh()
    }

    private fun collectProfile() {
        viewModelScope.launch {
            getProfileUseCase().collect { user ->
                _state.update { it.copy(user = user, isLoading = user == null && it.isLoading) }
            }
        }
    }

    private fun refresh() {
        viewModelScope.launch {
            when (val result = profileRepository.refreshProfile()) {
                is NetworkResult.Error -> _state.update { it.copy(error = result.message, isLoading = false) }
                else -> _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _logoutEvent.emit(Unit)
        }
    }
}
