package com.example.test_bosta_task.data.mappers

import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import com.example.test_bosta_task.data.source.remote.dto.GameDto
import com.example.test_bosta_task.data.source.remote.dto.GenreDto
import com.example.test_bosta_task.data.source.remote.dto.ShortScreenshotDto
import org.junit.Assert.assertEquals
import org.junit.Test

class MappersTest {

    @Test
    fun gameDto_toDomain_mapsAllFields() {
        val dto = GameDto(
            id = 4,
            name = "Test Game",
            released = "2022-01-01",
            backgroundImage = "img",
            rating = 4.4,
            shortScreenshots = listOf(ShortScreenshotDto(id = 7, image = "s1")),
            genres = listOf(GenreDto(id = 9, name = "Action"))
        )

        val domain = dto.toDomain()

        assertEquals(4, domain.id)
        assertEquals("Test Game", domain.name)
        assertEquals("2022-01-01", domain.released)
        assertEquals("img", domain.backgroundImage)
        assertEquals(4.4, domain.rating)
        assertEquals(1, domain.shortScreenshots?.size)
        assertEquals(listOf(9), domain.genreIds)
    }

    @Test
    fun gameDto_toEntity_mapsGenreIdsAsCsv() {
        val dto = GameDto(
            id = 1,
            name = "Game",
            genres = listOf(GenreDto(id = 3), GenreDto(id = 8))
        )

        val entity = dto.toEntity()

        assertEquals(1, entity.id)
        assertEquals("Game", entity.name)
        assertEquals("3,8", entity.genreIds)
    }

    @Test
    fun gameEntity_toDomain_splitsGenreCsv() {
        val entity = GameEntity(
            id = 10,
            name = "Entity Game",
            backgroundImage = null,
            rating = 3.5,
            genreIds = "5,11",
            released = "2020-02-02"
        )

        val domain = entity.toDomain()

        assertEquals(10, domain.id)
        assertEquals("Entity Game", domain.name)
        assertEquals(listOf(5, 11), domain.genreIds)
    }

    @Test
    fun genreDto_toDomain_and_toEntity_mapFields() {
        val dto = GenreDto(id = 6, name = "RPG", gamesCount = 90, imageBackground = "img")

        val domain = dto.toDomain()
        val entity = dto.toEntity()

        assertEquals(6, domain.id)
        assertEquals("RPG", domain.name)
        assertEquals(90, domain.gamesCount)
        assertEquals("img", domain.imageBackground)
        assertEquals(6, entity.id)
        assertEquals("RPG", entity.name)
    }

    @Test
    fun genreEntity_toDomain_setsNullableFieldsToNull() {
        val entity = GenreEntity(id = 2, name = "Indie")

        val domain = entity.toDomain()

        assertEquals(2, domain.id)
        assertEquals("Indie", domain.name)
        assertEquals(null, domain.gamesCount)
        assertEquals(null, domain.imageBackground)
    }
}
