package com.example.test_bosta_task.presentation.feature.home

import androidx.annotation.StringRes
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.usecase.GetGamesUseCase
import com.example.test_bosta_task.domain.usecase.GetGenresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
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

    private var paginationJob: Job? = null

    init {
        onEvent(HomeEvent.LoadData)
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadData -> loadData()
            is HomeEvent.Retry -> loadData()
            is HomeEvent.LoadNextPage -> loadNextPage()
            is HomeEvent.SearchQueryChanged -> updateSearchQuery(event.query)
            is HomeEvent.SelectGenre -> selectGenre(event.genreId)
        }
    }

    private fun loadData() {
        paginationJob?.cancel()
        viewModelScope.launch {
            _uiState.update { it.copy(screenState = ScreenState.Loading) }

            val genresDeferred = async { getGenresUseCase() }
            val gamesDeferred = async { getGamesUseCase(page = 1, pageSize = PAGE_SIZE) }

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
                            games = filterGames(gamesResult.data, state.selectedGenreId, state.searchQuery),
                            emptyMessageRes = emptyMessageRes(state.searchQuery, state.selectedGenreId),
                            currentPage = 1,
                            hasMorePages = gamesResult.data.size >= PAGE_SIZE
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

    private fun loadNextPage() {
        val currentState = _uiState.value
        if (currentState.isLoadingMore || !currentState.hasMorePages) return
        if (currentState.screenState !is ScreenState.Success) return

        paginationJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoadingMore = true) }

            val nextPage = currentState.currentPage + 1
            when (val result = getGamesUseCase(page = nextPage, pageSize = PAGE_SIZE)) {
                is Resource.Success -> {
                    _uiState.update { state ->
                        val updatedAllGames = state.allGames + result.data
                        state.copy(
                            allGames = updatedAllGames,
                            games = filterGames(updatedAllGames, state.selectedGenreId, state.searchQuery),
                            emptyMessageRes = emptyMessageRes(state.searchQuery, state.selectedGenreId),
                            currentPage = nextPage,
                            isLoadingMore = false,
                            hasMorePages = result.data.size >= PAGE_SIZE
                        )
                    }
                    autoLoadMoreIfNeeded()
                }
                is Resource.Error -> {
                    _uiState.update { it.copy(isLoadingMore = false) }
                }
            }
        }
    }

    private fun updateSearchQuery(query: String) {
        _uiState.update { state ->
            state.copy(
                searchQuery = query,
                games = filterGames(state.allGames, state.selectedGenreId, query),
                emptyMessageRes = emptyMessageRes(query, state.selectedGenreId)
            )
        }
    }

    private fun selectGenre(genreId: Int?) {
        _uiState.update { state ->
            state.copy(
                selectedGenreId = genreId,
                games = filterGames(state.allGames, genreId, state.searchQuery),
                emptyMessageRes = emptyMessageRes(state.searchQuery, genreId)
            )
        }
        autoLoadMoreIfNeeded()
    }

    private fun autoLoadMoreIfNeeded() {
        val state = _uiState.value
        if (
            state.selectedGenreId != null &&
            state.searchQuery.isBlank() &&
            state.games.isEmpty() &&
            state.hasMorePages &&
            !state.isLoadingMore &&
            state.screenState is ScreenState.Success
        ) {
            loadNextPage()
        }
    }

    @StringRes
    private fun emptyMessageRes(query: String, genreId: Int?): Int = when {
        query.isNotBlank() -> R.string.empty_no_search_results
        genreId != null -> R.string.empty_no_category_results
        else -> R.string.empty_no_games
    }

    private fun filterGames(allGames: List<Game>, genreId: Int?, query: String): List<Game> {
        var result = allGames
        if (genreId != null) {
            result = result.filter { it.genreIds.contains(genreId) }
        }
        if (query.isNotBlank()) {
            result = result.filter { it.name.contains(query, ignoreCase = true) }
        }
        return result
    }

    companion object {
        private const val PAGE_SIZE = 20
    }
}
