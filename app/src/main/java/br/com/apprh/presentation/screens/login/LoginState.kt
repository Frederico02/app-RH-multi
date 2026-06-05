package br.com.apprh.presentation.screens.login

data class LoginState(
    val cpf: String = "",
    val birthDate: String = "",
    val rememberAccess: Boolean = false,
    val isLoading: Boolean = false,
    val cpfError: String? = null,
    val birthDateError: String? = null,
    val generalError: String? = null
)
