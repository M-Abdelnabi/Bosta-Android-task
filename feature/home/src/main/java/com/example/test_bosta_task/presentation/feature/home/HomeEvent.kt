package com.example.test_bosta_task.presentation.feature.home

sealed interface HomeEvent {
    data object LoadData : HomeEvent
    data object Retry : HomeEvent
    data object LoadNextPage : HomeEvent
    data class SearchQueryChanged(val query: String) : HomeEvent
    data class SelectGenre(val genreId: Int?) : HomeEvent
}
