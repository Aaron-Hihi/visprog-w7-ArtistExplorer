package com.aaron.artistexplorer.ui.view.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.aaron.artistexplorer.state.UiState
import com.aaron.artistexplorer.ui.theme.darkGrey
import com.aaron.artistexplorer.ui.view.component.AlbumCard
import com.aaron.artistexplorer.ui.view.component.AlbumTracks
import com.aaron.weatherapp.viewmodel.ArtistExplorerViewModel

@Composable
fun AlbumDetailScreen(
    modifier: Modifier = Modifier,
    albumId: Int?,
    viewModel: ArtistExplorerViewModel = viewModel()
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // State
    val albumState by viewModel.albumDetailState.collectAsState()

    LaunchedEffect (albumId) {
        viewModel.fetchAlbumDetail(albumId)
    }

    // Scrollable
    val scrollState = rememberScrollState()

    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // BACKGROUND
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                color = darkGrey
            )
            .verticalScroll(scrollState)
    ) {

        // LAYOUT
        when (albumState) {
            // Loading state
            is UiState.Loading -> {
                Text(
                    text = "Loading...",
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White
                )
            }

            // Error state
            is UiState.Error -> {
                val error = albumState as UiState.Error

                Text(
                    text = error.message,
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Red
                )
            }

            // Success
            is UiState.Success -> {

                val album = (albumState as UiState.Success).data

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 48.dp),
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    // Card album description
                    AlbumCard(
                        album = album,
                        modifier = Modifier
                            .fillMaxWidth()
                    )

                    // Tracks headline
                    Text(
                        text = "Tracks",
                        style = MaterialTheme.typography.headlineSmall,
                        color = Color.Yellow,
                        textAlign = TextAlign.Start,
                        modifier = Modifier.fillMaxWidth()
                    )

                    // Track List
                    AlbumTracks(tracks = album.tracks)
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AlbumDetailScreenPreview() {
//    ArtistExplorerTheme {
//        AlbumDetailScreen(album = DummyData.johnMayer.albums[0])
//    }
}
