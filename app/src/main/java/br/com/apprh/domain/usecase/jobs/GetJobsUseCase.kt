package br.com.apprh.domain.usecase.jobs

import br.com.apprh.domain.model.Job
import br.com.apprh.domain.repository.JobRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetJobsUseCase @Inject constructor(
    private val jobRepository: JobRepository
) {
    operator fun invoke(): Flow<List<Job>> = jobRepository.getJobs()
}
