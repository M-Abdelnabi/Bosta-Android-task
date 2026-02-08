package com.example.test_bosta_task.data.mappers

import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import com.example.test_bosta_task.data.source.remote.dto.GameDto
import com.example.test_bosta_task.data.source.remote.dto.GenreDto
import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.Genre

fun GameDto.toEntity(): GameEntity {
    return GameEntity(
        id = this.id ?: 0,
        name = this.name ?: "",
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        genreIds = this.genres?.filterNotNull()?.map { it.id ?: 0 }?.joinToString(","),
        released = released
    )
}

fun GenreDto.toEntity(): GenreEntity {
    return GenreEntity(
        id = this.id ?: 0,
        name = this.name
    )
}

fun GameEntity.toDomain(): Game {
    return Game(
        id = this.id,
        name = this.name,
        released = released,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        shortScreenshots = null,
        genreIds = this.genreIds?.split(",")?.mapNotNull { it.toIntOrNull() } ?: emptyList()
    )
}

fun GenreEntity.toDomain(): Genre {
    return Genre(
        id = this.id,
        name = this.name,
        gamesCount = null,
        imageBackground = null
    )
}
