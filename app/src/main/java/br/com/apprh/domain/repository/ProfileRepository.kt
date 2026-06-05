package br.com.apprh.domain.repository

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.User
import kotlinx.coroutines.flow.Flow

interface ProfileRepository {
    fun getProfile(): Flow<User?>
    suspend fun refreshProfile(): NetworkResult<User>
    suspend fun updateProfile(user: User): NetworkResult<User>
    suspend fun updateProfilePhoto(photoBytes: ByteArray): NetworkResult<String>
    suspend fun changePassword(currentPassword: String, newPassword: String): NetworkResult<Unit>
}
