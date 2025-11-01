package com.aaron.artistexplorer.ui.view.component

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.artistexplorer.data.dummy.DummyData
import com.aaron.artistexplorer.model.Track
import com.aaron.artistexplorer.ui.theme.ArtistExplorerTheme
import com.aaron.artistexplorer.ui.theme.darkGrey
import com.aaron.artistexplorer.ui.theme.lightGrey
import com.aaron.artistexplorer.ui.theme.yellow
import com.aaron.artistexplorer.ui.theme.yellowTransparent

@Composable
fun AlbumTracks(
    modifier: Modifier = Modifier,
    tracks: List<Track>
) {
    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Layout for tracks
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 16.dp,
            alignment = Alignment.CenterVertically
        )
    ) {

        // Loop all tracks
        tracks.forEachIndexed { index, track ->
            TrackItem(
                number = index + 1,
                track = track
            )
        }
    }
}




@Preview(showBackground = true)
@Composable
fun AlbumTracksPreview() {
    ArtistExplorerTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(darkGrey)
        ) {
            AlbumTracks(
                tracks = DummyData.johnMayer.albums[0].tracks
            )
        }
    }
}