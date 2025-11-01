package com.aaron.artistexplorer.data.repository

import com.aaron.artistexplorer.data.dto.ResponseAlbum
import com.aaron.artistexplorer.data.dto.ResponseTrack
import com.aaron.artistexplorer.data.service.ArtistExplorerService
import com.aaron.artistexplorer.model.Album

import com.aaron.artistexplorer.model.Artist
import com.aaron.artistexplorer.model.Track
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ArtistExplorerRepository(
    private val service: ArtistExplorerService
) {
    suspend fun getArtist(name: String): Artist? {
        return try {
            val responseArtist = service.getArtist(name)
            val artistRaw = responseArtist.artists?.firstOrNull() ?: return null

            Artist(
                id = artistRaw.idArtist,
                artistName = artistRaw.strArtist,
                primaryGenre = artistRaw.strGenre,
                artistThumbUrl = artistRaw.strArtistThumb,
                albums = getAlbums(artistRaw.strArtist)
            )

        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    // Get albums for an artist
    suspend fun getAlbums(artistName: String): List<Album> =
        withContext(Dispatchers.IO) {
            try {
                val response: ResponseAlbum = service.getAlbums(artistName)
                response.album.map { albumRaw ->
                    Album(
                        id = albumRaw.idAlbum,
                        albumTitle = albumRaw.strAlbum ?: "",
                        albumCoverUrl = albumRaw.strAlbumThumb ?: "",
                        yearReleased = albumRaw.intYearReleased.toIntOrNull() ?: 0,
                        category = albumRaw.strGenre ?: "",
                        description = albumRaw.strDescriptionEN ?: "",
                        tracks = getTracks(albumRaw.idAlbum) ?: emptyList()
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }

    // Get tracks for an album
    suspend fun getTracks(albumId: String): List<Track> =
        withContext(Dispatchers.IO) {
            try {
                val response: ResponseTrack = service.getTracks(albumId)
                response.track.map { trackRaw ->
                    Track(
                        id = trackRaw.idTrack.toIntOrNull() ?: 0,
                        trackTitle = trackRaw.strTrack,
                        trackLength = trackRaw.intDuration
                    )
                }
            } catch (e: Exception) {
                e.printStackTrace()
                emptyList()
            }
        }
}