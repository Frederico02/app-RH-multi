package br.com.apprh.presentation.screens.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.domain.usecase.auth.LogoutUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsState(
    val notificationsEnabled: Boolean = true,
    val feedNotifications: Boolean = true,
    val jobNotifications: Boolean = true,
    val urgentNotifications: Boolean = true,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val showLogoutDialog: Boolean = false
)

enum class ThemeMode(val label: String) {
    LIGHT("Claro"),
    DARK("Escuro"),
    SYSTEM("Sistema")
}

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val logoutUseCase: LogoutUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SettingsState())
    val state = _state.asStateFlow()

    private val _logoutEvent = MutableSharedFlow<Unit>()
    val logoutEvent = _logoutEvent.asSharedFlow()

    fun onNotificationsToggle(enabled: Boolean) = _state.update { it.copy(notificationsEnabled = enabled) }
    fun onFeedNotificationsToggle(enabled: Boolean) = _state.update { it.copy(feedNotifications = enabled) }
    fun onJobNotificationsToggle(enabled: Boolean) = _state.update { it.copy(jobNotifications = enabled) }
    fun onUrgentNotificationsToggle(enabled: Boolean) = _state.update { it.copy(urgentNotifications = enabled) }
    fun onThemeChange(mode: ThemeMode) = _state.update { it.copy(themeMode = mode) }
    fun showLogoutDialog() = _state.update { it.copy(showLogoutDialog = true) }
    fun dismissLogoutDialog() = _state.update { it.copy(showLogoutDialog = false) }

    fun logout() {
        viewModelScope.launch {
            logoutUseCase()
            _logoutEvent.emit(Unit)
        }
    }
}
