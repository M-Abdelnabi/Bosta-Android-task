package com.example.test_bosta_task.domain.usecases

import com.example.test_bosta_task.domain.entity.GameDetails
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import javax.inject.Inject

class GetGameDetailsUseCase @Inject constructor(
    private val gameRepository: GameRepository
) {
    suspend operator fun invoke(id: Int): Resource<GameDetails> {
        return gameRepository.getGameDetails(id)
    }
}
