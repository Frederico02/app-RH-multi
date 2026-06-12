package br.com.apprh.data.repository

import br.com.apprh.BuildConfig
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.core.security.SecureStorage
import br.com.apprh.data.remote.api.AuthApi
import br.com.apprh.data.remote.dto.LoginRequestDto
import br.com.apprh.data.remote.dto.RefreshTokenRequestDto
import br.com.apprh.domain.model.AuthToken
import br.com.apprh.domain.repository.AuthRepository
import kotlinx.coroutines.delay
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl @Inject constructor(
    private val authApi: AuthApi,
    private val secureStorage: SecureStorage
) : AuthRepository {

    override suspend fun login(cpf: String, birthDate: String): NetworkResult<AuthToken> {
        if (BuildConfig.USE_MOCK) return mockLogin(cpf, birthDate)
        return try {
            val response = authApi.login(LoginRequestDto(cpf, birthDate))
            if (response.isSuccessful) {
                val dto = response.body()!!
                val token = AuthToken(dto.accessToken, dto.refreshToken, dto.expiresIn, dto.userId)
                secureStorage.saveAccessToken(token.accessToken)
                secureStorage.saveRefreshToken(token.refreshToken)
                secureStorage.saveUserId(token.userId)
                NetworkResult.Success(token)
            } else {
                NetworkResult.Error(response.code(), "CPF ou data de nascimento incorretos")
            }
        } catch (e: Exception) {
            NetworkResult.Error(message = "Erro de conexão. Verifique sua internet.")
        }
    }

    override suspend fun logout(): NetworkResult<Unit> {
        return try {
            authApi.logout()
            NetworkResult.Success(Unit)
        } catch (e: Exception) {
            NetworkResult.Success(Unit)
        }
    }

    override suspend fun refreshToken(): NetworkResult<AuthToken> {
        val refreshToken = secureStorage.getRefreshToken()
            ?: return NetworkResult.Error(message = "Sessão expirada")
        return try {
            val response = authApi.refreshToken(RefreshTokenRequestDto(refreshToken))
            if (response.isSuccessful) {
                val dto = response.body()!!
                val token = AuthToken(dto.accessToken, dto.refreshToken, dto.expiresIn, dto.userId)
                secureStorage.saveAccessToken(token.accessToken)
                secureStorage.saveRefreshToken(token.refreshToken)
                NetworkResult.Success(token)
            } else {
                NetworkResult.Error(response.code(), "Sessão expirada")
            }
        } catch (e: Exception) {
            NetworkResult.Error(message = "Erro ao renovar sessão")
        }
    }

    override fun isLoggedIn(): Boolean = secureStorage.getAccessToken() != null
    override fun getUserId(): String? = secureStorage.getUserId()

    private suspend fun mockLogin(cpf: String, birthDate: String): NetworkResult<AuthToken> {
        delay(1500)
        val credentialToUserId = mapOf(
            ("12345678901" to "1990-05-15") to "usr_001",
            ("02044213656" to "2000-09-02") to "usr_001",
            ("00000000000" to "1111-11-11") to "usr_test",
            ("29154851866" to "1982-03-22") to "usr_002"
        )
        val userId = credentialToUserId[cpf to birthDate]
        return if (userId != null) {
            val token = AuthToken("mock_access_token_$userId", "mock_refresh_token", 3600, userId)
            secureStorage.saveAccessToken(token.accessToken)
            secureStorage.saveUserId(token.userId)
            NetworkResult.Success(token)
        } else {
            NetworkResult.Error(401, "CPF ou data de nascimento incorretos")
        }
    }
}
