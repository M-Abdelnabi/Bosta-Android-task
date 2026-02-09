package com.example.test_bosta_task.domain.usecase

import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetGamesUseCaseTest {

    @Test
    fun invoke_returnsSuccess_whenRepositoryReturnsSuccess() = runTest {
        val expected = Resource.Success(
            listOf(
                Game(
                    id = 1,
                    name = "GTA V",
                    released = "2013-09-17",
                    backgroundImage = null,
                    rating = 4.5,
                    shortScreenshots = null,
                    genreIds = listOf(4, 3)
                )
            )
        )
        val repository = FakeGameRepository(gamesResult = expected)
        val useCase = GetGamesUseCase(repository)

        val result = useCase(page = 2, pageSize = 20, search = "gta", genres = "4", ordering = "-rating")

        assertEquals(expected, result)
        assertEquals(2, repository.lastPage)
        assertEquals(20, repository.lastPageSize)
        assertEquals("gta", repository.lastSearch)
        assertEquals("4", repository.lastGenres)
        assertEquals("-rating", repository.lastOrdering)
    }

    @Test
    fun invoke_returnsError_whenRepositoryReturnsError() = runTest {
        val expected = Resource.Error(DataError.Network("No internet"))
        val repository = FakeGameRepository(gamesResult = expected)
        val useCase = GetGamesUseCase(repository)

        val result = useCase(page = 1, pageSize = 10)

        assertTrue(result is Resource.Error)
        assertEquals(expected, result)
    }

    private class FakeGameRepository(
        private val gamesResult: Resource<List<Game>>
    ) : GameRepository {
        var lastPage: Int? = null
        var lastPageSize: Int? = null
        var lastSearch: String? = null
        var lastGenres: String? = null
        var lastOrdering: String? = null

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            search: String?,
            genres: String?,
            ordering: String?
        ): Resource<List<Game>> {
            lastPage = page
            lastPageSize = pageSize
            lastSearch = search
            lastGenres = genres
            lastOrdering = ordering
            return gamesResult
        }

        override suspend fun getGameDetails(id: Int) = throw UnsupportedOperationException()

        override suspend fun getGenres(page: Int?, pageSize: Int?) = throw UnsupportedOperationException()
    }
}
