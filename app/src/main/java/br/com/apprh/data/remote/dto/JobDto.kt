package br.com.apprh.data.remote.dto

import com.google.gson.annotations.SerializedName

data class JobDto(
    @SerializedName("id") val id: String,
    @SerializedName("title") val title: String,
    @SerializedName("department") val department: String,
    @SerializedName("location") val location: String,
    @SerializedName("modality") val modality: String,
    @SerializedName("type") val type: String,
    @SerializedName("salary_min") val salaryMin: Double?,
    @SerializedName("salary_max") val salaryMax: Double?,
    @SerializedName("description") val description: String,
    @SerializedName("requirements") val requirements: List<String>,
    @SerializedName("benefits") val benefits: List<String>,
    @SerializedName("published_at") val publishedAt: String,
    @SerializedName("closing_date") val closingDate: String?,
    @SerializedName("is_favorited") val isFavorited: Boolean,
    @SerializedName("application_status") val applicationStatus: String?,
    @SerializedName("profile_match") val profileMatch: Float,
    @SerializedName("applicants_count") val applicantsCount: Int
)
