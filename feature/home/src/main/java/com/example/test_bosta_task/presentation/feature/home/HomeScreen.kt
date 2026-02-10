package com.example.test_bosta_task.presentation.feature.home

import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.test_bosta_task.core.ui.R
import com.example.test_bosta_task.domain.model.Game
import com.example.test_bosta_task.domain.model.Genre
import com.example.test_bosta_task.presentation.components.GameCard
import com.example.test_bosta_task.presentation.components.GenreChip
import com.example.test_bosta_task.presentation.components.NetworkError
import com.example.test_bosta_task.presentation.components.PageLoadingPlaceHolder
import com.example.test_bosta_task.presentation.components.PaginationEffect
import com.example.test_bosta_task.presentation.theme.Background
import com.example.test_bosta_task.presentation.theme.Body
import com.example.test_bosta_task.presentation.theme.Primary
import com.example.test_bosta_task.presentation.theme.Test_bosta_taskTheme
import com.example.test_bosta_task.presentation.theme.Title

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    onGameClick: (Int) -> Unit = {},
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    HomeScreenContent(
        modifier = modifier,
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onGameClick = onGameClick,
        sharedTransitionScope = sharedTransitionScope,
        animatedVisibilityScope = animatedVisibilityScope
    )
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun HomeScreenContent(
    modifier: Modifier = Modifier,
    uiState: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    onGameClick: (Int) -> Unit = {},
    sharedTransitionScope: SharedTransitionScope? = null,
    animatedVisibilityScope: AnimatedVisibilityScope? = null,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Background)
    ) {
        when (uiState.screenState) {
            is ScreenState.Loading -> {
                PageLoadingPlaceHolder(modifier = Modifier.fillMaxSize())
            }

            is ScreenState.Error -> {
                NetworkError(
                    modifier = Modifier.fillMaxSize(),
                    onRetry = { onEvent(HomeEvent.Retry) }
                )
            }

            is ScreenState.Success -> {
                val listState = rememberLazyListState()
                PaginationEffect(
                    listState = listState,
                    onLoadMore = { onEvent(HomeEvent.LoadNextPage) }
                )

                LazyColumn(
                    state = listState,
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    item {
                        Text(
                            text = stringResource(R.string.home_title),
                            style = MaterialTheme.typography.headlineLarge,
                            color = Title,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 40.dp, start = 8.dp)
                        )
                    }

                    item {
                        OutlinedTextField(
                            value = uiState.searchQuery,
                            onValueChange = { onEvent(HomeEvent.SearchQueryChanged(it)) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp, vertical = 12.dp),
                            placeholder = { Text(stringResource(R.string.search_placeholder)) },
                            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                            trailingIcon = {
                                if (uiState.searchQuery.isNotEmpty()) {
                                    IconButton(onClick = { onEvent(HomeEvent.SearchQueryChanged("")) }) {
                                        Icon(
                                            Icons.Default.Clear,
                                            contentDescription = stringResource(R.string.search_clear)
                                        )
                                    }
                                }
                            },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            colors =  OutlinedTextFieldDefaults.colors(
                                focusedTextColor = Body,
                                unfocusedTextColor = Body,

                                focusedBorderColor = Primary,
                                unfocusedBorderColor = Body.copy(alpha = 0.1f),

                                focusedContainerColor = Background,
                                unfocusedContainerColor = Background,

                            )
                        )

                    }

                    item {
                        Text(
                            text = stringResource(R.string.categories_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = Title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 24.dp, start = 8.dp)
                        )
                    }

                    item {
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp),
                            horizontalArrangement = Arrangement.spacedBy(4.dp),
                        ) {
                            item {
                                GenreChip(
                                    name = stringResource(R.string.genre_all),
                                    isSelected = uiState.selectedGenreId == null,
                                    onClick = { onEvent(HomeEvent.SelectGenre(null)) }
                                )
                            }

                            items(uiState.genres) { genre ->
                                GenreChip(
                                    name = genre.name ?: stringResource(R.string.genre_unknown),
                                    isSelected = uiState.selectedGenreId == genre.id,
                                    onClick = { onEvent(HomeEvent.SelectGenre(genre.id)) }
                                )
                            }
                        }
                    }

                    item {
                        Text(
                            text = stringResource(R.string.games_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = Title,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 12.dp, horizontal = 8.dp)
                        )
                    }

                    if (uiState.games.isEmpty() && !uiState.isLoadingMore) {
                        item {
                            Text(
                                text = stringResource(uiState.emptyMessageRes),
                                color = Body,
                                modifier = Modifier.padding(16.dp)
                            )
                        }
                    }

                    items(
                        items = uiState.games,
                        key = { it.id }
                    ) { game ->
                        val imageModifier = if (
                            sharedTransitionScope != null &&
                            animatedVisibilityScope != null
                        ) {
                            with(sharedTransitionScope) {
                                Modifier.sharedElement(
                                    sharedContentState = rememberSharedContentState(
                                        key = "game-image-${game.id}"
                                    ),
                                    animatedVisibilityScope = animatedVisibilityScope
                                )
                            }
                        } else {
                            Modifier
                        }

                        GameCard(
                            imageUrl = game.backgroundImage ?: "",
                            name = game.name,
                            date = game.released ?: stringResource(R.string.unknown_date),
                            rating = game.rating,
                            imageModifier = imageModifier,
                            onClick = { onGameClick(game.id) }
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                    }

                    if (uiState.isLoadingMore) {
                        item {
                            CircularProgressIndicator(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                                    .wrapContentWidth(Alignment.CenterHorizontally)
                            )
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
            uiState = HomeUiState(
                screenState = ScreenState.Success,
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
                ),
            ),
            onEvent = {}
        )
    }
}

@Preview
@Composable
fun HomeScreenErrorPreview() {
    Test_bosta_taskTheme {
        HomeScreenContent(
            uiState = HomeUiState(
                screenState = ScreenState.Error("No connection"),
            ),
            onEvent = {}
        )
    }
}
