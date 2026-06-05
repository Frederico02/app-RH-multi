package br.com.apprh.domain.model

import java.time.LocalDateTime

data class Post(
    val id: String,
    val title: String,
    val body: String,
    val imageUrl: String?,
    val author: PostAuthor,
    val category: PostCategory,
    val publishedAt: LocalDateTime,
    val likesCount: Int,
    val commentsCount: Int,
    val isLiked: Boolean,
    val isFavorited: Boolean,
    val isUrgent: Boolean,
    val tags: List<String>
)

data class PostAuthor(
    val name: String,
    val role: String,
    val avatarUrl: String?
)

enum class PostCategory(val label: String, val emoji: String) {
    ANNOUNCEMENT("Comunicado", "📢"),
    NEWS("Notícia", "📰"),
    EVENT("Evento", "🎉"),
    BENEFIT("Benefício", "⭐"),
    CAMPAIGN("Campanha", "🚀"),
    URGENT("Urgente", "⚠️"),
    BIRTHDAY("Aniversário", "🎂"),
    TRAINING("Treinamento", "📚")
}

data class Story(
    val id: String,
    val title: String,
    val imageUrl: String,
    val authorName: String,
    val isViewed: Boolean,
    val expiresAt: LocalDateTime
)
