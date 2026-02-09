package com.example.test_bosta_task.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class GamesResponse(
    @SerializedName("count")
    val count: Int? = null,
    @SerializedName("next")
    val next: String? = null,
    @SerializedName("previous")
    val previous: String? = null,
    @SerializedName("results")
    val results: List<GameDto?>? = null
)

data class GameDto(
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
    @SerializedName("short_screenshots")
    val shortScreenshots: List<ShortScreenshotDto?>? = null,
    @SerializedName("genres")
    val genres: List<GenreDto?>? = null
)

data class ShortScreenshotDto(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("image")
    val image: String? = null
)
