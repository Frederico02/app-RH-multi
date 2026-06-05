package br.com.apprh.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "posts")
data class PostEntity(
    @PrimaryKey val id: String,
    val title: String,
    val body: String,
    val imageUrl: String?,
    val authorName: String,
    val authorRole: String,
    val authorAvatarUrl: String?,
    val category: String,
    val publishedAt: String,
    val likesCount: Int,
    val commentsCount: Int,
    val isLiked: Boolean,
    val isFavorited: Boolean,
    val isUrgent: Boolean,
    val tags: String
)
