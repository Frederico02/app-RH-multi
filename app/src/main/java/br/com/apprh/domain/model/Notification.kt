package br.com.apprh.domain.model

import java.time.LocalDateTime

data class AppNotification(
    val id: String,
    val title: String,
    val message: String,
    val type: NotificationType,
    val isRead: Boolean,
    val createdAt: LocalDateTime,
    val deepLink: String?
)

enum class NotificationType {
    FEED, JOB, PROFILE, SYSTEM, URGENT
}

data class AuthToken(
    val accessToken: String,
    val refreshToken: String,
    val expiresIn: Long,
    val userId: String
)
