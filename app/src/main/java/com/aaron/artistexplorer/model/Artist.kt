package com.aaron.artistexplorer.model

data class Artist (
    val id: String = "0",
    val artistName: String,
    val primaryGenre: String,
    val artistThumbUrl: String,
    val albums: List<Album>
)