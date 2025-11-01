package com.aaron.artistexplorer.ui.view.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.aaron.artistexplorer.ui.theme.ArtistExplorerTheme
import com.aaron.artistexplorer.ui.theme.darkGrey2

@Composable
fun TopBar(modifier: Modifier = Modifier,
           title: String
) {
    /* ==============================
    ========== UI LAYOUT ==========
    ============================== */
    Box (
        modifier = modifier
            .fillMaxWidth()
            .background(
                color = darkGrey2,
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineLarge,
            modifier = Modifier
                .padding(bottom = 32.dp, top = 48.dp)
        )
    }
}




@Preview(showBackground = true)
@Composable
fun TopBarPreview() {
    ArtistExplorerTheme() {
        TopBar(Modifier, "John Mayer")
    }
}