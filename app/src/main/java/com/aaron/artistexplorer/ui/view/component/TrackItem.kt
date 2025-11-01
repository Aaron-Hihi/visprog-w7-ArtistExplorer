package com.aaron.artistexplorer.ui.view.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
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
fun TrackItem(
    modifier: Modifier = Modifier,
    track: Track,
    number: Int = 0
) {
    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */

    // Layout for horizontal line
    Column(
        modifier = modifier
            .fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(
            space = 8.dp,
            alignment = Alignment.CenterVertically
        )
    ) {

        // Track layout
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            // Group 1: Number and track title
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(
                    space = 16.dp,
                    alignment = Alignment.Start
                ),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // Number BG
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .background(
                            color = yellowTransparent,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .size(32.dp)
                ) {

                    // Number Text
                    Text(
                        text = number.toString(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = yellow,
                        modifier = Modifier
                            .padding(8.dp)
                    )
                }

                // Track title
                Text(
                    text = track.trackTitle,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Group 2: Length
            Box (
                modifier = Modifier
                    .requiredWidth(40.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = track.trackLength,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.End,
                )
            }
        }

        // Horizontal Line
        HorizontalDivider(
            color = lightGrey,
            thickness = 1.dp
        )
    }
}




@Preview(showBackground = true)
@Composable
fun TrackItemPreview() {
    ArtistExplorerTheme {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(darkGrey)
        ) {
            TrackItem(
                number = 1,
                track = DummyData.johnMayer.albums[0].tracks[0]
            )
        }
    }
}