package com.example.test_bosta_task.domain.model

data class Game(
    val id: Int,
    val name: String,
    val released: String?,
    val backgroundImage: String?,
    val rating: Double?,
    val shortScreenshots: List<ShortScreenshot>?,
    val genreIds: List<Int> = emptyList()
)
