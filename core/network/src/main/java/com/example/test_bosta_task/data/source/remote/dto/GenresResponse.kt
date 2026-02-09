package com.example.test_bosta_task.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class GenresResponse(
    @SerializedName("count")
    val count: Int? = null,
    @SerializedName("next")
    val next: String? = null,
    @SerializedName("previous")
    val previous: String? = null,
    @SerializedName("results")
    val results: List<GenreDto?>? = null
)

data class GenreDto(
    @SerializedName("id")
    val id: Int? = null,
    @SerializedName("name")
    val name: String? = null,
    @SerializedName("games_count")
    val gamesCount: Int? = null,
    @SerializedName("image_background")
    val imageBackground: String? = null
)
