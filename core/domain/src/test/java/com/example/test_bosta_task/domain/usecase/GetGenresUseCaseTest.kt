package com.example.test_bosta_task.domain.usecase

import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetGenresUseCaseTest {

    @Test
    fun invoke_returnsSuccess_whenRepositoryReturnsSuccess() = runTest {
        val expected = Resource.Success(
            listOf(
                Genre(id = 1, name = "Action", gamesCount = 100, imageBackground = null)
            )
        )
        val repository = FakeGameRepository(genresResult = expected)
        val useCase = GetGenresUseCase(repository)

        val result = useCase(page = 3, pageSize = 15)

        assertEquals(expected, result)
        assertEquals(3, repository.lastPage)
        assertEquals(15, repository.lastPageSize)
    }

    @Test
    fun invoke_returnsError_whenRepositoryReturnsError() = runTest {
        val expected = Resource.Error(DataError.Server(500, "Server error"))
        val repository = FakeGameRepository(genresResult = expected)
        val useCase = GetGenresUseCase(repository)

        val result = useCase()

        assertTrue(result is Resource.Error)
        assertEquals(expected, result)
    }

    private class FakeGameRepository(
        private val genresResult: Resource<List<Genre>>
    ) : GameRepository {
        var lastPage: Int? = null
        var lastPageSize: Int? = null

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            genres: String?,
            ordering: String?
        ): Resource<List<Game>> = throw UnsupportedOperationException()

        override suspend fun getGameDetails(id: Int): Resource<GameDetails> = throw UnsupportedOperationException()

        override suspend fun getCachedGameDetails(id: Int): GameDetails? {
            return null
        }

        override suspend fun getGenres(page: Int?, pageSize: Int?): Resource<List<Genre>> {
            lastPage = page
            lastPageSize = pageSize
            return genresResult
        }
    }
}
