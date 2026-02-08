package com.example.test_bosta_task.data.source.local.di

import android.content.Context
import androidx.room.Room
import com.example.test_bosta_task.data.source.local.AppDatabase
import com.example.test_bosta_task.data.source.local.GameLocalDataSource
import com.example.test_bosta_task.data.source.local.GameLocalDataSourceImpl
import com.example.test_bosta_task.data.source.local.dao.GameDao
import com.example.test_bosta_task.data.source.local.dao.GenreDao
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class LocalModule {

    @Binds
    @Singleton
    abstract fun bindGameLocalDataSource(
        impl: GameLocalDataSourceImpl
    ): GameLocalDataSource

    companion object {

        @Provides
        @Singleton
        fun provideAppDatabase(
            @ApplicationContext context: Context
        ): AppDatabase {
            return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                AppDatabase.DATABASE_NAME
            ).build()
        }

        @Provides
        @Singleton
        fun provideGameDao(database: AppDatabase): GameDao {
            return database.gameDao()
        }

        @Provides
        @Singleton
        fun provideGenreDao(database: AppDatabase): GenreDao {
            return database.genreDao()
        }
    }
}
