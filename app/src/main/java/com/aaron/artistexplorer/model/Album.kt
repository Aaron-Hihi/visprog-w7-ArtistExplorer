package com.aaron.artistexplorer.model

data class Album (
    val id: String = "0",
    val albumTitle: String,
    val albumCoverUrl: String? = null,
    val yearReleased: Int,
    val category: String,
    val description: String,
    val tracks: List<Track>
)