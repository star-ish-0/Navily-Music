package com.navily.music.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.navily.music.ui.theme.LumaDesign

/**
 * An album in an adaptive grid (Albums, Recently Added, Search discovery).
 * Port of Luma AlbumGridCell.swift.
 *
 * Cover fills the column width (square), with title and artist caption below.
 */
@Composable
fun LumaAlbumGridCell(
    title: String,
    artist: String? = null,
    cover: @Composable () -> Unit,
    modifier: Modifier = Modifier,
    titleColor: Color = Color.White,
    subtitleColor: Color = Color.White.copy(alpha = 0.6f),
    onClick: () -> Unit = {}
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(LumaDesign.SpacingS)
    ) {
        cover()

        Column(
            verticalArrangement = Arrangement.spacedBy(2.dp),
            modifier = Modifier.padding(horizontal = 2.dp)
        ) {
            Text(
                text = title,
                fontSize = LumaDesign.TextCellTitle,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = titleColor
            )
            if (artist != null) {
                Text(
                    text = artist,
                    fontSize = LumaDesign.TextCaption,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = subtitleColor
                )
            }
        }
    }
}
