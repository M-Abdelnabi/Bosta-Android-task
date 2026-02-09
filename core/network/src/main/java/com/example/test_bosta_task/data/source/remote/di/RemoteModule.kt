package com.example.test_bosta_task.data.source.remote.di

import com.example.test_bosta_task.core.network.BuildConfig
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSource
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSourceImpl
import com.example.test_bosta_task.data.source.remote.service.GameApiService
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RemoteModule {

    @Binds
    @Singleton
    abstract fun bindGameRemoteDataSource(
        impl: GameRemoteDataSourceImpl
    ): GameRemoteDataSource

    companion object {

        private const val TIMEOUT_SECONDS = 15L

        @Provides
        @Singleton
        fun provideOkHttpClient(): OkHttpClient {
            val logging = HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            }
            return OkHttpClient.Builder()
                .connectTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .readTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .writeTimeout(TIMEOUT_SECONDS, TimeUnit.SECONDS)
                .addInterceptor(logging)
                .addInterceptor { chain ->
                    val original = chain.request()
                    val originalUrl = original.url

                    val newUrl = originalUrl.newBuilder()
                        .addQueryParameter("key", BuildConfig.RAWG_API_KEY)
                        .build()

                    val newRequest = original.newBuilder()
                        .url(newUrl)
                        .build()

                    chain.proceed(newRequest)
                }
                .build()
        }

        @Provides
        @Singleton
        fun provideRetrofit(client: OkHttpClient): Retrofit =
            Retrofit.Builder()
                .baseUrl(BuildConfig.BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

        @Provides
        @Singleton
        fun provideGameApiService(retrofit: Retrofit): GameApiService =
            retrofit.create(GameApiService::class.java)
    }
}
