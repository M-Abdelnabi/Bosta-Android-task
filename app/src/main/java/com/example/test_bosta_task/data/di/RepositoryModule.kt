package com.example.test_bosta_task.data.di

import com.example.test_bosta_task.data.repository.GameRepositoryImpl
import com.example.test_bosta_task.data.source.local.LocalDataSource
import com.example.test_bosta_task.data.source.remote.RemoteDataSource
import com.example.test_bosta_task.data.utils.NetworkConnectionChecker
import com.example.test_bosta_task.domain.repository.GameRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides
    @Singleton
    fun provideGameRepository(
        remoteDataSource: RemoteDataSource,
        localDataSource: LocalDataSource,
        networkConnectionChecker: NetworkConnectionChecker
    ): GameRepository {
        return GameRepositoryImpl(remoteDataSource = remoteDataSource, localDataSource = localDataSource, networkConnectionChecker = networkConnectionChecker)
    }
}
