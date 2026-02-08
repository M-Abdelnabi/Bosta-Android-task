package com.example.test_bosta_task.domain.repository

import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.Genre

interface GameRepository {

    suspend fun getGames(
        page: Int? = null,
        pageSize: Int? = null,
        search: String? = null,
        genres: String? = null,
        ordering: String? = null
    ): List<Game>

    suspend fun getGenres(
        page: Int? = null,
        pageSize: Int? = null
    ): List<Genre>
}
