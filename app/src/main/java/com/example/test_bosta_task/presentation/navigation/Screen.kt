package com.example.test_bosta_task.presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
data object Home

@Serializable
data class Details(val gameId: Int)
