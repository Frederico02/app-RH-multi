package br.com.apprh.data.remote.api

import br.com.apprh.data.remote.dto.UpdateUserRequestDto
import br.com.apprh.data.remote.dto.UserDto
import okhttp3.MultipartBody
import retrofit2.Response
import retrofit2.http.*

interface ProfileApi {
    @GET("profile")
    suspend fun getProfile(): Response<UserDto>

    @PUT("profile")
    suspend fun updateProfile(@Body request: UpdateUserRequestDto): Response<UserDto>

    @Multipart
    @PUT("profile/photo")
    suspend fun updatePhoto(@Part photo: MultipartBody.Part): Response<Map<String, String>>
}
