package com.example.test_bosta_task.data.di

import android.content.Context
import androidx.room.Room
import com.example.test_bosta_task.data.source.local.AppDatabase
import com.example.test_bosta_task.data.source.local.GameLocalDataSource
import com.example.test_bosta_task.data.source.local.GameLocalDataSourceImpl
import com.example.test_bosta_task.data.source.local.dao.GameDao
import com.example.test_bosta_task.data.source.local.dao.GenreDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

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

    @Provides
    @Singleton
    fun provideGameLocalDataSource(
        gameDao: GameDao,
        genreDao: GenreDao
    ): GameLocalDataSource {
        return GameLocalDataSourceImpl(gameDao, genreDao)
    }
}
