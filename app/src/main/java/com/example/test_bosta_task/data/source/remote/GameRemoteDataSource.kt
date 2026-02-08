package com.example.test_bosta_task.data.source.remote

import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse

interface GameRemoteDataSource {

    suspend fun getGames(
        page: Int? = null,
        pageSize: Int? = null,
        search: String? = null,
        genres: String? = null,
        ordering: String? = null
    ): GamesResponse

    suspend fun getGameDetails(id: Int): GameDetailsDto

    suspend fun getGenres(
        page: Int? = null,
        pageSize: Int? = null
    ): GenresResponse
}
