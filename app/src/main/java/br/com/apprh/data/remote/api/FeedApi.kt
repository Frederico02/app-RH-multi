package br.com.apprh.data.remote.api

import br.com.apprh.data.remote.dto.PostDto
import br.com.apprh.data.remote.dto.StoryDto
import retrofit2.Response
import retrofit2.http.*

interface FeedApi {
    @GET("feed/posts")
    suspend fun getPosts(
        @Query("page") page: Int = 1,
        @Query("per_page") perPage: Int = 20
    ): Response<List<PostDto>>

    @GET("feed/posts/{id}")
    suspend fun getPostById(@Path("id") id: String): Response<PostDto>

    @POST("feed/posts/{id}/like")
    suspend fun likePost(@Path("id") id: String): Response<Unit>

    @DELETE("feed/posts/{id}/like")
    suspend fun unlikePost(@Path("id") id: String): Response<Unit>

    @POST("feed/posts/{id}/favorite")
    suspend fun favoritePost(@Path("id") id: String): Response<Unit>

    @DELETE("feed/posts/{id}/favorite")
    suspend fun unfavoritePost(@Path("id") id: String): Response<Unit>

    @GET("feed/stories")
    suspend fun getStories(): Response<List<StoryDto>>
}
