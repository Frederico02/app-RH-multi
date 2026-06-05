package br.com.apprh.presentation.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Address
import br.com.apprh.domain.model.User
import br.com.apprh.domain.repository.ProfileRepository
import br.com.apprh.domain.usecase.profile.GetProfileUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class EditProfileState(
    val preferredName: String = "",
    val phone: String = "",
    val email: String = "",
    val street: String = "",
    val number: String = "",
    val complement: String = "",
    val neighborhood: String = "",
    val city: String = "",
    val state: String = "",
    val zipCode: String = "",
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class EditProfileViewModel @Inject constructor(
    private val getProfileUseCase: GetProfileUseCase,
    private val profileRepository: ProfileRepository
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState(isLoading = true))
    val state = _state.asStateFlow()

    private val _saveSuccess = MutableSharedFlow<Unit>()
    val saveSuccess = _saveSuccess.asSharedFlow()

    init {
        loadProfile()
    }

    private fun loadProfile() {
        viewModelScope.launch {
            val user = getProfileUseCase().first()
            user?.let { u ->
                _state.update {
                    it.copy(
                        preferredName = u.preferredName,
                        phone = u.phone,
                        email = u.email,
                        street = u.address.street,
                        number = u.address.number,
                        complement = u.address.complement ?: "",
                        neighborhood = u.address.neighborhood,
                        city = u.address.city,
                        state = u.address.state,
                        zipCode = u.address.zipCode,
                        isLoading = false
                    )
                }
            } ?: _state.update { it.copy(isLoading = false) }
        }
    }

    fun onFieldChange(field: String, value: String) {
        _state.update { s ->
            when (field) {
                "preferredName" -> s.copy(preferredName = value)
                "phone" -> s.copy(phone = value)
                "email" -> s.copy(email = value)
                "street" -> s.copy(street = value)
                "number" -> s.copy(number = value)
                "complement" -> s.copy(complement = value)
                "neighborhood" -> s.copy(neighborhood = value)
                "city" -> s.copy(city = value)
                "state" -> s.copy(state = value)
                "zipCode" -> s.copy(zipCode = value)
                else -> s
            }
        }
    }

    fun save() {
        val s = _state.value
        viewModelScope.launch {
            _state.update { it.copy(isSaving = true, error = null) }
            val currentUser = getProfileUseCase().first() ?: run {
                _state.update { it.copy(isSaving = false, error = "Perfil não encontrado") }
                return@launch
            }
            val updated = currentUser.copy(
                preferredName = s.preferredName.trim(),
                phone = s.phone.trim(),
                email = s.email.trim(),
                address = Address(
                    street = s.street.trim(),
                    number = s.number.trim(),
                    complement = s.complement.trim().ifBlank { null },
                    neighborhood = s.neighborhood.trim(),
                    city = s.city.trim(),
                    state = s.state.trim(),
                    zipCode = s.zipCode.trim()
                )
            )
            when (val result = profileRepository.updateProfile(updated)) {
                is NetworkResult.Success -> {
                    _state.update { it.copy(isSaving = false) }
                    _saveSuccess.emit(Unit)
                }
                is NetworkResult.Error -> {
                    _state.update { it.copy(isSaving = false, error = result.message) }
                }
                else -> _state.update { it.copy(isSaving = false) }
            }
        }
    }
}
