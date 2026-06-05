package br.com.apprh.data.remote.api

import br.com.apprh.data.remote.dto.JobDto
import retrofit2.Response
import retrofit2.http.*

interface JobApi {
    @GET("jobs")
    suspend fun getJobs(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20,
        @Query("query") query: String? = null,
        @Query("modality") modality: String? = null
    ): Response<List<JobDto>>

    @GET("jobs/{id}")
    suspend fun getJobById(@Path("id") id: String): Response<JobDto>

    @POST("jobs/{id}/apply")
    suspend fun applyToJob(@Path("id") id: String): Response<Unit>

    @POST("jobs/{id}/favorite")
    suspend fun favoriteJob(@Path("id") id: String): Response<Unit>

    @DELETE("jobs/{id}/favorite")
    suspend fun unfavoriteJob(@Path("id") id: String): Response<Unit>
}
