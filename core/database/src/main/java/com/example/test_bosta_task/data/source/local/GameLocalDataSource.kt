package com.example.test_bosta_task.data.source.local

import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity

interface GameLocalDataSource {

    suspend fun saveGames(games: List<GameEntity>)
    suspend fun getAllGames(): List<GameEntity>
    suspend fun getGamesByGenre(genreId: Int): List<GameEntity>
    suspend fun getGameById(id: Int): GameEntity?
    suspend fun clearGamesCache()

    suspend fun saveGenres(genres: List<GenreEntity>)
    suspend fun getAllGenres(): List<GenreEntity>
    suspend fun clearGenresCache()
}
