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
    private val artistName = "john_mayer"
    private val _artistState = MutableStateFlow<UiState<Artist>>(UiState.Loading)
    val artistState: StateFlow<UiState<Artist>> = _artistState

    // Album list
    private val _albumListState = MutableStateFlow<UiState<List<Album>>>(UiState.Loading)
    val albumListState: StateFlow<UiState<List<Album>>> = _albumListState

    // Album detail
    private val _albumDetailState = MutableStateFlow<UiState<Album>>(UiState.Loading)
    val albumDetailState: StateFlow<UiState<Album>> = _albumDetailState



    /* ==============================
    ============== INIT =============
    ============================== */
    private val artistExplorerContainer = ArtistExplorerContainer()
    init {
        fetchArtist(artistName)
        fetchAlbums(artistName)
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

    // Fetch albums from an artist
    fun fetchAlbums(artistName: String) {
        viewModelScope.launch {

            // Loading
            _albumListState.value = UiState.Loading
            try {
                // Init
                val repository = artistExplorerContainer.artistExplorerServerRepository
                val albums = repository.getAlbums(artistName)

                // If album is found then show ui
                if (albums.isNotEmpty()) {
                    _albumListState.value = UiState.Success(albums)

                // If album is not found then show error
                } else {
                    _albumListState.value = UiState.Error("No albums found.")
                }
            } catch (e: Exception) {
                _albumListState.value = UiState.Error("Error fetching albums: ${e.message}")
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
                val albums = repository.getAlbums(artistName = artistName)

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
                            id = album.id,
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