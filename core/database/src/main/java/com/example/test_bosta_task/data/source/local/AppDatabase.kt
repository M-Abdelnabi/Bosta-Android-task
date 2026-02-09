package com.example.test_bosta_task.data.source.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.test_bosta_task.data.source.local.dao.GameDao
import com.example.test_bosta_task.data.source.local.dao.GenreDao
import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity

@Database(
    entities = [
        GameEntity::class,
        GenreEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun gameDao(): GameDao
    abstract fun genreDao(): GenreDao

    companion object {
        const val DATABASE_NAME = "bosta_games_db"
    }
}
