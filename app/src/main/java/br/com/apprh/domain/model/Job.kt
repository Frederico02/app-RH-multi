package br.com.apprh.domain.model

import java.time.LocalDate
import java.time.LocalDateTime

data class Job(
    val id: String,
    val title: String,
    val department: String,
    val location: String,
    val modality: JobModality,
    val type: JobType,
    val salaryRange: SalaryRange?,
    val description: String,
    val requirements: List<String>,
    val benefits: List<String>,
    val publishedAt: LocalDateTime,
    val closingDate: LocalDate?,
    val isFavorited: Boolean,
    val applicationStatus: ApplicationStatus?,
    val profileMatch: Float,
    val applicantsCount: Int
)

data class SalaryRange(
    val min: Double,
    val max: Double,
    val currency: String = "BRL"
)

enum class JobModality(val label: String) {
    REMOTE("Remoto"),
    HYBRID("Híbrido"),
    ONSITE("Presencial")
}

enum class JobType(val label: String) {
    FULL_TIME("CLT"),
    PART_TIME("Meio período"),
    INTERNSHIP("Estágio"),
    TEMPORARY("Temporário")
}

enum class ApplicationStatus(val label: String) {
    APPLIED("Candidatura enviada"),
    IN_REVIEW("Em análise"),
    INTERVIEW("Entrevista agendada"),
    APPROVED("Aprovado"),
    REJECTED("Não selecionado"),
    WITHDRAWN("Candidatura retirada")
}
