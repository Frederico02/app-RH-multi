package br.com.apprh.domain.usecase.auth

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.core.utils.CpfUtils
import br.com.apprh.core.utils.DateUtils
import br.com.apprh.domain.model.AuthToken
import br.com.apprh.domain.repository.AuthRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(cpf: String, birthDate: String): NetworkResult<AuthToken> {
        val cleanCpf = CpfUtils.clean(cpf)
        if (!CpfUtils.isValid(cleanCpf)) {
            return NetworkResult.Error(message = "CPF inválido")
        }
        if (!DateUtils.isValidDate(birthDate)) {
            return NetworkResult.Error(message = "Data de nascimento inválida")
        }
        val apiDate = DateUtils.displayDateToApi(birthDate)
        return authRepository.login(cleanCpf, apiDate)
    }
}
