package com.example.test_bosta_task.data.di

import com.example.test_bosta_task.data.services.GameApiService
import com.example.test_bosta_task.data.source.remote.RemoteDataSource
import com.example.test_bosta_task.data.source.remote.RemoteDataSourceImpl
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
    fun provideRemoteDataSource(
        gameApiService: GameApiService
    ): RemoteDataSource {
        return RemoteDataSourceImpl(gameApiService)
    }
}
