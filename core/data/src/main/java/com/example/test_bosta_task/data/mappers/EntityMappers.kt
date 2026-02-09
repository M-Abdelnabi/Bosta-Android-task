package com.example.test_bosta_task.data.mappers

import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import com.example.test_bosta_task.data.source.remote.dto.GameDto
import com.example.test_bosta_task.data.source.remote.dto.GenreDto
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre

fun GameDto.toEntity(): GameEntity {
    return GameEntity(
        id = this.id ?: 0,
        name = this.name ?: "",
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        genreIds = this.genres?.filterNotNull()?.map { it.id ?: 0 }?.joinToString(","),
        released = released,
        description = null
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

fun GameEntity.toDetailsDomain(): GameDetails {
    return GameDetails(
        id = this.id,
        name = this.name,
        released = this.released,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        description = this.description,
        genres = emptyList()
    )
}

fun GameDetails.toEntity(previous: GameEntity? = null): GameEntity {
    return GameEntity(
        id = this.id,
        name = this.name,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        genreIds = this.genres.map { it.id }.takeIf { it.isNotEmpty() }?.joinToString(",")
            ?: previous?.genreIds,
        released = this.released,
        description = this.description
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
