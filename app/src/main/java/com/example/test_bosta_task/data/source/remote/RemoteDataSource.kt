package com.example.test_bosta_task.data.source.remote

import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse

interface RemoteDataSource {

    suspend fun getGames(
        page: Int? = null,
        pageSize: Int? = null,
        search: String? = null,
        genres: String? = null,
        ordering: String? = null
    ): GamesResponse

    suspend fun getGenres(
        page: Int? = null,
        pageSize: Int? = null
    ): GenresResponse
}
