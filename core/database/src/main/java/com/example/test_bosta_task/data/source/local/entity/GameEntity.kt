package com.example.test_bosta_task.data.source.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "games")
data class GameEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val backgroundImage: String?,
    val rating: Double?,
    val genreIds: String?,
    val released: String?,
    val description: String? = null
)
