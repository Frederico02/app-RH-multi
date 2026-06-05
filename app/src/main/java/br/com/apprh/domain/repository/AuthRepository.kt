package br.com.apprh.domain.repository

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.AuthToken
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    suspend fun login(cpf: String, birthDate: String): NetworkResult<AuthToken>
    suspend fun logout(): NetworkResult<Unit>
    suspend fun refreshToken(): NetworkResult<AuthToken>
    fun isLoggedIn(): Boolean
    fun getUserId(): String?
}
