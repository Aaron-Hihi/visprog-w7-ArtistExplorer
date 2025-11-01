package com.aaron.weatherapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aaron.artistexplorer.data.container.ArtistExplorerContainer
import com.aaron.artistexplorer.model.Album
import com.aaron.artistexplorer.model.Artist
import com.aaron.artistexplorer.model.Track
import com.aaron.artistexplorer.state.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ArtistExplorerViewModel: ViewModel() {
    /* ==============================
    ========= GETTER SETTER =========
    ============================== */
    // Artist
    private val _artistState = MutableStateFlow<UiState<Artist>>(UiState.Loading)
    val artistState: StateFlow<UiState<Artist>> = _artistState

    // Album
    private val _albumDetailState = MutableStateFlow<UiState<Album>>(UiState.Loading)
    val albumDetailState: StateFlow<UiState<Album>> = _albumDetailState



    /* ==============================
    ============== INIT =============
    ============================== */
    private val artistExplorerContainer = ArtistExplorerContainer()
    init {
        fetchArtist("john_mayer")
    }


    /* ==============================
    =========== FUNCTIONS ===========
    ============================== */

    // Take artist (currently only john mayer)
    fun fetchArtist(name: String) {
        viewModelScope.launch {
            // Loading
            _artistState.value = UiState.Loading
            try {
                // Init
                val repository = artistExplorerContainer.artistExplorerServerRepository
                val artist = repository.getArtist(name)

                // If artist found then show ui
                if (artist != null) {
                    _artistState.value = UiState.Success(artist)

                // Else show error
                } else {
                    _artistState.value = UiState.Error("Artist not found.")
                }
            } catch (e: Exception) {
                _artistState.value = UiState.Error("Error fetching artist: ${e.message}")
            }
        }
    }

    fun fetchAlbumDetail(albumId: Int?) {
        viewModelScope.launch {
            // Loading
            _albumDetailState.value = UiState.Loading
            try {
                // Init
                val repository = artistExplorerContainer.artistExplorerServerRepository
                val albums = repository.getAlbums(albumId)

                // If album is found then show ui
                if (albums.isNotEmpty()) {
                    val album = albums.first()

                    // Get all tracks
                    val tracks = repository.getTracks(album.id).mapIndexed { index, it ->
                        Track(
                            id = 0,
                            trackTitle = it.trackTitle,
                            trackLength = it.trackLength
                        )
                    }

                    _albumDetailState.value = UiState.Success(
                        Album(
                            id = 0,
                            albumTitle = album.albumTitle,
                            albumCoverUrl = album.albumCoverUrl,
                            yearReleased = album.yearReleased,
                            category = album.category,
                            description = album.description,
                            tracks = tracks
                        )
                    )
                } else {
                    _albumDetailState.value = UiState.Error("Album not found.")
                }
            } catch (e: Exception) {
                _albumDetailState.value = UiState.Error("Error fetching album: ${e.message}")
            }
        }
    }
}