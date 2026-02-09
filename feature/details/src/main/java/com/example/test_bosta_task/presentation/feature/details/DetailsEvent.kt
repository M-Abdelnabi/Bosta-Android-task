package com.example.test_bosta_task.presentation.feature.details

sealed interface DetailsEvent {
    data object Retry : DetailsEvent
}
