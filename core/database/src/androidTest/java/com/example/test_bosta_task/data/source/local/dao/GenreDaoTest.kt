package com.example.test_bosta_task.data.source.local.dao

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.test_bosta_task.data.source.local.AppDatabase
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class GenreDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var genreDao: GenreDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).allowMainThreadQueries().build()
        genreDao = database.genreDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertGenres_and_getAllGenres_returnsInsertedGenres() = runTest {
        val genres = listOf(
            GenreEntity(id = 1, name = "Action"),
            GenreEntity(id = 2, name = "RPG"),
            GenreEntity(id = 3, name = "Adventure")
        )

        genreDao.insertGenres(genres)
        val result = genreDao.getAllGenres()

        assertEquals(3, result.size)
    }

    @Test
    fun getAllGenres_returnsGenresOrderedByNameAsc() = runTest {
        val genres = listOf(
            GenreEntity(id = 1, name = "Strategy"),
            GenreEntity(id = 2, name = "Action"),
            GenreEntity(id = 3, name = "RPG")
        )

        genreDao.insertGenres(genres)
        val result = genreDao.getAllGenres()

        assertEquals("Action", result[0].name)
        assertEquals("RPG", result[1].name)
        assertEquals("Strategy", result[2].name)
    }

    @Test
    fun insertGenres_withConflict_replacesExisting() = runTest {
        val original = GenreEntity(id = 1, name = "Action")
        val updated = GenreEntity(id = 1, name = "Action-Adventure")

        genreDao.insertGenres(listOf(original))
        genreDao.insertGenres(listOf(updated))
        val result = genreDao.getAllGenres()

        assertEquals(1, result.size)
        assertEquals("Action-Adventure", result[0].name)
    }

    @Test
    fun clearAllGenres_removesAllEntries() = runTest {
        val genres = listOf(
            GenreEntity(id = 1, name = "Action"),
            GenreEntity(id = 2, name = "RPG")
        )

        genreDao.insertGenres(genres)
        genreDao.clearAllGenres()
        val result = genreDao.getAllGenres()

        assertTrue(result.isEmpty())
    }

    @Test
    fun getAllGenres_returnsEmptyList_whenDatabaseIsEmpty() = runTest {
        val result = genreDao.getAllGenres()

        assertTrue(result.isEmpty())
    }

    @Test
    fun insertGenres_withNullName() = runTest {
        val genre = GenreEntity(id = 1, name = null)

        genreDao.insertGenres(listOf(genre))
        val result = genreDao.getAllGenres()

        assertEquals(1, result.size)
        assertEquals(null, result[0].name)
    }
}
