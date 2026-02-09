package com.example.test_bosta_task.domain.usecase

import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GetCachedGameDetailsUseCase @Inject constructor(
    private val gameRepository: GameRepository
) {
    suspend operator fun invoke(id: Int): GameDetails? {
        return gameRepository.getCachedGameDetails(id)
    }
}
