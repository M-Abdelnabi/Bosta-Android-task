# Bosta Games

A modern Android application for browsing and discovering video games, built as a technical task for Bosta. The app fetches game data from the [RAWG Video Games Database API](https://rawg.io/apidocs) and presents it with a clean, dark-themed UI.

## Screenshots

<p align="center">
  <img src="screenshots/home_screen.jpeg" width="220" alt="Home Screen"/>
  <img src="screenshots/category_filter.jpeg" width="220" alt="Category Filter"/>
  <img src="screenshots/search_results.jpeg" width="220" alt="Search Results"/>
</p>

<p align="center">
  <img src="screenshots/game_details.jpeg" width="220" alt="Game Details"/>
  <img src="screenshots/search_no_results.jpeg" width="220" alt="No Results"/>
  <img src="screenshots/error_screen.jpeg" width="220" alt="Error Screen"/>
</p>

## Demo

https://drive.google.com/file/d/1Dmc4hiS9DV5bFKxznJgM1lVZK-fjJ9jO/view?usp=sharing

> Or you can find it at [screenshots/demo.mp4](screenshots/demo.mp4).

## Features

- **Browse Games** - Scroll through a paginated list of games with cover images, titles, release dates, and ratings
- **Filter by Genre** - Tap genre chips (Action, Adventure, Arcade, Board Games, etc.) to filter the game list
- **Search** - Search games by name with real-time results
- **Game Details** - View detailed information including description, rating, release date, genre, and a hero image with shared element transitions
- **Offline Support** - Games are cached locally using Room database
- **Error Handling** - User-friendly error screen with retry functionality when offline

## Architecture

The project follows **Clean Architecture** with a **multi-module** structure, using **MVVM with MVI-inspired unidirectional data flow (UDF)**.

### Why MVVM + UDF?

- **MVVM** provides lifecycle-aware ViewModels and reactive state via `StateFlow`, which integrates naturally with Jetpack Compose's `collectAsState()`.
- **MVI-inspired events** (sealed `Event` interfaces + `onEvent()` handler) enforce a single entry point for user actions, making state changes predictable and easy to trace.
- **Immutable UI state** objects updated via `copy()` eliminate an entire class of bugs caused by partial or inconsistent state updates.
- This combination gives the **testability** of MVI (every user action is an explicit, reproducible event) with the **simplicity** of MVVM (no heavy reducer boilerplate), striking a practical balance for a feature-rich yet maintainable codebase.

### Project Structure

```
app/                          # Application entry point, navigation graph
build-logic/                  # Convention plugins for consistent build config
core/
  data/                       # Repository implementations, mappers
  database/                   # Room database, DAOs, entities, local data source
  domain/                     # Use cases, repository interfaces
  model/                      # Domain models (Game, GameDetails, Genre, Resource)
  network/                    # Retrofit API service, DTOs, remote data source
  ui/                         # Shared Compose components, theme
feature/
  home/                       # Home screen (ViewModel, UI state, Compose screen)
  details/                    # Details screen (ViewModel, UI state, Compose screen)
```

## Tech Stack

| Category | Technology |
|---|---|
| **Language** | Kotlin |
| **UI** | Jetpack Compose, Material 3 |
| **Architecture** | MVVM + Clean Architecture |
| **Dependency Injection** | Hilt |
| **Networking** | Retrofit, OkHttp |
| **Local Storage** | Room Database |
| **Image Loading** | Coil |
| **Async** | Kotlin Coroutines & Flow |
| **Navigation** | Navigation Compose with shared element transitions |
| **Serialization** | Kotlinx Serialization |
| **Build System** | Gradle with convention plugins & version catalog |

## Testing

The project includes unit tests and instrumentation tests across multiple modules:

- **core/data** - Repository and mapper tests
- **core/database** - DAO instrumentation tests (GameDao, GenreDao), Converters unit tests
- **core/domain** - Use case tests (GetGames, GetGameDetails, GetGenres)
- **core/network** - Remote data source tests
- **feature/home** - HomeViewModel tests
- **feature/details** - DetailsViewModel tests

## Getting Started

### Prerequisites

- Android Studio Hedgehog or later
- JDK 17+
- Android SDK 35

### Setup

1. Clone the repository:
   ```bash
   git clone git@github.com:M-Abdelnabi/Bosta-Task.git
   ```

2. Get a free API key from [RAWG](https://rawg.io/apidocs)

3. Add your API key to `local.properties`:
   ```properties
   rawg_api_key=YOUR_API_KEY_HERE
   ```

4. Build and run the project in Android Studio
