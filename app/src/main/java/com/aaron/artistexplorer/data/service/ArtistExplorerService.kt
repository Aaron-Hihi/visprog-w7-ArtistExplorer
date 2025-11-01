package com.aaron.artistexplorer.data.service

import com.aaron.artistexplorer.data.dto.ResponseAlbum
import com.aaron.artistexplorer.data.dto.ResponseArtist
import com.aaron.artistexplorer.data.dto.ResponseTrack
import retrofit2.http.GET
import retrofit2.http.Query

interface ArtistExplorerService {

    // Get artist
    // Search artist by name
    @GET("search.php")
    suspend fun getArtist(
        @Query("s") artistName: String
    ): ResponseArtist

    // Get albums by artist ID
    @GET("searchalbum.php")
    suspend fun getAlbums(
        @Query("s") artistName: String
    ): ResponseAlbum

    // Get album detail by album ID
    @GET("album.php")
    suspend fun getAlbum(
        @Query("m") albumId: Int
    ): ResponseAlbum

    // Get tracks by album ID
    @GET("track.php")
    suspend fun getTracks(
        @Query("m") albumId: String
    ): ResponseTrack
}


/*
Cari artis: search.php?s={artistName}
Cari album artis: searchalbum.php?s={artistName}
Detail album: album.php?m={albumId}     // Only gets 1 album
Track album: track.php?m={albumId}
 */