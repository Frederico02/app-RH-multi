package br.com.apprh.core.di

import br.com.apprh.data.repository.AuthRepositoryImpl
import br.com.apprh.data.repository.FeedRepositoryImpl
import br.com.apprh.data.repository.JobRepositoryImpl
import br.com.apprh.data.repository.ProfileRepositoryImpl
import br.com.apprh.domain.repository.AuthRepository
import br.com.apprh.domain.repository.FeedRepository
import br.com.apprh.domain.repository.JobRepository
import br.com.apprh.domain.repository.ProfileRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindFeedRepository(impl: FeedRepositoryImpl): FeedRepository

    @Binds
    @Singleton
    abstract fun bindJobRepository(impl: JobRepositoryImpl): JobRepository

    @Binds
    @Singleton
    abstract fun bindProfileRepository(impl: ProfileRepositoryImpl): ProfileRepository
}
