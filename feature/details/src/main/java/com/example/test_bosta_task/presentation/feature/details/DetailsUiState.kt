package com.example.test_bosta_task.presentation.feature.details

import com.example.test_bosta_task.domain.model.GameDetails

sealed interface DetailsScreenState {
    data object Loading : DetailsScreenState
    data class Success(
        val game: GameDetails,
        val isDescriptionLoading: Boolean = false
    ) : DetailsScreenState
    data class Error(val message: String) : DetailsScreenState
}
