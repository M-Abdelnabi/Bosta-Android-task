package com.example.test_bosta_task.data.repository

import com.example.test_bosta_task.data.mappers.toDomain
import com.example.test_bosta_task.data.mappers.toDetailsDomain
import com.example.test_bosta_task.data.mappers.toEntity
import com.example.test_bosta_task.data.source.local.GameLocalDataSource
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSource
import com.example.test_bosta_task.data.utils.safeApiCall
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val localDataSource: GameLocalDataSource,
    private val remoteDataSource: GameRemoteDataSource
) : GameRepository {

    override suspend fun getGames(
        page: Int?,
        pageSize: Int?,
        search: String?,
        genres: String?,
        ordering: String?
    ): Resource<List<Game>> {
        val result = safeApiCall {
            val response = remoteDataSource.getGames(page, pageSize, search, genres, ordering)
            val games = response.results?.filterNotNull() ?: emptyList()

            // Cache first page for offline use
            val entities = games.map { it.toEntity() }
            if (page == null || page == 1) {
                localDataSource.clearGamesCache()
            }
            localDataSource.saveGames(entities)

            games.map { it.toDomain() }
        }

        // On network failure, try cache fallback
        if (result is Resource.Error && result.error is DataError.Network) {
            val cached = localDataSource.getAllGames()
            if (cached.isNotEmpty()) return Resource.Success(cached.map { it.toDomain() })
        }

        return result
    }

    override suspend fun getGameDetails(id: Int): Resource<GameDetails> {
        val cachedGame = localDataSource.getGameById(id)
        if (cachedGame != null && !cachedGame.description.isNullOrBlank()) {
            return Resource.Success(cachedGame.toDetailsDomain())
        }

        val networkResult = safeApiCall {
            remoteDataSource.getGameDetails(id).toDomain()
        }

        if (networkResult is Resource.Success) {
            localDataSource.saveGames(listOf(networkResult.data.toEntity(previous = cachedGame)))
            return networkResult
        }

        if (cachedGame != null) {
            return Resource.Success(cachedGame.toDetailsDomain())
        }

        return networkResult
    }

    override suspend fun getCachedGameDetails(id: Int): GameDetails? {
        return localDataSource.getGameById(id)?.toDetailsDomain()
    }

    override suspend fun getGenres(
        page: Int?,
        pageSize: Int?
    ): Resource<List<Genre>> {
        // Genres are stable — serve from cache if available
        val cached = localDataSource.getAllGenres()
        if (cached.isNotEmpty()) {
            return Resource.Success(cached.map { it.toDomain() })
        }

        val result = safeApiCall {
            val response = remoteDataSource.getGenres(page, pageSize)
            val genres = response.results?.filterNotNull() ?: emptyList()
            localDataSource.saveGenres(genres.map { it.toEntity() })
            genres.map { it.toDomain() }
        }

        return result
    }
}
