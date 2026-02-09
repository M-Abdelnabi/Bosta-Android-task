package com.example.test_bosta_task.data.source.remote

import com.example.test_bosta_task.data.source.remote.dto.GameDetailsDto
import com.example.test_bosta_task.data.source.remote.dto.GamesResponse
import com.example.test_bosta_task.data.source.remote.dto.GenresResponse
import com.example.test_bosta_task.data.source.remote.service.GameApiService
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class GameRemoteDataSourceImplTest {

    @Test
    fun getGames_delegatesToApiServiceWithSameArguments() = runTest {
        val service = FakeGameApiService()
        val dataSource = GameRemoteDataSourceImpl(service)

        val expected = GamesResponse(count = 10)
        service.gamesResponse = expected

        val result = dataSource.getGames(
            page = 2,
            pageSize = 20,
            search = "zelda",
            genres = "4",
            ordering = "-rating"
        )

        assertEquals(expected, result)
        assertEquals(2, service.lastGamesPage)
        assertEquals(20, service.lastGamesPageSize)
        assertEquals("zelda", service.lastGamesSearch)
        assertEquals("4", service.lastGamesGenres)
        assertEquals("-rating", service.lastGamesOrdering)
    }

    @Test
    fun getGameDetails_delegatesToApiService() = runTest {
        val service = FakeGameApiService()
        val dataSource = GameRemoteDataSourceImpl(service)

        val expected = GameDetailsDto(id = 99)
        service.gameDetailsResponse = expected

        val result = dataSource.getGameDetails(99)

        assertEquals(expected, result)
        assertEquals(99, service.lastGameDetailsId)
    }

    @Test
    fun getGenres_delegatesToApiServiceWithSameArguments() = runTest {
        val service = FakeGameApiService()
        val dataSource = GameRemoteDataSourceImpl(service)

        val expected = GenresResponse(count = 3)
        service.genresResponse = expected

        val result = dataSource.getGenres(page = 1, pageSize = 10)

        assertEquals(expected, result)
        assertEquals(1, service.lastGenresPage)
        assertEquals(10, service.lastGenresPageSize)
    }

    private class FakeGameApiService : GameApiService {
        var gamesResponse: GamesResponse = GamesResponse()
        var gameDetailsResponse: GameDetailsDto = GameDetailsDto()
        var genresResponse: GenresResponse = GenresResponse()

        var lastGamesPage: Int? = null
        var lastGamesPageSize: Int? = null
        var lastGamesSearch: String? = null
        var lastGamesGenres: String? = null
        var lastGamesOrdering: String? = null
        var lastGameDetailsId: Int? = null
        var lastGenresPage: Int? = null
        var lastGenresPageSize: Int? = null

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            search: String?,
            genres: String?,
            ordering: String?
        ): GamesResponse {
            lastGamesPage = page
            lastGamesPageSize = pageSize
            lastGamesSearch = search
            lastGamesGenres = genres
            lastGamesOrdering = ordering
            return gamesResponse
        }

        override suspend fun getGameDetails(id: Int): GameDetailsDto {
            lastGameDetailsId = id
            return gameDetailsResponse
        }

        override suspend fun getGenres(page: Int?, pageSize: Int?): GenresResponse {
            lastGenresPage = page
            lastGenresPageSize = pageSize
            return genresResponse
        }
    }
}
