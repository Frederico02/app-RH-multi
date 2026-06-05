package br.com.apprh.domain.repository

import br.com.apprh.core.network.NetworkResult
import br.com.apprh.domain.model.Job
import br.com.apprh.domain.model.JobModality
import kotlinx.coroutines.flow.Flow

interface JobRepository {
    fun getJobs(): Flow<List<Job>>
    suspend fun refreshJobs(): NetworkResult<List<Job>>
    suspend fun getJobById(id: String): NetworkResult<Job>
    suspend fun applyToJob(jobId: String): NetworkResult<Unit>
    suspend fun favoriteJob(jobId: String): NetworkResult<Unit>
    suspend fun unfavoriteJob(jobId: String): NetworkResult<Unit>
    fun getFavoritedJobs(): Flow<List<Job>>
    fun getAppliedJobs(): Flow<List<Job>>
    suspend fun searchJobs(query: String, modality: JobModality? = null): NetworkResult<List<Job>>
}
