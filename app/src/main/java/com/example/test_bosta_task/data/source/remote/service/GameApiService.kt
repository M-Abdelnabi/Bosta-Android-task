package com.example.test_bosta_task.data.source.remote.service

import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GameApiService {

    @GET("games")
    suspend fun getGames(
        @Query("page") page: Int? = null,
        @Query("page_size") pageSize: Int? = null,
        @Query("search") search: String? = null,
        @Query("genres") genres: String? = null,
        @Query("ordering") ordering: String? = null
    ): GamesResponse

    @GET("games/{id}")
    suspend fun getGameDetails(
        @Path("id") id: Int
    ): GameDetailsDto

    @GET("genres")
    suspend fun getGenres(
        @Query("page") page: Int? = null,
        @Query("page_size") pageSize: Int? = null
    ): GenresResponse
}