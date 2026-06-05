package br.com.apprh.domain.usecase.auth

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.core.security.SecureStorage
import br.com.apprh.domain.repository.AuthRepository
import javax.inject.Inject

class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository,
    private val secureStorage: SecureStorage
) {
    suspend operator fun invoke(): NetworkResult<Unit> {
        val result = authRepository.logout()
        secureStorage.clearSession()
        return result
    }
}
