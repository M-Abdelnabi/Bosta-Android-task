package com.example.test_bosta_task.presentation.feature.details

import com.example.test_bosta_task.domain.entity.GameDetails

sealed interface DetailsScreenState {
    data object Loading : DetailsScreenState
    data class Success(val game: GameDetails) : DetailsScreenState
    data class Error(val message: String) : DetailsScreenState
}
