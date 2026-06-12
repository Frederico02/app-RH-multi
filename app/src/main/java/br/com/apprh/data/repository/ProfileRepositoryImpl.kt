package br.com.apprh.data.repository

import br.com.apprh.BuildConfig
import br.com.apprh.core.mock.MockData
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.core.security.SecureStorage
import br.com.apprh.data.local.dao.UserDao
import br.com.apprh.data.local.entities.UserEntity
import br.com.apprh.data.remote.api.ProfileApi
import br.com.apprh.data.remote.dto.AddressDto
import br.com.apprh.data.remote.dto.UpdateUserRequestDto
import br.com.apprh.domain.model.Address
import br.com.apprh.domain.model.User
import br.com.apprh.domain.repository.ProfileRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.time.LocalDate
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProfileRepositoryImpl @Inject constructor(
    private val profileApi: ProfileApi,
    private val userDao: UserDao,
    private val secureStorage: SecureStorage
) : ProfileRepository {

    override fun getProfile(): Flow<User?> =
        userDao.getUser().map { it?.toDomain() }

    override suspend fun refreshProfile(): NetworkResult<User> {
        if (BuildConfig.USE_MOCK) return mockRefreshProfile()
        return try {
            val response = profileApi.getProfile()
            if (response.isSuccessful) {
                val dto = response.body()!!
                val entity = UserEntity(
                    id = dto.id, cpf = dto.cpf, preferredName = dto.preferredName,
                    fullName = dto.fullName, email = dto.email, phone = dto.phone,
                    photoUrl = dto.photoUrl, position = dto.position, department = dto.department,
                    manager = dto.manager, admissionDate = dto.admissionDate,
                    street = dto.address.street, number = dto.address.number,
                    complement = dto.address.complement, neighborhood = dto.address.neighborhood,
                    city = dto.address.city, state = dto.address.state, zipCode = dto.address.zipCode,
                    skills = dto.skills.joinToString(","),
                    certifications = dto.certifications.joinToString(",")
                )
                userDao.insertUser(entity)
                NetworkResult.Success(entity.toDomain())
            } else NetworkResult.Error(response.code(), "Falha ao carregar perfil")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun updateProfile(user: User): NetworkResult<User> {
        if (BuildConfig.USE_MOCK) { delay(800); return NetworkResult.Success(user) }
        return try {
            val request = UpdateUserRequestDto(
                preferredName = user.preferredName, phone = user.phone, email = user.email,
                address = AddressDto(user.address.street, user.address.number, user.address.complement,
                    user.address.neighborhood, user.address.city, user.address.state, user.address.zipCode)
            )
            val response = profileApi.updateProfile(request)
            if (response.isSuccessful) NetworkResult.Success(user)
            else NetworkResult.Error(response.code(), "Falha ao atualizar perfil")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun updateProfilePhoto(photoBytes: ByteArray): NetworkResult<String> {
        if (BuildConfig.USE_MOCK) { delay(1000); return NetworkResult.Success("https://picsum.photos/seed/profile/200/200") }
        return try {
            val requestBody = photoBytes.toRequestBody("image/jpeg".toMediaTypeOrNull())
            val part = MultipartBody.Part.createFormData("photo", "profile.jpg", requestBody)
            val response = profileApi.updatePhoto(part)
            if (response.isSuccessful) NetworkResult.Success(response.body()!!["url"] ?: "")
            else NetworkResult.Error(response.code(), "Falha ao enviar foto")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun changePassword(currentPassword: String, newPassword: String): NetworkResult<Unit> {
        if (BuildConfig.USE_MOCK) { delay(600); return NetworkResult.Success(Unit) }
        return NetworkResult.Success(Unit)
    }

    private suspend fun mockRefreshProfile(): NetworkResult<User> {
        delay(600)
        val user = when (secureStorage.getUserId()) {
            "usr_test" -> MockData.testUser
            "usr_002"  -> MockData.danielUser
            else       -> MockData.user
        }
        val entity = UserEntity(
            id = user.id, cpf = user.cpf, preferredName = user.preferredName,
            fullName = user.fullName, email = user.email, phone = user.phone,
            photoUrl = user.photoUrl, position = user.position, department = user.department,
            manager = user.manager, admissionDate = user.admissionDate.toString(),
            street = user.address.street, number = user.address.number,
            complement = user.address.complement, neighborhood = user.address.neighborhood,
            city = user.address.city, state = user.address.state, zipCode = user.address.zipCode,
            skills = user.skills.joinToString(","),
            certifications = user.certifications.joinToString(",")
        )
        userDao.insertUser(entity)
        return NetworkResult.Success(user)
    }

    private fun UserEntity.toDomain() = User(
        id = id, cpf = cpf, preferredName = preferredName, fullName = fullName,
        email = email, phone = phone, photoUrl = photoUrl, position = position,
        department = department, manager = manager,
        admissionDate = try { LocalDate.parse(admissionDate) } catch (e: Exception) { LocalDate.now() },
        address = Address(street, number, complement, neighborhood, city, state, zipCode),
        skills = if (skills.isBlank()) emptyList() else skills.split(","),
        certifications = if (certifications.isBlank()) emptyList() else certifications.split(","),
        achievements = emptyList()
    )
}
