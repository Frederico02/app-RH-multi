package br.com.apprh.data.local.dao

import androidx.room.*
import br.com.apprh.data.local.entities.JobEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface JobDao {
    @Query("SELECT * FROM jobs ORDER BY publishedAt DESC")
    fun getAllJobs(): Flow<List<JobEntity>>

    @Query("SELECT * FROM jobs WHERE isFavorited = 1 ORDER BY publishedAt DESC")
    fun getFavoritedJobs(): Flow<List<JobEntity>>

    @Query("SELECT * FROM jobs WHERE applicationStatus IS NOT NULL ORDER BY publishedAt DESC")
    fun getAppliedJobs(): Flow<List<JobEntity>>

    @Query("SELECT * FROM jobs WHERE id = :id")
    suspend fun getJobById(id: String): JobEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertJobs(jobs: List<JobEntity>)

    @Query("UPDATE jobs SET isFavorited = :favorited WHERE id = :id")
    suspend fun updateFavorite(id: String, favorited: Boolean)

    @Query("UPDATE jobs SET applicationStatus = :status WHERE id = :id")
    suspend fun updateApplicationStatus(id: String, status: String)

    @Query("DELETE FROM jobs")
    suspend fun clearAll()
}
