package br.com.apprh.data.remote.dto

import com.google.gson.annotations.SerializedName

data class UserDto(
    @SerializedName("id") val id: String,
    @SerializedName("cpf") val cpf: String,
    @SerializedName("preferred_name") val preferredName: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("email") val email: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("photo_url") val photoUrl: String?,
    @SerializedName("position") val position: String,
    @SerializedName("department") val department: String,
    @SerializedName("manager") val manager: String,
    @SerializedName("admission_date") val admissionDate: String,
    @SerializedName("address") val address: AddressDto,
    @SerializedName("skills") val skills: List<String>,
    @SerializedName("certifications") val certifications: List<String>
)

data class AddressDto(
    @SerializedName("street") val street: String,
    @SerializedName("number") val number: String,
    @SerializedName("complement") val complement: String?,
    @SerializedName("neighborhood") val neighborhood: String,
    @SerializedName("city") val city: String,
    @SerializedName("state") val state: String,
    @SerializedName("zip_code") val zipCode: String
)

data class UpdateUserRequestDto(
    @SerializedName("preferred_name") val preferredName: String,
    @SerializedName("phone") val phone: String,
    @SerializedName("email") val email: String,
    @SerializedName("address") val address: AddressDto
)
