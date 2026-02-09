package com.example.test_bosta_task.data.repository

import com.example.test_bosta_task.data.source.local.GameLocalDataSource
import com.example.test_bosta_task.data.source.local.entity.GameEntity
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import com.example.test_bosta_task.data.source.remote.GameRemoteDataSource
import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GameDto
import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenreDto
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse
import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Resource
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException

class GameRepositoryImplTest {

    @Test
    fun getGames_returnsMappedRemoteGames_andCachesFirstPage() = runTest {
        val local = FakeLocalDataSource()
        val remote = FakeRemoteDataSource().apply {
            gamesResponse = GamesResponse(
                results = listOf(
                    GameDto(
                        id = 1,
                        name = "Game One",
                        released = "2020-01-01",
                        backgroundImage = "img",
                        rating = 4.2,
                        genres = listOf(GenreDto(id = 7))
                    )
                )
            )
        }
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGames(page = 1, pageSize = 20, search = null, genres = null, ordering = null)

        assertTrue(result is Resource.Success)
        val games = (result as Resource.Success).data
        assertEquals(1, games.size)
        assertEquals(1, games.first().id)
        assertEquals(listOf(7), games.first().genreIds)
        assertTrue(local.clearGamesCalled)
        assertEquals(1, local.savedGames.size)
    }

    @Test
    fun getGames_doesNotClearCache_whenPageIsNotFirst() = runTest {
        val local = FakeLocalDataSource()
        val remote = FakeRemoteDataSource().apply {
            gamesResponse = GamesResponse(results = listOf(GameDto(id = 2, name = "Game Two")))
        }
        val repository = GameRepositoryImpl(local, remote)

        repository.getGames(page = 2, pageSize = 20, search = null, genres = null, ordering = null)

        assertTrue(!local.clearGamesCalled)
        assertEquals(1, local.savedGames.size)
    }

    @Test
    fun getGames_returnsCache_whenNetworkFails() = runTest {
        val local = FakeLocalDataSource().apply {
            cachedGames = listOf(
                GameEntity(
                    id = 11,
                    name = "Cached",
                    backgroundImage = null,
                    rating = 3.0,
                    genreIds = "1,2",
                    released = "2019-01-01",
                    description = null
                )
            )
        }
        val remote = FakeRemoteDataSource().apply {
            gamesThrowable = IOException("offline")
        }
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGames(page = 1, pageSize = 20, search = null, genres = null, ordering = null)

        assertTrue(result is Resource.Success)
        val games = (result as Resource.Success).data
        assertEquals(1, games.size)
        assertEquals(11, games.first().id)
        assertEquals(listOf(1, 2), games.first().genreIds)
    }

    @Test
    fun getGenres_returnsCache_whenAvailable() = runTest {
        val local = FakeLocalDataSource().apply {
            cachedGenres = listOf(GenreEntity(id = 4, name = "Action"))
        }
        val remote = FakeRemoteDataSource()
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGenres(page = 1, pageSize = 20)

        assertTrue(result is Resource.Success)
        val genres = (result as Resource.Success).data
        assertEquals(1, genres.size)
        assertEquals(4, genres.first().id)
        assertEquals(0, remote.getGenresCalls)
    }

    @Test
    fun getGenres_fetchesAndSaves_whenCacheIsEmpty() = runTest {
        val local = FakeLocalDataSource()
        val remote = FakeRemoteDataSource().apply {
            genresResponse = GenresResponse(
                results = listOf(
                    GenreDto(id = 9, name = "RPG", gamesCount = 100, imageBackground = "img")
                )
            )
        }
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGenres(page = 1, pageSize = 10)

        assertTrue(result is Resource.Success)
        val genres = (result as Resource.Success).data
        assertEquals(1, genres.size)
        assertEquals(9, genres.first().id)
        assertEquals(1, local.savedGenres.size)
        assertEquals(1, remote.getGenresCalls)
    }

    @Test
    fun getGameDetails_returnsMappedDetails() = runTest {
        val local = FakeLocalDataSource()
        val remote = FakeRemoteDataSource().apply {
            gameDetailsResponse = GameDetailsDto(
                id = 55,
                name = "Details",
                released = "2021-01-01",
                backgroundImage = "img",
                rating = 4.9,
                descriptionRaw = "Description",
                genres = listOf(GenreDto(id = 3, name = "Adventure"))
            )
        }
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGameDetails(55)

        assertTrue(result is Resource.Success)
        val details = (result as Resource.Success).data
        assertEquals(55, details.id)
        assertEquals("Details", details.name)
        assertEquals(1, details.genres.size)
        assertEquals(3, details.genres.first().id)
    }

    @Test
    fun getGameDetails_returnsCached_whenCachedHasDescription() = runTest {
        val local = FakeLocalDataSource().apply {
            cachedGameById = GameEntity(
                id = 7,
                name = "Cached Details",
                backgroundImage = null,
                rating = 4.1,
                genreIds = "2",
                released = "2020-03-03",
                description = "Cached description"
            )
        }
        val remote = FakeRemoteDataSource()
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGameDetails(7)

        assertTrue(result is Resource.Success)
        val details = (result as Resource.Success).data
        assertEquals("Cached description", details.description)
    }

    @Test
    fun getGames_returnsError_whenNetworkFailsAndCacheEmpty() = runTest {
        val local = FakeLocalDataSource()
        val remote = FakeRemoteDataSource().apply {
            gamesThrowable = IOException("offline")
        }
        val repository = GameRepositoryImpl(local, remote)

        val result = repository.getGames(page = 1, pageSize = 20, search = null, genres = null, ordering = null)

        assertTrue(result is Resource.Error)
        assertTrue((result as Resource.Error).error is DataError.Network)
    }

    private class FakeLocalDataSource : GameLocalDataSource {
        var savedGames: List<GameEntity> = emptyList()
        var savedGenres: List<GenreEntity> = emptyList()
        var cachedGames: List<GameEntity> = emptyList()
        var cachedGenres: List<GenreEntity> = emptyList()
        var clearGamesCalled: Boolean = false
        var cachedGameById: GameEntity? = null

        override suspend fun saveGames(games: List<GameEntity>) {
            savedGames = games
        }

        override suspend fun getAllGames(): List<GameEntity> = cachedGames

        override suspend fun getGamesByGenre(genreId: Int): List<GameEntity> = emptyList()

        override suspend fun getGameById(id: Int): GameEntity? = cachedGameById

        override suspend fun clearGamesCache() {
            clearGamesCalled = true
        }

        override suspend fun saveGenres(genres: List<GenreEntity>) {
            savedGenres = genres
        }

        override suspend fun getAllGenres(): List<GenreEntity> = cachedGenres

        override suspend fun clearGenresCache() = Unit
    }

    private class FakeRemoteDataSource : GameRemoteDataSource {
        var gamesResponse: GamesResponse = GamesResponse(results = emptyList())
        var genresResponse: GenresResponse = GenresResponse(results = emptyList())
        var gameDetailsResponse: GameDetailsDto = GameDetailsDto()
        var gamesThrowable: Throwable? = null
        var getGenresCalls: Int = 0

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            search: String?,
            genres: String?,
            ordering: String?
        ): GamesResponse {
            gamesThrowable?.let { throw it }
            return gamesResponse
        }

        override suspend fun getGameDetails(id: Int): GameDetailsDto = gameDetailsResponse

        override suspend fun getGenres(page: Int?, pageSize: Int?): GenresResponse {
            getGenresCalls += 1
            return genresResponse
        }
    }
}
