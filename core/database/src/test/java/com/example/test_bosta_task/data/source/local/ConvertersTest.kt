package com.example.test_bosta_task.data.source.local

import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ConvertersTest {

    private val converters = Converters()

    @Test
    fun fromGenreEntityList_toGenreEntityList_returnsSameValues() {
        val input = listOf(
            GenreEntity(id = 1, name = "Action"),
            GenreEntity(id = 2, name = "RPG")
        )

        val encoded = converters.fromGenreEntityList(input)
        val decoded = converters.toGenreEntityList(encoded)

        assertEquals(input, decoded)
    }

    @Test
    fun toGenreEntityList_returnsNull_whenInputIsNull() {
        val decoded = converters.toGenreEntityList(null)

        assertNull(decoded)
    }
}
