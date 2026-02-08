package com.example.test_bosta_task.presentation.feature.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.usecases.GetGameDetailsUseCase
import com.example.test_bosta_task.presentation.navigation.Details
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val gameId: Int = savedStateHandle.toRoute<Details>().gameId

    private val _uiState = MutableStateFlow<DetailsScreenState>(DetailsScreenState.Loading)
    val uiState: StateFlow<DetailsScreenState> = _uiState.asStateFlow()

    init {
        loadDetails()
    }

    fun onEvent(event: DetailsEvent) {
        when (event) {
            is DetailsEvent.Retry -> loadDetails()
        }
    }

    private fun loadDetails() {
        viewModelScope.launch {
            _uiState.value = DetailsScreenState.Loading

            when (val result = getGameDetailsUseCase(gameId)) {
                is Resource.Success -> {
                    _uiState.value = DetailsScreenState.Success(result.data)
                }
                is Resource.Error -> {
                    _uiState.value = DetailsScreenState.Error(result.error.message)
                }
            }
        }
    }
}
