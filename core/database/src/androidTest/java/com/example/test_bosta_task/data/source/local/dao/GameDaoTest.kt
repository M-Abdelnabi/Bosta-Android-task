package com.example.test_bosta_task.data.source.local.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.test_bosta_task.data.source.local.AppDatabase
import com.example.test_bosta_task.data.source.local.entity.GameEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GameDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var gameDao: GameDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()
        gameDao = database.gameDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertGames_and_getAllGames_returnsInsertedGames() = runTest {
        val games = listOf(
            GameEntity(id = 1, name = "Zelda", backgroundImage = "img1.png", rating = 4.5, genreIds = "1,2", released = "2023-01-01"),
            GameEntity(id = 2, name = "Mario", backgroundImage = "img2.png", rating = 4.0, genreIds = "1", released = "2023-02-01")
        )

        gameDao.insertGames(games)
        val result = gameDao.getAllGames()

        assertEquals(2, result.size)
    }

    @Test
    fun getAllGames_returnsGamesOrderedByNameAsc() = runTest {
        val games = listOf(
            GameEntity(id = 1, name = "Zelda", backgroundImage = null, rating = null, genreIds = null, released = null),
            GameEntity(id = 2, name = "Mario", backgroundImage = null, rating = null, genreIds = null, released = null),
            GameEntity(id = 3, name = "Astro Bot", backgroundImage = null, rating = null, genreIds = null, released = null)
        )

        gameDao.insertGames(games)
        val result = gameDao.getAllGames()

        assertEquals("Astro Bot", result[0].name)
        assertEquals("Mario", result[1].name)
        assertEquals("Zelda", result[2].name)
    }

    @Test
    fun insertGames_withConflict_replacesExisting() = runTest {
        val original = GameEntity(id = 1, name = "Zelda", backgroundImage = null, rating = 4.0, genreIds = null, released = null)
        val updated = GameEntity(id = 1, name = "Zelda Updated", backgroundImage = "new.png", rating = 5.0, genreIds = "1", released = "2024-01-01")

        gameDao.insertGames(listOf(original))
        gameDao.insertGames(listOf(updated))
        val result = gameDao.getAllGames()

        assertEquals(1, result.size)
        assertEquals("Zelda Updated", result[0].name)
        assertEquals(5.0, result[0].rating)
        assertEquals("new.png", result[0].backgroundImage)
    }

    @Test
    fun getGamesByGenre_returnsMatchingGames() = runTest {
        val games = listOf(
            GameEntity(id = 1, name = "Game A", backgroundImage = null, rating = null, genreIds = "1,2,3", released = null),
            GameEntity(id = 2, name = "Game B", backgroundImage = null, rating = null, genreIds = "2,4", released = null),
            GameEntity(id = 3, name = "Game C", backgroundImage = null, rating = null, genreIds = "5,6", released = null)
        )

        gameDao.insertGames(games)
        val result = gameDao.getGamesByGenre("2")

        assertEquals(2, result.size)
        assertTrue(result.any { it.name == "Game A" })
        assertTrue(result.any { it.name == "Game B" })
    }

    @Test
    fun getGamesByGenre_returnsEmpty_whenNoMatch() = runTest {
        val games = listOf(
            GameEntity(id = 1, name = "Game A", backgroundImage = null, rating = null, genreIds = "1,2", released = null)
        )

        gameDao.insertGames(games)
        val result = gameDao.getGamesByGenre("99")

        assertTrue(result.isEmpty())
    }

    @Test
    fun clearAllGames_removesAllEntries() = runTest {
        val games = listOf(
            GameEntity(id = 1, name = "Game A", backgroundImage = null, rating = null, genreIds = null, released = null),
            GameEntity(id = 2, name = "Game B", backgroundImage = null, rating = null, genreIds = null, released = null)
        )

        gameDao.insertGames(games)
        gameDao.clearAllGames()
        val result = gameDao.getAllGames()

        assertTrue(result.isEmpty())
    }

    @Test
    fun getAllGames_returnsEmptyList_whenDatabaseIsEmpty() = runTest {
        val result = gameDao.getAllGames()

        assertTrue(result.isEmpty())
    }

    @Test
    fun insertGames_withNullableFields() = runTest {
        val game = GameEntity(id = 1, name = "Test", backgroundImage = null, rating = null, genreIds = null, released = null)

        gameDao.insertGames(listOf(game))
        val result = gameDao.getAllGames()

        assertEquals(1, result.size)
        assertEquals(null, result[0].backgroundImage)
        assertEquals(null, result[0].rating)
        assertEquals(null, result[0].genreIds)
        assertEquals(null, result[0].released)
    }
}
