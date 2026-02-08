package com.example.test_bosta_task.domain.entity

data class Game(
    val id: Int,
    val name: String,
    val released: String?,
    val backgroundImage: String?,
    val rating: Double?,
    val shortScreenshots: List<ShortScreenshot>?,
    val genreIds: List<Int> = emptyList()
)

data class ShortScreenshot(
    val id: Int,
    val image: String?
)

data class Genre(
    val id: Int,
    val name: String?,
    val gamesCount: Int?,
    val imageBackground: String?
)

data class GameDetails(
    val id: Int,
    val name: String,
    val released: String?,
    val backgroundImage: String?,
    val rating: Double?,
    val description: String?,
    val genres: List<Genre>
)
