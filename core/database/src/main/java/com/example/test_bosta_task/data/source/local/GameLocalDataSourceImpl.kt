package com.example.test_bosta_task.data.source.local

import com.example.test_bosta_task.data.source.local.dao.GameDao
import com.example.test_bosta_task.data.source.local.dao.GenreDao
import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import javax.inject.Inject

class GameLocalDataSourceImpl @Inject constructor(
    private val gameDao: GameDao,
    private val genreDao: GenreDao
) : GameLocalDataSource {

    override suspend fun saveGames(games: List<GameEntity>) {
        gameDao.insertGames(games)
    }

    override suspend fun getAllGames(): List<GameEntity> {
        return gameDao.getAllGames()
    }

    override suspend fun getGamesByGenre(genreId: Int): List<GameEntity> {
        return gameDao.getGamesByGenre(genreId.toString())
    }

    override suspend fun getGameById(id: Int): GameEntity? {
        return gameDao.getGameById(id)
    }

    override suspend fun clearGamesCache() {
        gameDao.clearAllGames()
    }

    override suspend fun saveGenres(genres: List<GenreEntity>) {
        genreDao.insertGenres(genres)
    }

    override suspend fun getAllGenres(): List<GenreEntity> {
        return genreDao.getAllGenres()
    }

    override suspend fun clearGenresCache() {
        genreDao.clearAllGenres()
    }
}
