package com.aaron.artistexplorer.ui.view.screen

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.aaron.artistexplorer.routing.AppView
import com.aaron.artistexplorer.state.UiState
import com.aaron.artistexplorer.ui.theme.ArtistExplorerTheme
import com.aaron.artistexplorer.ui.theme.darkGrey
import com.aaron.artistexplorer.ui.view.component.AlbumCard
import com.aaron.weatherapp.viewmodel.ArtistExplorerViewModel


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: ArtistExplorerViewModel = viewModel(),
    navController: NavController = rememberNavController()
) {
    /* ==============================
    ========== VARIABLES ==========
    ============================== */
    // Mutable variables
    val artistState = viewModel.artistState.collectAsState().value
    val albumListState = viewModel.albumListState.collectAsState().value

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
    ) {
        // State change
        when (artistState) {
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
                Text(
                    text = artistState.message,
                    modifier = Modifier.align(Alignment.Center),
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.Red
                )
            }

            // Success
            is UiState.Success -> {

                // Init
                val artist = artistState.data

                // LAYOUT
                if (artist != null) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(start = 32.dp, end = 32.dp, top = 32.dp, bottom = 48.dp),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // SECTION 1: ARTIST

                        // Artist Image
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                                //.border(1.dp, Color.Red, RoundedCornerShape(16.dp))
                                .clip(RoundedCornerShape(16.dp)),
                            contentAlignment = Alignment.BottomStart
                        ) {
                            Image(
                                painter = rememberAsyncImagePainter(artist.artistThumbUrl),
                                contentDescription = artist.artistName,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .aspectRatio(1f)
                                    //.border(1.dp, Color.Red, RoundedCornerShape(16.dp))
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Crop
                            )

                            // Artist Info
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                                horizontalAlignment = Alignment.Start
                            ) {

                                // Artist Name
                                Text(
                                    text = artist.artistName,
                                    style = MaterialTheme.typography.titleLarge
                                )

                                // Primary genre
                                Text(
                                    text = artist.primaryGenre,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }


                        // SECTION 2: ALBUMS

                        // Section Title
                        Text(
                            text = "Albums",
                            style = MaterialTheme.typography.titleMedium,
                            modifier = Modifier
                                .fillMaxWidth()
                        )

                        // Variable
                        val albums = when(albumListState) {
                            is UiState.Success -> albumListState.data
                            else -> emptyList()
                        }

                        // Grid
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(2),
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.spacedBy(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(albums) { album ->
                                AlbumCard(
                                    album = album,
                                    onClick = {
                                        navController.navigate(
                                            "${AppView.AlbumDetail.name}/${album.id}"
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
                else {
                    Text(
                        text = "Artist data is not available",
                        modifier = Modifier.align(Alignment.Center),
                        color = Color.Red
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun HomeScreenPreview() {
    ArtistExplorerTheme {
        HomeScreen()
    }
}