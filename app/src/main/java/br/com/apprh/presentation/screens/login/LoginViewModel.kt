package br.com.apprh.presentation.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.core.security.SecureStorage
import br.com.apprh.core.utils.CpfUtils
import br.com.apprh.core.utils.DateUtils
import br.com.apprh.domain.usecase.auth.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase,
    private val secureStorage: SecureStorage
) : ViewModel() {

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _loginSuccess = MutableSharedFlow<Unit>()
    val loginSuccess = _loginSuccess.asSharedFlow()

    init {
        if (secureStorage.getRememberAccess()) {
            secureStorage.getCpf()?.let { savedCpf ->
                _state.update { it.copy(cpf = CpfUtils.clean(savedCpf), rememberAccess = true) }
            }
        }
    }

    fun onCpfChange(value: String) {
        val digits = CpfUtils.clean(value).take(11)
        _state.update { it.copy(cpf = digits, cpfError = null, generalError = null) }
    }

    fun onBirthDateChange(value: String) {
        val digits = value.filter { it.isDigit() }.take(8)
        _state.update { it.copy(birthDate = digits, birthDateError = null, generalError = null) }
    }

    fun onRememberChange(value: Boolean) {
        _state.update { it.copy(rememberAccess = value) }
    }

    fun onLogin() {
        val state = _state.value
        var hasError = false

        val cleanCpf = CpfUtils.clean(state.cpf)
        if (!CpfUtils.isValid(cleanCpf)) {
            _state.update { it.copy(cpfError = "CPF inválido") }
            hasError = true
        }

        if (!DateUtils.isValidDate(state.birthDate)) {
            _state.update { it.copy(birthDateError = "Data inválida (DD/MM/AAAA)") }
            hasError = true
        }

        if (hasError) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, generalError = null) }
            when (val result = loginUseCase(cleanCpf, state.birthDate)) {
                is NetworkResult.Success -> {
                    secureStorage.saveRememberAccess(state.rememberAccess)
                    if (state.rememberAccess) secureStorage.saveCpf(cleanCpf)
                    _loginSuccess.emit(Unit)
                }
                is NetworkResult.Error -> {
                    _state.update { it.copy(isLoading = false, generalError = result.message) }
                }
                else -> _state.update { it.copy(isLoading = false) }
            }
        }
    }
}
