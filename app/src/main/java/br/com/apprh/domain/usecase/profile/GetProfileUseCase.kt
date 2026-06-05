package br.com.apprh.domain.usecase.profile

import br.com.apprh.domain.model.User
import br.com.apprh.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProfileUseCase @Inject constructor(
    private val profileRepository: ProfileRepository
) {
    operator fun invoke(): Flow<User?> = profileRepository.getProfile()
}
