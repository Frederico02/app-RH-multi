package br.com.apprh.presentation.screens.cracha

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.domain.usecase.profile.GetProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

enum class NfcStatus { IDLE, ACTIVE, SUCCESS }

data class CrachaUiState(
    val isFlipped: Boolean = false,
    val nfcStatus: NfcStatus = NfcStatus.IDLE,
    val employeeName: String = "",
    val initials: String = "",
    val position: String = "",
    val department: String = "",
    val matricula: String = "",
    val admissionYear: String = ""
)

private val matriculaByUserId = mapOf(
    "usr_001"  to "004442",
    "usr_test" to "000000",
    "usr_002"  to "016360"
)

@HiltViewModel
class CrachaViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CrachaUiState())
    val state: StateFlow<CrachaUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getProfileUseCase().collect { user ->
                if (user != null) {
                    val parts = user.fullName.trim().split(" ")
                    val initials = buildString {
                        if (parts.isNotEmpty()) append(parts.first().first().uppercaseChar())
                        if (parts.size > 1) append(parts.last().first().uppercaseChar())
                    }
                    _state.update {
                        it.copy(
                            employeeName = user.fullName,
                            initials = initials,
                            position = user.position,
                            department = user.department,
                            admissionYear = user.admissionDate.year.toString(),
                            matricula = matriculaByUserId[user.id] ?: user.id.filter { c -> c.isDigit() }.padStart(6, '0').takeLast(6)
                        )
                    }
                }
            }
        }
    }

    fun onFlipCard() = _state.update { it.copy(isFlipped = !it.isFlipped) }

    fun onActivateNfc() {
        _state.update { it.copy(nfcStatus = NfcStatus.ACTIVE) }
        viewModelScope.launch {
            delay(3_000L)
            _state.update { it.copy(nfcStatus = NfcStatus.SUCCESS) }
            delay(2_000L)
            _state.update { it.copy(nfcStatus = NfcStatus.IDLE) }
        }
    }

    fun onDismissNfc() = _state.update { it.copy(nfcStatus = NfcStatus.IDLE) }
}
