package com.navily.music.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.Lucide
import com.composables.icons.lucide.MoreHorizontal
import com.navily.music.ui.theme.LumaDesign

/**
 * Standard track cell for album and playlist detail screens.
 * Port of Luma SongRow.swift (simplified).
 *
 * Shows: track number or cover thumbnail, title, artist subtitle, duration, more menu.
 */
@Composable
fun LumaSongRow(
    title: String,
    artist: String? = null,
    duration: String? = null,
    trackNumber: Int? = null,
    isFavorite: Boolean = false,
    isCurrentTrack: Boolean = false,
    showCoverArt: Boolean = false,
    cover: (@Composable () -> Unit)? = null,
    titleColor: Color = Color.White,
    secondaryColor: Color = Color.White.copy(alpha = 0.6f),
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onMoreClick: () -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = LumaDesign.SpacingS),
        horizontalArrangement = Arrangement.spacedBy(LumaDesign.SpacingS),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Leading: track number, favorite star, or cover thumbnail
        if (showCoverArt && cover != null) {
            cover()
        } else {
            androidx.compose.foundation.layout.Box(
                modifier = Modifier.width(28.dp),
                contentAlignment = Alignment.Center
            ) {
                if (isFavorite) {
                    Icon(
                        imageVector = Lucide.Star,
                        contentDescription = "Favorite",
                        tint = secondaryColor,
                        modifier = Modifier.size(14.dp)
                    )
                } else if (trackNumber != null) {
                    Text(
                        text = trackNumber.toString(),
                        fontSize = LumaDesign.TextCaption,
                        color = secondaryColor
                    )
                }
            }
        }

        // Title and subtitle
        androidx.compose.foundation.layout.Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = title,
                fontSize = LumaDesign.TextCellTitle,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                color = if (isCurrentTrack) LumaDesign.Accent else titleColor
            )
            if (artist != null) {
                Text(
                    text = artist,
                    fontSize = LumaDesign.TextCaption,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = secondaryColor
                )
            }
        }

        // Duration
        if (duration != null) {
            Text(
                text = duration,
                fontSize = LumaDesign.TextCaption,
                color = secondaryColor
            )
        }

        // More menu
        androidx.compose.material3.IconButton(onClick = onMoreClick) {
            Icon(
                imageVector = Lucide.MoreHorizontal,
                contentDescription = "More",
                tint = titleColor
            )
        }
    }
}
