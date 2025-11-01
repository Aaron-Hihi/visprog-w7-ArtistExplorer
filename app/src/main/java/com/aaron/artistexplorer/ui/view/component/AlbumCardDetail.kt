package com.aaron.artistexplorer.ui.view.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.aaron.artistexplorer.data.dummy.DummyData
import com.aaron.artistexplorer.model.Album
import com.aaron.artistexplorer.ui.theme.ArtistExplorerTheme
import com.aaron.artistexplorer.ui.theme.darkGrey2
import com.aaron.artistexplorer.ui.theme.lightGrey

@Composable
fun AlbumCardDetail(
    modifier: Modifier = Modifier,
    album: Album
) {
    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Card (
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = darkGrey2
        ),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                shape = RoundedCornerShape(12.dp),
                color = lightGrey
            )
    ) {

        // Layout
        Column (
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {

            // Album cover
            Image(
                painter = rememberAsyncImagePainter(album.albumCoverUrl),
                contentDescription = album.albumTitle,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    //.border(1.dp, Color.Red, RoundedCornerShape(12.dp))
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                contentScale = ContentScale.Crop
            )

            // Album title
            Column(
                modifier = Modifier
                    .padding(bottom = 16.dp, start = 16.dp, end = 16.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text(
                    text = album.albumTitle,
                    style = MaterialTheme.typography.titleLarge,
                    maxLines = 1
                )

                // Year released and category
                Text(
                    text = "${album.yearReleased} • ${album.category}",
                    style = MaterialTheme.typography.bodyLarge
                )

                // Description
                Text(
                    text = album.description,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}




@Preview(showBackground = true)
@Composable
fun AlbumCardDetailPreview() {
    ArtistExplorerTheme {
        AlbumCardDetail(Modifier, DummyData.johnMayer.albums[0])
    }
}