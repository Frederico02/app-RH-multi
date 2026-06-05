package br.com.apprh.data.remote.api

import br.com.apprh.data.remote.dto.LoginRequestDto
import br.com.apprh.data.remote.dto.LoginResponseDto
import br.com.apprh.data.remote.dto.RefreshTokenRequestDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthApi {
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequestDto): Response<LoginResponseDto>

    @POST("auth/logout")
    suspend fun logout(): Response<Unit>

    @POST("auth/refresh")
    suspend fun refreshToken(@Body request: RefreshTokenRequestDto): Response<LoginResponseDto>
}
