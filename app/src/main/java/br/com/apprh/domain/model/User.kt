package br.com.apprh.domain.model

import java.time.LocalDate

data class User(
    val id: String,
    val cpf: String,
    val preferredName: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val photoUrl: String?,
    val position: String,
    val department: String,
    val manager: String,
    val admissionDate: LocalDate,
    val address: Address,
    val skills: List<String>,
    val certifications: List<String>,
    val achievements: List<Achievement>
)

data class Address(
    val street: String,
    val number: String,
    val complement: String?,
    val neighborhood: String,
    val city: String,
    val state: String,
    val zipCode: String
) {
    fun formatted(): String = "$street, $number${if (!complement.isNullOrBlank()) " - $complement" else ""}, $neighborhood, $city - $state"
}

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val iconUrl: String?,
    val earnedAt: LocalDate
)
