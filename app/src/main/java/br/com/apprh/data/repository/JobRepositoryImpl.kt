package br.com.apprh.data.repository

import br.com.apprh.BuildConfig
import br.com.apprh.core.mock.MockData
import br.com.apprh.core.network.NetworkResult
import br.com.apprh.data.local.dao.JobDao
import br.com.apprh.data.local.entities.JobEntity
import br.com.apprh.data.remote.api.JobApi
import br.com.apprh.domain.model.*
import br.com.apprh.domain.repository.JobRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDate
import java.time.LocalDateTime
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JobRepositoryImpl @Inject constructor(
    private val jobApi: JobApi,
    private val jobDao: JobDao
) : JobRepository {

    override fun getJobs(): Flow<List<Job>> =
        jobDao.getAllJobs().map { it.map { e -> e.toDomain() } }

    override suspend fun refreshJobs(): NetworkResult<List<Job>> {
        if (BuildConfig.USE_MOCK) return mockRefreshJobs()
        return try {
            val response = jobApi.getJobs()
            if (response.isSuccessful) {
                val entities = response.body()!!.map { dto ->
                    JobEntity(
                        id = dto.id, title = dto.title, department = dto.department,
                        location = dto.location, modality = dto.modality, type = dto.type,
                        salaryMin = dto.salaryMin, salaryMax = dto.salaryMax, description = dto.description,
                        requirements = dto.requirements.joinToString("|"),
                        benefits = dto.benefits.joinToString("|"),
                        publishedAt = dto.publishedAt, closingDate = dto.closingDate,
                        isFavorited = dto.isFavorited, applicationStatus = dto.applicationStatus,
                        profileMatch = dto.profileMatch, applicantsCount = dto.applicantsCount
                    )
                }
                jobDao.clearAll()
                jobDao.insertJobs(entities)
                NetworkResult.Success(entities.map { it.toDomain() })
            } else NetworkResult.Error(response.code(), "Falha ao carregar vagas")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun getJobById(id: String): NetworkResult<Job> {
        if (BuildConfig.USE_MOCK) {
            delay(300)
            return MockData.jobs.find { it.id == id }?.let { NetworkResult.Success(it) }
                ?: NetworkResult.Error(404, "Vaga não encontrada")
        }
        return try {
            val response = jobApi.getJobById(id)
            if (response.isSuccessful) NetworkResult.Success(response.body()!!.run {
                Job(id, title, department, location,
                    try { JobModality.valueOf(modality.uppercase()) } catch (e: Exception) { JobModality.ONSITE },
                    try { JobType.valueOf(type.uppercase()) } catch (e: Exception) { JobType.FULL_TIME },
                    if (salaryMin != null && salaryMax != null) SalaryRange(salaryMin, salaryMax) else null,
                    description, requirements, benefits, LocalDateTime.parse(publishedAt),
                    closingDate?.let { LocalDate.parse(it) }, isFavorited,
                    applicationStatus?.let { try { ApplicationStatus.valueOf(it.uppercase()) } catch (e: Exception) { null } },
                    profileMatch, applicantsCount)
            })
            else NetworkResult.Error(response.code(), "Vaga não encontrada")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun applyToJob(jobId: String): NetworkResult<Unit> {
        jobDao.updateApplicationStatus(jobId, ApplicationStatus.APPLIED.name)
        if (BuildConfig.USE_MOCK) { delay(500); return NetworkResult.Success(Unit) }
        return try {
            val response = jobApi.applyToJob(jobId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else { jobDao.updateApplicationStatus(jobId, ""); NetworkResult.Error(response.code(), "Falha na candidatura") }
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun favoriteJob(jobId: String): NetworkResult<Unit> {
        jobDao.updateFavorite(jobId, true)
        if (BuildConfig.USE_MOCK) return NetworkResult.Success(Unit)
        return try {
            val response = jobApi.favoriteJob(jobId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else { jobDao.updateFavorite(jobId, false); NetworkResult.Error(response.code(), "Erro ao favoritar") }
        } catch (e: Exception) { jobDao.updateFavorite(jobId, false); NetworkResult.Error(message = "Erro de conexão") }
    }

    override suspend fun unfavoriteJob(jobId: String): NetworkResult<Unit> {
        jobDao.updateFavorite(jobId, false)
        if (BuildConfig.USE_MOCK) return NetworkResult.Success(Unit)
        return try {
            val response = jobApi.unfavoriteJob(jobId)
            if (response.isSuccessful) NetworkResult.Success(Unit)
            else { jobDao.updateFavorite(jobId, true); NetworkResult.Error(response.code(), "Erro ao desfavoritar") }
        } catch (e: Exception) { jobDao.updateFavorite(jobId, true); NetworkResult.Error(message = "Erro de conexão") }
    }

    override fun getFavoritedJobs(): Flow<List<Job>> =
        jobDao.getFavoritedJobs().map { it.map { e -> e.toDomain() } }

    override fun getAppliedJobs(): Flow<List<Job>> =
        jobDao.getAppliedJobs().map { it.map { e -> e.toDomain() } }

    override suspend fun searchJobs(query: String, modality: JobModality?): NetworkResult<List<Job>> {
        if (BuildConfig.USE_MOCK) {
            delay(400)
            val filtered = MockData.jobs.filter {
                it.title.contains(query, ignoreCase = true) ||
                it.department.contains(query, ignoreCase = true) &&
                (modality == null || it.modality == modality)
            }
            return NetworkResult.Success(filtered)
        }
        return try {
            val response = jobApi.getJobs(query = query, modality = modality?.name)
            if (response.isSuccessful) NetworkResult.Success(response.body()!!.map { dto ->
                JobEntity(dto.id, dto.title, dto.department, dto.location, dto.modality, dto.type,
                    dto.salaryMin, dto.salaryMax, dto.description,
                    dto.requirements.joinToString("|"), dto.benefits.joinToString("|"),
                    dto.publishedAt, dto.closingDate, dto.isFavorited, dto.applicationStatus,
                    dto.profileMatch, dto.applicantsCount).toDomain()
            })
            else NetworkResult.Error(response.code(), "Erro na busca")
        } catch (e: Exception) { NetworkResult.Error(message = "Erro de conexão") }
    }

    private suspend fun mockRefreshJobs(): NetworkResult<List<Job>> {
        delay(700)
        val entities = MockData.jobs.map { job ->
            JobEntity(
                id = job.id, title = job.title, department = job.department,
                location = job.location, modality = job.modality.name, type = job.type.name,
                salaryMin = job.salaryRange?.min, salaryMax = job.salaryRange?.max,
                description = job.description,
                requirements = job.requirements.joinToString("|"),
                benefits = job.benefits.joinToString("|"),
                publishedAt = job.publishedAt.toString(),
                closingDate = job.closingDate?.toString(),
                isFavorited = job.isFavorited,
                applicationStatus = job.applicationStatus?.name,
                profileMatch = job.profileMatch,
                applicantsCount = job.applicantsCount
            )
        }
        jobDao.clearAll()
        jobDao.insertJobs(entities)
        return NetworkResult.Success(MockData.jobs)
    }

    private fun JobEntity.toDomain() = Job(
        id = id, title = title, department = department, location = location,
        modality = try { JobModality.valueOf(modality.uppercase()) } catch (e: Exception) { JobModality.ONSITE },
        type = try { JobType.valueOf(type.uppercase()) } catch (e: Exception) { JobType.FULL_TIME },
        salaryRange = if (salaryMin != null && salaryMax != null) SalaryRange(salaryMin, salaryMax) else null,
        description = description,
        requirements = if (requirements.isBlank()) emptyList() else requirements.split("|"),
        benefits = if (benefits.isBlank()) emptyList() else benefits.split("|"),
        publishedAt = try { LocalDateTime.parse(publishedAt) } catch (e: Exception) { LocalDateTime.now() },
        closingDate = closingDate?.let { try { LocalDate.parse(it) } catch (e: Exception) { null } },
        isFavorited = isFavorited,
        applicationStatus = applicationStatus?.let { try { ApplicationStatus.valueOf(it.uppercase()) } catch (e: Exception) { null } },
        profileMatch = profileMatch, applicantsCount = applicantsCount
    )
}
