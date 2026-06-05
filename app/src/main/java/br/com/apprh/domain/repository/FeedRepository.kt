package br.com.apprh.domain.repository

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Post
import br.com.apprh.domain.model.Story
import kotlinx.coroutines.flow.Flow

interface FeedRepository {
    fun getPosts(): Flow<List<Post>>
    suspend fun refreshPosts(): NetworkResult<List<Post>>
    suspend fun getPostById(id: String): NetworkResult<Post>
    suspend fun likePost(postId: String): NetworkResult<Unit>
    suspend fun unlikePost(postId: String): NetworkResult<Unit>
    suspend fun favoritePost(postId: String): NetworkResult<Unit>
    suspend fun unfavoritePost(postId: String): NetworkResult<Unit>
    suspend fun getStories(): NetworkResult<List<Story>>
    fun getFavoritedPosts(): Flow<List<Post>>
}
