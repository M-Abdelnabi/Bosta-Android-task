package com.example.test_bosta_task.data.di

import com.example.test_bosta_task.data.repository.GameRepositoryImpl
import com.example.test_bosta_task.data.source.local.GameLocalDataSource
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSource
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
        remoteDataSource: GameRemoteDataSource,
        localDataSource: GameLocalDataSource
    ): GameRepository {
        return GameRepositoryImpl(
            localDataSource = localDataSource,
            remoteDataSource = remoteDataSource
        )
    }
}
