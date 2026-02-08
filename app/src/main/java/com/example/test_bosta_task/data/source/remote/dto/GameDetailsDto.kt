package com.example.test_bosta_task.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class GameDetailsDto(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("released")
    val released: String? = null,
    @SerializedName("background_image")
    val backgroundImage: String? = null,
    @SerializedName("rating")
    val rating: Double? = null,
    @SerializedName("description_raw")
    val descriptionRaw: String? = null,
    @SerializedName("genres")
    val genres: List<GenreDto?>? = null,
    @SerializedName("screenshots_count")
    val screenshotsCount: Int? = null
)
