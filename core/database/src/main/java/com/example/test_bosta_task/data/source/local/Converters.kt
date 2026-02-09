package com.example.test_bosta_task.data.source.local

import androidx.room.TypeConverter
import com.example.test_bosta_task.data.source.local.entity.GenreEntity
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromGenreEntityList(genres: List<GenreEntity>?): String? {
        return gson.toJson(genres)
    }

    @TypeConverter
    fun toGenreEntityList(genresString: String?): List<GenreEntity>? {
        if (genresString == null) return null
        val listType = object : TypeToken<List<GenreEntity>>() {}.type
        return gson.fromJson(genresString, listType)
    }
}
