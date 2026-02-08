package com.example.test_bosta_task.presentation.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_bosta_task.domain.model.Resource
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

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getGamesUseCase: GetGamesUseCase,
    private val getGenresUseCase: GetGenresUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        onEvent(HomeEvent.LoadData)
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadData -> loadData()
            is HomeEvent.Retry -> loadData()
            is HomeEvent.SelectGenre -> selectGenre(event.genreId)
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            _uiState.update { it.copy(screenState = ScreenState.Loading) }

            val genresDeferred = async { getGenresUseCase() }
            val gamesDeferred = async { getGamesUseCase() }

            val genresResult = genresDeferred.await()
            val gamesResult = gamesDeferred.await()

            val genres = when (genresResult) {
                is Resource.Success -> genresResult.data
                is Resource.Error -> emptyList()
            }

            when (gamesResult) {
                is Resource.Success -> {
                    _uiState.update { state ->
                        state.copy(
                            screenState = ScreenState.Success,
                            genres = genres,
                            allGames = gamesResult.data,
                            games = gamesResult.data
                        )
                    }
                }
                is Resource.Error -> {
                    _uiState.update { state ->
                        state.copy(
                            screenState = ScreenState.Error(gamesResult.error.message),
                            genres = genres
                        )
                    }
                }
            }
        }
    }

    private fun selectGenre(genreId: Int?) {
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
