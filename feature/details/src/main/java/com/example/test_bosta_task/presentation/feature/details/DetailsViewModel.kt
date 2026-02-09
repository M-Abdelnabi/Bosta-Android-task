package com.example.test_bosta_task.presentation.feature.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.usecase.GetCachedGameDetailsUseCase
import com.example.test_bosta_task.domain.usecase.GetGameDetailsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailsViewModel @Inject constructor(
    private val getCachedGameDetailsUseCase: GetCachedGameDetailsUseCase,
    private val getGameDetailsUseCase: GetGameDetailsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val gameId: Int = checkNotNull(savedStateHandle["gameId"])

    private val _uiState = MutableStateFlow<DetailsScreenState>(DetailsScreenState.Loading)
    val uiState: StateFlow<DetailsScreenState> = _uiState.asStateFlow()

    init {
        loadInitialDetails()
    }

    fun onEvent(event: DetailsEvent) {
        when (event) {
            is DetailsEvent.Retry -> {
                val hasVisibleContent = _uiState.value is DetailsScreenState.Success
                loadNetworkDetails(showLoading = !hasVisibleContent)
            }
        }
    }

    private fun loadInitialDetails() {
        viewModelScope.launch {
            val cached = getCachedGameDetailsUseCase(gameId)
            if (cached != null) {
                val needsDescription = cached.description.isNullOrBlank()
                _uiState.value = DetailsScreenState.Success(
                    game = cached,
                    isDescriptionLoading = needsDescription
                )
                if (needsDescription) {
                    loadNetworkDetails(showLoading = false)
                }
            } else {
                loadNetworkDetails(showLoading = true)
            }
        }
    }

    private fun loadNetworkDetails(showLoading: Boolean) {
        viewModelScope.launch {
            if (showLoading) {
                _uiState.value = DetailsScreenState.Loading
            } else {
                val current = _uiState.value
                if (current is DetailsScreenState.Success) {
                    _uiState.value = current.copy(isDescriptionLoading = true)
                }
            }

            when (val result = getGameDetailsUseCase(gameId)) {
                is Resource.Success -> {
                    _uiState.value = DetailsScreenState.Success(
                        game = result.data,
                        isDescriptionLoading = false
                    )
                }
                is Resource.Error -> {
                    val current = _uiState.value
                    if (current is DetailsScreenState.Success) {
                        _uiState.value = current.copy(isDescriptionLoading = false)
                    } else {
                        _uiState.value = DetailsScreenState.Error(result.error.message)
                    }
                }
            }
        }
    }
}
