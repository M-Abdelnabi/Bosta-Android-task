package com.example.test_bosta_task.data.repository

import com.example.test_bosta_task.data.mappers.toDomain
import com.example.test_bosta_task.data.mappers.toEntity
import com.example.test_bosta_task.data.source.local.LocalDataSource
import com.example.test_bosta_task.data.source.remote.RemoteDataSource
import com.example.test_bosta_task.data.utils.NetworkConnectionChecker
import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.Genre
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GameRepositoryImpl @Inject constructor(
    private val networkConnectionChecker: NetworkConnectionChecker,
    private val localDataSource: LocalDataSource,
    private val remoteDataSource: RemoteDataSource
) : GameRepository {

    override suspend fun getGames(
        page: Int?,
        pageSize: Int?,
        search: String?,
        genres: String?,
        ordering: String?
    ): List<Game> {
        val localGames = localDataSource.getAllGames()

        return if (localGames.isNotEmpty()) {
            localGames.map { it.toDomain() }
        } else {
            val isOnline = networkConnectionChecker.isConnected.value

            return if (isOnline) {
                try {
                    val response = remoteDataSource.getGames(
                        page = page,
                        pageSize = pageSize,
                        search = search,
                        genres = genres,
                        ordering = ordering
                    )

                    val gameEntities = response.results?.filterNotNull()?.map { it.toEntity() } ?: emptyList()

                    localDataSource.saveGames(gameEntities)

                    val cachedGames = localDataSource.getAllGames()
                    cachedGames.map { it.toDomain() }
                } catch (e: Exception) {
                    emptyList()
                }
            } else {
                emptyList()
            }
        }
    }

    override suspend fun getGenres(
        page: Int?,
        pageSize: Int?
    ): List<Genre> {
        val localGenres = localDataSource.getAllGenres()

        return if (localGenres.isNotEmpty()) {
            localGenres.map { it.toDomain() }
        } else {
            val isOnline = networkConnectionChecker.isConnected.value

            return if (isOnline) {
                try {
                    val response = remoteDataSource.getGenres(
                        page = page,
                        pageSize = pageSize
                    )

                    val genreEntities = response.results?.filterNotNull()?.map { it.toEntity() } ?: emptyList()

                    localDataSource.saveGenres(genreEntities)

                    val cachedGenres = localDataSource.getAllGenres()
                    cachedGenres.map { it.toDomain() }
                } catch (e: Exception) {
                    emptyList()
                }
            } else {
                emptyList()
            }
        }
    }
}
