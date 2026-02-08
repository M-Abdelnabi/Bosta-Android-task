package com.example.test_bosta_task.presentation.screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.Genre
import com.example.test_bosta_task.domain.usecases.GetGamesUseCase
import com.example.test_bosta_task.domain.usecases.GetGenresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val genres: List<Genre> = emptyList(),
    val games: List<Game> = emptyList(),
    val allGames: List<Game> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val selectedGenreId: Int? = null
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getGamesUseCase: GetGamesUseCase,
    private val getGenresUseCase: GetGenresUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }

            try {
                val genresDeferred = async { getGenresUseCase() }
                val gamesDeferred = async { getGamesUseCase() }

                val genres = genresDeferred.await()
                val games = gamesDeferred.await()

                if (genres.isEmpty() && games.isEmpty()) {
                    _uiState.update { state ->
                        state.copy(
                            isLoading = false,
                            error = "No data available. Please check your connection."
                        )
                    }
                } else {
                    _uiState.update { state ->
                        state.copy(
                            genres = genres,
                            games = games,
                            allGames = games,
                            isLoading = false,
                            error = null
                        )
                    }
                }
            } catch (e: Exception) {
                _uiState.update { state ->
                    state.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to load data"
                    )
                }
            }
        }
    }

    fun onGenreSelected(genreId: Int?) {
        _uiState.update { state ->
            val filteredGames = if (genreId == null) {
                state.allGames
            } else {
                state.allGames.filter { game ->
                    game.genreIds.contains(genreId)
                }
            }

            state.copy(
                selectedGenreId = genreId,
                games = filteredGames
            )
        }
    }

}
