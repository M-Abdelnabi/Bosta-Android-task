package com.example.test_bosta_task.data.di

import com.example.test_bosta_task.data.source.remote.GameRemoteDataSource
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSourceImpl
import com.example.test_bosta_task.data.source.remote.service.GameApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataSourceModule {

    @Provides
    @Singleton
    fun provideGameRemoteDataSource(
        gameApiService: GameApiService
    ): GameRemoteDataSource {
        return GameRemoteDataSourceImpl(gameApiService)
    }
}
