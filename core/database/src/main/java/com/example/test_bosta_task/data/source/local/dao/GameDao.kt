package com.example.test_bosta_task.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.test_bosta_task.data.source.local.entity.GameEntity

@Dao
interface GameDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGames(games: List<GameEntity>)

    @Query("SELECT * FROM games ORDER BY name ASC")
    suspend fun getAllGames(): List<GameEntity>

    @Query("SELECT * FROM games WHERE genreIds LIKE '%' || :genreId || '%' ORDER BY name ASC")
    suspend fun getGamesByGenre(genreId: String): List<GameEntity>

    @Query("SELECT * FROM games WHERE id = :id LIMIT 1")
    suspend fun getGameById(id: Int): GameEntity?

    @Query("DELETE FROM games")
    suspend fun clearAllGames()
}
