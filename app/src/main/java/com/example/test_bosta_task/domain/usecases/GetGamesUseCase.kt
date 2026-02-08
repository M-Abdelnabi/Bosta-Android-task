package com.example.test_bosta_task.domain.usecases

import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GetGamesUseCase @Inject constructor(
    private val gameRepository: GameRepository
) {
    suspend operator fun invoke(
        page: Int? = null,
        pageSize: Int? = null,
        search: String? = null,
        genres: String? = null,
        ordering: String? = null
    ): Resource<List<Game>> {
        return gameRepository.getGames(
            page = page,
            pageSize = pageSize,
            search = search,
            genres = genres,
            ordering = ordering
        )
    }
}
