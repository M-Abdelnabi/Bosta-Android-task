package com.example.test_bosta_task.domain.model

data class GameDetails(
    val id: Int,
    val name: String,
    val released: String?,
    val backgroundImage: String?,
    val rating: Double?,
    val description: String?,
    val genres: List<Genre>
)
