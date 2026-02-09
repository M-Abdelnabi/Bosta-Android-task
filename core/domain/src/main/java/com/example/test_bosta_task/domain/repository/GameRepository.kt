package com.example.test_bosta_task.domain.repository

import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.domain.model.Resource

interface GameRepository {

    suspend fun getGames(
        page: Int? = null,
        pageSize: Int? = null,
        search: String? = null,
        genres: String? = null,
        ordering: String? = null
    ): Resource<List<Game>>

    suspend fun getGameDetails(id: Int): Resource<GameDetails>
    suspend fun getCachedGameDetails(id: Int): GameDetails?

    suspend fun getGenres(
        page: Int? = null,
        pageSize: Int? = null
    ): Resource<List<Genre>>
}
