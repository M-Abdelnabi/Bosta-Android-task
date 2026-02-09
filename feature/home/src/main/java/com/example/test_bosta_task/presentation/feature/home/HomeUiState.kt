package com.example.test_bosta_task.presentation.feature.home

import androidx.annotation.StringRes
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.Genre

sealed interface ScreenState {
    data object Loading : ScreenState
    data object Success : ScreenState
    data class Error(val message: String) : ScreenState
}

data class HomeUiState(
    val screenState: ScreenState = ScreenState.Loading,
    val genres: List<Genre> = emptyList(),
    val allGames: List<Game> = emptyList(),
    val games: List<Game> = emptyList(),
    val selectedGenreId: Int? = null,
    val searchQuery: String = "",
    @StringRes val emptyMessageRes: Int = R.string.empty_no_games,
    val currentPage: Int = 1,
    val isLoadingMore: Boolean = false,
    val hasMorePages: Boolean = true
)
