package br.com.apprh.data.local.dao

import androidx.room.*
import br.com.apprh.data.local.entities.PostEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PostDao {
    @Query("SELECT * FROM posts ORDER BY publishedAt DESC")
    fun getAllPosts(): Flow<List<PostEntity>>

    @Query("SELECT * FROM posts WHERE isFavorited = 1 ORDER BY publishedAt DESC")
    fun getFavoritedPosts(): Flow<List<PostEntity>>

    @Query("SELECT * FROM posts WHERE id = :id")
    suspend fun getPostById(id: String): PostEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPosts(posts: List<PostEntity>)

    @Query("UPDATE posts SET isLiked = :liked, likesCount = :count WHERE id = :id")
    suspend fun updateLike(id: String, liked: Boolean, count: Int)

    @Query("UPDATE posts SET isFavorited = :favorited WHERE id = :id")
    suspend fun updateFavorite(id: String, favorited: Boolean)

    @Query("DELETE FROM posts")
    suspend fun clearAll()
}
