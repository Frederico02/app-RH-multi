package br.com.apprh.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PostDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("body") val body: String,
    @SerializedName("image_url") val imageUrl: String?,
    @SerializedName("author") val author: PostAuthorDto,
    @SerializedName("category") val category: String,
    @SerializedName("published_at") val publishedAt: String,
    @SerializedName("likes_count") val likesCount: Int,
    @SerializedName("comments_count") val commentsCount: Int,
    @SerializedName("is_liked") val isLiked: Boolean,
    @SerializedName("is_favorited") val isFavorited: Boolean,
    @SerializedName("is_urgent") val isUrgent: Boolean,
    @SerializedName("tags") val tags: List<String>
)

data class PostAuthorDto(
    @SerializedName("name") val name: String,
    @SerializedName("role") val role: String,
    @SerializedName("avatar_url") val avatarUrl: String?
)

data class StoryDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("image_url") val imageUrl: String,
    @SerializedName("author_name") val authorName: String,
    @SerializedName("is_viewed") val isViewed: Boolean,
    @SerializedName("expires_at") val expiresAt: String
)
