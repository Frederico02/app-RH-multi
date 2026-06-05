package br.com.apprh.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "jobs")
data class JobEntity(
    @PrimaryKey val id: String,
    val title: String,
    val department: String,
    val location: String,
    val modality: String,
    val type: String,
    val salaryMin: Double?,
    val salaryMax: Double?,
    val description: String,
    val requirements: String,
    val benefits: String,
    val publishedAt: String,
    val closingDate: String?,
    val isFavorited: Boolean,
    val applicationStatus: String?,
    val profileMatch: Float,
    val applicantsCount: Int
)
