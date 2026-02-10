package com.example.test_bosta_task.data.source.remote

import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse
import com.example.test_bosta_task.data.source.remote.service.GameApiService
import javax.inject.Inject

class GameRemoteDataSourceImpl @Inject constructor(
    private val gameApiService: GameApiService
) : GameRemoteDataSource {

    override suspend fun getGames(
        page: Int?,
        pageSize: Int?,
        genres: String?,
        ordering: String?
    ): GamesResponse {
        return gameApiService.getGames(
            page = page,
            pageSize = pageSize,
            genres = genres,
            ordering = ordering
        )
    }

    override suspend fun getGameDetails(id: Int): GameDetailsDto {
        return gameApiService.getGameDetails(id)
    }

    override suspend fun getGenres(
        page: Int?,
        pageSize: Int?
    ): GenresResponse {
        return gameApiService.getGenres(
            page = page,
            pageSize = pageSize
        )
    }
}
