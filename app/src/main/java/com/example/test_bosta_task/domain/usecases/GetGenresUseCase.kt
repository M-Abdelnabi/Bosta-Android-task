package com.example.test_bosta_task.domain.usecases

import com.example.test_bosta_task.domain.entity.Genre
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GetGenresUseCase @Inject constructor(
    private val gameRepository: GameRepository
) {
    suspend operator fun invoke(
        page: Int? = null,
        pageSize: Int? = null
    ): Resource<List<Genre>> {
        return gameRepository.getGenres(
            page = page,
            pageSize = pageSize
        )
    }
}
