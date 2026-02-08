package com.example.test_bosta_task.data.mappers

import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GameDto
import com.example.test_bosta_task.data.source.remote.dto.GenreDto
import com.example.test_bosta_task.data.source.remote.dto.ShortScreenshotDto
import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.GameDetails
import com.example.test_bosta_task.domain.entity.Genre
import com.example.test_bosta_task.domain.entity.ShortScreenshot

fun GameDto.toDomain(): Game {
    return Game(
        id = this.id ?: 0,
        name = this.name ?: "",
        released = this.released,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        shortScreenshots = this.shortScreenshots?.filterNotNull()?.map { it.toDomain() },
        genreIds = this.genres?.filterNotNull()?.map { it.id ?: 0 } ?: emptyList()
    )
}

fun ShortScreenshotDto.toDomain(): ShortScreenshot {
    return ShortScreenshot(
        id = this.id ?: 0,
        image = this.image
    )
}

fun GameDetailsDto.toDomain(): GameDetails {
    return GameDetails(
        id = this.id ?: 0,
        name = this.name ?: "",
        released = this.released,
        backgroundImage = this.backgroundImage,
        rating = this.rating,
        description = this.descriptionRaw,
        genres = this.genres?.filterNotNull()?.map { it.toDomain() } ?: emptyList()
    )
}

fun GenreDto.toDomain(): Genre {
    return Genre(
        id = this.id ?: 0,
        name = this.name,
        gamesCount = this.gamesCount,
        imageBackground = this.imageBackground
    )
}
