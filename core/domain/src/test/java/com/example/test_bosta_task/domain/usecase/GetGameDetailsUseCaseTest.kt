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

class GetGameDetailsUseCaseTest {

    @Test
    fun invoke_returnsSuccess_whenRepositoryReturnsSuccess() = runTest {
        val expected = Resource.Success(
            GameDetails(
                id = 10,
                name = "The Witcher 3",
                released = "2015-05-19",
                backgroundImage = null,
                rating = 4.7,
                description = "RPG",
                genres = listOf(Genre(id = 2, name = "RPG", gamesCount = null, imageBackground = null))
            )
        )
        val repository = FakeGameRepository(detailsResult = expected)
        val useCase = GetGameDetailsUseCase(repository)

        val result = useCase(10)

        assertEquals(expected, result)
        assertEquals(10, repository.lastGameId)
    }

    @Test
    fun invoke_returnsError_whenRepositoryReturnsError() = runTest {
        val expected = Resource.Error(DataError.Unknown("Unknown"))
        val repository = FakeGameRepository(detailsResult = expected)
        val useCase = GetGameDetailsUseCase(repository)

        val result = useCase(5)

        assertTrue(result is Resource.Error)
        assertEquals(expected, result)
    }

    private class FakeGameRepository(
        private val detailsResult: Resource<GameDetails>
    ) : GameRepository {
        var lastGameId: Int? = null

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            genres: String?,
            ordering: String?
        ): Resource<List<Game>> = throw UnsupportedOperationException()

        override suspend fun getGameDetails(id: Int): Resource<GameDetails> {
            lastGameId = id
            return detailsResult
        }

        override suspend fun getCachedGameDetails(id: Int): GameDetails? {
            return null
        }

        override suspend fun getGenres(page: Int?, pageSize: Int?): Resource<List<Genre>> {
            throw UnsupportedOperationException()
        }
    }
}
