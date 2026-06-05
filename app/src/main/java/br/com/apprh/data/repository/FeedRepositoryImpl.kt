package br.com.apprh.data.repository

import br.com.apprh.BuildConfig
import br.com.apprh.core.mock.MockData
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.data.local.dao.PostDao
import br.com.apprh.data.local.entities.PostEntity
import br.com.apprh.data.remote.api.FeedApi
import br.com.apprh.domain.model.Post
import br.com.apprh.domain.model.PostAuthor
import br.com.apprh.domain.model.PostCategory
import br.com.apprh.domain.model.Story
import br.com.apprh.domain.repository.FeedRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FeedRepositoryImpl @Inject constructor(
    private val feedApi: FeedApi,
    private val postDao: PostDao
) : FeedRepository {

    override fun getPosts(): Flow<List<Post>> =
        postDao.getAllPosts().map { entities -> entities.map { it.toDomain() } }

    override suspend fun refreshPosts(): NetworkResult<List<Post>> {
        if (BuildConfig.USE_MOCK) return mockRefreshPosts()
        return try {
            val response = feedApi.getPosts()
            if (response.isSuccessful) {
                val posts = response.body()!!
                val entities = posts.map { dto ->
                    PostEntity(
                        id = dto.id, title = dto.title, body = dto.body,
                        imageUrl = dto.imageUrl, authorName = dto.author.name,
                        authorRole = dto.author.role, authorAvatarUrl = dto.author.avatarUrl,
                        category = dto.category, publishedAt = dto.publishedAt,
                        likesCount = dto.likesCount, commentsCount = dto.commentsCount,
                        isLiked = dto.isLiked, isFavorited = dto.isFavorited,
                        isUrgent = dto.isUrgent, tags = dto.tags.joinToString(",")
                    )
                }
                postDao.clearAll()
                postDao.insertPosts(entities)
                NetworkResult.Success(entities.map { it.toDomain() })
            } else {
                NetworkResult.Error(response.code(), "Falha ao carregar feed")
            }
        } catch (e: Exception) {
            NetworkResult.Error(message = "Erro de conexão")
        }
    }

    override suspend fun getPostById(id: String): NetworkResult<Post> {
        if (BuildConfig.USE_MOCK) {
            delay(300)
            val post = MockData.posts.find { it.id == id }
                ?: return NetworkResult.Error(404, "Post não encontrado")
            return NetworkResult.Success(post)
        }
        return try {
            val response = feedApi.getPostById(id)
            if (response.isSuccessful) NetworkResult.Success(response.body()!!.let {
                Post(it.id, it.title, it.body, it.imageUrl,
                    PostAuthor(it.author.name, it.author.role, it.author.avatarUrl),
                    PostCategory.valueOf(it.category.uppercase()), LocalDateTime.parse(it.publishedAt),
                    it.likesCount, it.commentsCount, it.isLiked, it.isFavorited, it.isUrgent, it.tags)
            })
            else NetworkResult.Error(response.code(), "Post não encontrado")
        } catch (e: Exception) {
            NetworkResult.Error(message = "Erro de conexão")
        }
    }

    override suspend fun likePost(postId: String): NetworkResult<Unit> {
        if (BuildConfig.USE_MOCK) { delay(200); return NetworkResult.Success(Unit) }
        return try {
            val response = feedApi.likePost(postId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else NetworkResult.Error(response.code(), "Erro ao curtir")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun unlikePost(postId: String): NetworkResult<Unit> {
        if (BuildConfig.USE_MOCK) { delay(200); return NetworkResult.Success(Unit) }
        return try {
            val response = feedApi.unlikePost(postId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else NetworkResult.Error(response.code(), "Erro ao remover curtida")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun favoritePost(postId: String): NetworkResult<Unit> {
        postDao.updateFavorite(postId, true)
        if (BuildConfig.USE_MOCK) return NetworkResult.Success(Unit)
        return try {
            val response = feedApi.favoritePost(postId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else { postDao.updateFavorite(postId, false); NetworkResult.Error(response.code(), "Erro ao favoritar") }
        } catch (e: Exception) { postDao.updateFavorite(postId, false); NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun unfavoritePost(postId: String): NetworkResult<Unit> {
        postDao.updateFavorite(postId, false)
        if (BuildConfig.USE_MOCK) return NetworkResult.Success(Unit)
        return try {
            val response = feedApi.unfavoritePost(postId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else { postDao.updateFavorite(postId, true); NetworkResult.Error(response.code(), "Erro ao desfavoritar") }
        } catch (e: Exception) { postDao.updateFavorite(postId, true); NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun getStories(): NetworkResult<List<Story>> {
        if (BuildConfig.USE_MOCK) { delay(300); return NetworkResult.Success(MockData.stories) }
        return try {
            val response = feedApi.getStories()
            if (response.isSuccessful) NetworkResult.Success(response.body()!!.map {
                Story(it.id, it.title, it.imageUrl, it.authorName, it.isViewed, LocalDateTime.parse(it.expiresAt))
            })
            else NetworkResult.Error(response.code(), "Erro ao carregar stories")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override fun getFavoritedPosts(): Flow<List<Post>> =
        postDao.getFavoritedPosts().map { entities -> entities.map { it.toDomain() } }

    private suspend fun mockRefreshPosts(): NetworkResult<List<Post>> {
        delay(800)
        val entities = MockData.posts.map { post ->
            PostEntity(
                id = post.id, title = post.title, body = post.body, imageUrl = post.imageUrl,
                authorName = post.author.name, authorRole = post.author.role, authorAvatarUrl = post.author.avatarUrl,
                category = post.category.name, publishedAt = post.publishedAt.toString(),
                likesCount = post.likesCount, commentsCount = post.commentsCount,
                isLiked = post.isLiked, isFavorited = post.isFavorited,
                isUrgent = post.isUrgent, tags = post.tags.joinToString(",")
            )
        }
        postDao.clearAll()
        postDao.insertPosts(entities)
        return NetworkResult.Success(MockData.posts)
    }

    private fun PostEntity.toDomain() = Post(
        id = id, title = title, body = body, imageUrl = imageUrl,
        author = PostAuthor(authorName, authorRole, authorAvatarUrl),
        category = try { PostCategory.valueOf(category.uppercase()) } catch (e: Exception) { PostCategory.NEWS },
        publishedAt = try { LocalDateTime.parse(publishedAt) } catch (e: Exception) { LocalDateTime.now() },
        likesCount = likesCount, commentsCount = commentsCount,
        isLiked = isLiked, isFavorited = isFavorited, isUrgent = isUrgent,
        tags = if (tags.isBlank()) emptyList() else tags.split(",")
    )
}
