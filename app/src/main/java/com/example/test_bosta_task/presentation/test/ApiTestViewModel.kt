package com.example.test_bosta_task.presentation.test

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_bosta_task.data.source.local.LocalDataSource
import com.example.test_bosta_task.domain.usecases.GetGamesUseCase
import com.example.test_bosta_task.domain.usecases.GetGenresUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ApiTestViewModel @Inject constructor(
    private val getGamesUseCase: GetGamesUseCase,
    private val getGenresUseCase: GetGenresUseCase,
    private val localDataSource: LocalDataSource
) : ViewModel() {

    fun testApiCalls() {
        viewModelScope.launch {
            val games = getGamesUseCase(page = 1, pageSize = 10)
            val genres = getGenresUseCase(page = 1, pageSize = 10)
            val cachedGames = localDataSource.getAllGames()
            val cachedGenres = localDataSource.getAllGenres()
        }
    }
}
