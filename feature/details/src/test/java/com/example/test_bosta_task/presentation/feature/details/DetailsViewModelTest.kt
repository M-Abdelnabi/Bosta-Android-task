package com.example.test_bosta_task.presentation.feature.details

import androidx.lifecycle.SavedStateHandle
import com.example.test_bosta_task.domain.model.DataError
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import com.example.test_bosta_task.domain.usecase.GetCachedGameDetailsUseCase
import com.example.test_bosta_task.domain.usecase.GetGameDetailsUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class DetailsViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun init_setsSuccessState_whenUseCaseReturnsSuccess() = runTest(testDispatcher) {
        val expected = GameDetails(
            id = 10,
            name = "The Witcher 3",
            released = "2015-05-19",
            backgroundImage = null,
            rating = 4.7,
            description = "RPG",
            genres = listOf(Genre(id = 2, name = "RPG", gamesCount = null, imageBackground = null))
        )
        val repository = FakeGameRepository(
            responses = mutableListOf(Resource.Success(expected))
        )

        val viewModel = DetailsViewModel(
            getGameDetailsUseCase = GetGameDetailsUseCase(repository),
            savedStateHandle = SavedStateHandle(mapOf("gameId" to 10)),
            getCachedGameDetailsUseCase = GetCachedGameDetailsUseCase(repository)
        )

        advanceUntilIdle()

        assertEquals(10, repository.requestedIds.first())
        assertEquals(DetailsScreenState.Success(expected), viewModel.uiState.value)
    }

    @Test
    fun init_setsErrorState_whenUseCaseReturnsError() = runTest(testDispatcher) {
        val repository = FakeGameRepository(
            responses = mutableListOf(Resource.Error(DataError.Network("No internet")))
        )

        val viewModel = DetailsViewModel(
            getGameDetailsUseCase = GetGameDetailsUseCase(repository),
            savedStateHandle = SavedStateHandle(mapOf("gameId" to 4)),
            getCachedGameDetailsUseCase = GetCachedGameDetailsUseCase(repository)
        )

        advanceUntilIdle()

        val state = viewModel.uiState.value
        assertTrue(state is DetailsScreenState.Error)
        assertEquals("No internet", (state as DetailsScreenState.Error).message)
    }

    @Test
    fun retry_reloadsAndUpdatesState() = runTest(testDispatcher) {
        val expected = GameDetails(
            id = 7,
            name = "Hades",
            released = "2020-09-17",
            backgroundImage = null,
            rating = 4.8,
            description = "Action",
            genres = emptyList()
        )
        val repository = FakeGameRepository(
            responses = mutableListOf(
                Resource.Error(DataError.Server(500, "Server error")),
                Resource.Success(expected)
            )
        )

        val viewModel = DetailsViewModel(
            getGameDetailsUseCase = GetGameDetailsUseCase(repository),
            savedStateHandle = SavedStateHandle(mapOf("gameId" to 7)),
            getCachedGameDetailsUseCase = GetCachedGameDetailsUseCase(repository)
        )
        advanceUntilIdle()

        viewModel.onEvent(DetailsEvent.Retry)
        advanceUntilIdle()

        assertEquals(listOf(7, 7), repository.requestedIds)
        assertEquals(DetailsScreenState.Success(expected), viewModel.uiState.value)
    }

    private class FakeGameRepository(
        private val responses: MutableList<Resource<GameDetails>>
    ) : GameRepository {
        val requestedIds = mutableListOf<Int>()

        override suspend fun getGameDetails(id: Int): Resource<GameDetails> {
            requestedIds += id
            if (responses.isEmpty()) {
                return Resource.Error(DataError.Unknown("No response configured"))
            }
            return responses.removeAt(0)
        }

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            genres: String?,
            ordering: String?
        ): Resource<List<Game>> {
            return Resource.Success(emptyList())
        }

        override suspend fun getCachedGameDetails(id: Int): GameDetails? {
            return null
        }

        override suspend fun getGenres(page: Int?, pageSize: Int?): Resource<List<Genre>> {
            return Resource.Success(emptyList())
        }
    }
}
