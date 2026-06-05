package br.com.apprh.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import br.com.apprh.data.local.dao.JobDao
import br.com.apprh.data.local.dao.PostDao
import br.com.apprh.data.local.dao.UserDao
import br.com.apprh.data.local.entities.JobEntity
import br.com.apprh.data.local.entities.PostEntity
import br.com.apprh.data.local.entities.UserEntity

@Database(
    entities = [UserEntity::class, PostEntity::class, JobEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun postDao(): PostDao
    abstract fun jobDao(): JobDao
}
