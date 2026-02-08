package com.example.test_bosta_task.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.test_bosta_task.domain.entity.Game
import com.example.test_bosta_task.domain.entity.Genre
import com.example.test_bosta_task.presentation.components.GameCard
import com.example.test_bosta_task.presentation.components.GenreChip
import com.example.test_bosta_task.presentation.components.NetworkError
import com.example.test_bosta_task.presentation.components.PageLoadingPlaceHolder
import com.example.test_bosta_task.presentation.theme.Background
import com.example.test_bosta_task.presentation.theme.Body
import com.example.test_bosta_task.presentation.theme.Test_bosta_taskTheme
import com.example.test_bosta_task.presentation.theme.Title

@Composable
fun HomeScreenComposable(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreenContent(
        genres = uiState.genres,
        games = uiState.games,
        isLoading = uiState.isLoading,
        error = uiState.error,
        selectedGenreId = uiState.selectedGenreId,
        onGenreSelected = viewModel::onGenreSelected,
        onRetry = viewModel::loadData
    )
}

@Composable
private fun HomeScreenContent(
    genres: List<Genre>,
    games: List<Game>,
    isLoading: Boolean,
    error: String?,
    selectedGenreId: Int?,
    onGenreSelected: (Int?) -> Unit,
    onRetry: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
    ) {
        when {
            isLoading -> {
                PageLoadingPlaceHolder(modifier = Modifier.fillMaxSize())
            }

            error != null || (games.isEmpty() && genres.isEmpty()) -> {
                NetworkError(
                    modifier = Modifier.fillMaxSize(),
                    onRetry = onRetry
                )
            }

            else -> {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                ) {
                    Text(
                        text = "Bosta Games",
                        style = MaterialTheme.typography.headlineLarge,
                        color = Title,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 24.dp, start = 16.dp)
                    )

                    Text(
                        text = "Categories",
                        style = MaterialTheme.typography.titleLarge,
                        color = Title,
                        modifier = Modifier.padding(top = 24.dp, start = 16.dp)
                    )

                    LazyRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 12.dp, horizontal = 4.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                    ) {
                        item {
                            GenreChip(
                                name = "All",
                                isSelected = selectedGenreId == null,
                                onClick = { onGenreSelected(null) }
                            )

                        }

                        items(genres) { genre ->
                            GenreChip(
                                name = genre.name ?: "Unknown",
                                isSelected = selectedGenreId == genre.id,
                                onClick = { onGenreSelected(genre.id) }
                            )
                        }
                    }

                    Text(
                        text = "Games",
                        style = MaterialTheme.typography.titleLarge,
                        color = Title,
                        modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp)
                    )
                }

                if (games.isEmpty()) {
                    Text(
                        text = "No games found",
                        color = Body,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(horizontal = 8.dp, vertical = 16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        items(games) { game ->
                            GameCard(
                                imageUrl = game.backgroundImage ?: "",
                                name = game.name,
                                date = game.released ?: "Unknown date",
                                rating = game.rating,
                                onClick = { }
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                        }
                    }
                }
            }
        }
    }
}

@Preview
@Composable
fun HomeScreenPreview() {
    Test_bosta_taskTheme {
        HomeScreenContent(
            genres = listOf(
                Genre(1, "Action", 100, null),
                Genre(2, "RPG", 80, null),
                Genre(3, "Adventure", 60, null),
                Genre(4, "Shooter", 45, null)
            ),
            games = listOf(
                Game(
                    id = 1,
                    name = "Grand Theft Auto V",
                    released = "2013-09-17",
                    backgroundImage = "https://media.rawg.io/media/games/20a/20aa03a10cda45239fe22d035c0ebe64.jpg",
                    rating = 4.5,
                    shortScreenshots = null,
                ),
                Game(
                    id = 2,
                    name = "The Witcher 3",
                    released = "2015-05-19",
                    backgroundImage = "https://media.rawg.io/media/games/618/618c2031a07bbff6b4f611f10b6bcdbc.jpg",
                    rating = 4.7,
                    shortScreenshots = null,
                ),
                Game(
                    id = 3,
                    name = "Red Dead Redemption 2",
                    released = "2018-10-26",
                    backgroundImage = "https://media.rawg.io/media/games/511/5118aff5091cb3efec399c808f8c35f6.jpg",
                    rating = 4.8,
                    shortScreenshots = null,
                ),
                Game(
                    id = 4,
                    name = "God of War",
                    released = "2018-04-20",
                    backgroundImage = "https://media.rawg.io/media/games/4be/4be6a6ad3365a60014f9c969653bffc7.jpg",
                    rating = 4.7,
                    shortScreenshots = null,
                )
            ),
            isLoading = false,
            error = null,
            selectedGenreId = null,
            onGenreSelected = {},
            onRetry = {}
        )
    }
}

@Preview
@Composable
fun HomeScreenErrorPreview() {
    Test_bosta_taskTheme {
        HomeScreenContent(
            genres = emptyList(),
            games = emptyList(),
            isLoading = false,
            error = "No connection",
            selectedGenreId = null,
            onGenreSelected = {},
            onRetry = {}
        )
    }
}
