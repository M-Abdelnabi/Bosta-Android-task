package com.example.test_bosta_task.presentation.feature.home

import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.GameDetails
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.domain.model.Resource
import com.example.test_bosta_task.domain.repository.GameRepository
import com.example.test_bosta_task.domain.usecase.GetGamesUseCase
import com.example.test_bosta_task.domain.usecase.GetGenresUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModelTest {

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
    fun init_loadsFirstPageWithoutSearch() = runTest(testDispatcher) {
        val repository = FakeGameRepository()

        HomeViewModel(
            getGamesUseCase = GetGamesUseCase(repository),
            getGenresUseCase = GetGenresUseCase(repository)
        )

        advanceUntilIdle()

        val request = repository.gameRequests.first()
        assertEquals(1, request.page)
        assertNull(request.search)
        assertNull(request.genres)
    }

    @Test
    fun searchQueryChanged_requestsBackendWithSearchQuery() = runTest(testDispatcher) {
        val repository = FakeGameRepository()
        val viewModel = HomeViewModel(
            getGamesUseCase = GetGamesUseCase(repository),
            getGenresUseCase = GetGenresUseCase(repository)
        )
        advanceUntilIdle()
        repository.gameRequests.clear()

        viewModel.onEvent(HomeEvent.SearchQueryChanged("zelda"))
        advanceUntilIdle()

        val request = repository.gameRequests.first()
        assertEquals(1, request.page)
        assertEquals("zelda", request.search)
    }

    @Test
    fun loadNextPage_keepsActiveSearchQuery() = runTest(testDispatcher) {
        val repository = FakeGameRepository()
        val viewModel = HomeViewModel(
            getGamesUseCase = GetGamesUseCase(repository),
            getGenresUseCase = GetGenresUseCase(repository)
        )
        advanceUntilIdle()

        viewModel.onEvent(HomeEvent.SearchQueryChanged("mario"))
        advanceUntilIdle()
        val requestsBeforeNextPage = repository.gameRequests.size

        viewModel.onEvent(HomeEvent.LoadNextPage)
        advanceUntilIdle()

        val request = repository.gameRequests.last()
        assertEquals(requestsBeforeNextPage + 1, repository.gameRequests.size)
        assertEquals(2, request.page)
        assertEquals("mario", request.search)
    }

    @Test
    fun selectGenre_requestsBackendWithGenresParam() = runTest(testDispatcher) {
        val repository = FakeGameRepository()
        val viewModel = HomeViewModel(
            getGamesUseCase = GetGamesUseCase(repository),
            getGenresUseCase = GetGenresUseCase(repository)
        )
        advanceUntilIdle()
        repository.gameRequests.clear()

        viewModel.onEvent(HomeEvent.SelectGenre(4))
        advanceUntilIdle()

        val request = repository.gameRequests.first()
        assertEquals(1, request.page)
        assertEquals("4", request.genres)
    }

    private data class GameRequest(
        val page: Int?,
        val pageSize: Int?,
        val search: String?,
        val genres: String?,
        val ordering: String?
    )

    private class FakeGameRepository : GameRepository {
        val gameRequests = mutableListOf<GameRequest>()

        override suspend fun getGames(
            page: Int?,
            pageSize: Int?,
            search: String?,
            genres: String?,
            ordering: String?
        ): Resource<List<Game>> {
            gameRequests += GameRequest(page, pageSize, search, genres, ordering)
            val size = if (page == 1) 20 else 5
            val data = (1..size).map {
                Game(
                    id = (page ?: 1) * 100 + it,
                    name = "Game $it",
                    released = null,
                    backgroundImage = null,
                    rating = null,
                    shortScreenshots = null,
                    genreIds = listOf(4)
                )
            }
            return Resource.Success(data)
        }

        override suspend fun getGameDetails(id: Int): Resource<GameDetails> {
            return Resource.Success(
                GameDetails(
                    id = id,
                    name = "Details",
                    released = null,
                    backgroundImage = null,
                    rating = null,
                    description = null,
                    genres = emptyList()
                )
            )
        }

        override suspend fun getGenres(page: Int?, pageSize: Int?): Resource<List<Genre>> {
            return Resource.Success(listOf(Genre(id = 4, name = "Action", gamesCount = null, imageBackground = null)))
        }
    }
}
