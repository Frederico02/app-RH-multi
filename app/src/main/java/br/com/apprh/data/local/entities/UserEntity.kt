package br.com.apprh.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val id: String,
    val cpf: String,
    val preferredName: String,
    val fullName: String,
    val email: String,
    val phone: String,
    val photoUrl: String?,
    val position: String,
    val department: String,
    val manager: String,
    val admissionDate: String,
    val street: String,
    val number: String,
    val complement: String?,
    val neighborhood: String,
    val city: String,
    val state: String,
    val zipCode: String,
    val skills: String,
    val certifications: String
)
