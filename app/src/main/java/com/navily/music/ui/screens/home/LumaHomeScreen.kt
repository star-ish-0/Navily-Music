package com.navily.music.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.composables.icons.lucide.R
import com.navily.music.data.library.Song
import com.navily.music.ui.components.LumaAlbumGridCell
import com.navily.music.ui.components.lumaCoverStyle
import com.navily.music.ui.theme.LumaDesign

/**
 * Home screen following the Luma Music design.
 * Port of Luma HomeView.swift structure:
 * - Library links (Playlists, Artists, Albums, Songs, Downloaded)
 * - Recently Added shelf (grid of album tiles)
 */
@Composable
fun LumaHomeScreen(
    songs: List<Song>,
    onNavigateToLibrary: () -> Unit,
    onNavigateToArtist: (String) -> Unit = {},
    onPlaySong: (Song) -> Unit = {},
    onPlayAlbum: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val albums = songs
        .groupBy { it.albumId }
        .map { it.value.first() }
        .sortedByDescending { it.dateAddedMs }
        .take(20)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        // Header title
        Text(
            text = "Library",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(
                start = LumaDesign.SpacingL,
                top = LumaDesign.SpacingM,
                end = LumaDesign.SpacingL
            )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = LumaDesign.SpacingL),
            verticalArrangement = Arrangement.spacedBy(LumaDesign.SpacingXl)
        ) {
            // Library links section
            LibraryLinksSection(
                onPlaylists = onNavigateToLibrary,
                onArtists = onNavigateToLibrary,
                onAlbums = onNavigateToLibrary,
                onSongs = onNavigateToLibrary,
                onDownloaded = onNavigateToLibrary
            )

            // Recently Added shelf
            if (albums.isNotEmpty()) {
                RecentlyAddedShelf(
                    albums = albums,
                    onAlbumClick = { album -> onPlayAlbum(album.albumId) }
                )
            }

            Spacer(Modifier.weight(1f))
        }
    }
}

@Composable
private fun LibraryLinksSection(
    onPlaylists: () -> Unit,
    onArtists: () -> Unit,
    onAlbums: () -> Unit,
    onSongs: () -> Unit,
    onDownloaded: () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(0.dp)) {
        LumaLibraryLink(
            title = "Playlists",
            iconRes = R.drawable.lucide_ic_list_music,
            onClick = onPlaylists
        )
        LumaDivider()
        LumaLibraryLink(
            title = "Artists",
            iconRes = R.drawable.lucide_ic_mic_vocal,
            onClick = onArtists
        )
        LumaDivider()
        LumaLibraryLink(
            title = "Albums",
            iconRes = R.drawable.lucide_ic_disc_3,
            onClick = onAlbums
        )
        LumaDivider()
        LumaLibraryLink(
            title = "Songs",
            iconRes = R.drawable.lucide_ic_music,
            onClick = onSongs
        )
        LumaDivider()
        LumaLibraryLink(
            title = "Downloaded",
            iconRes = R.drawable.lucide_ic_download,
            onClick = onDownloaded
        )
    }
}

@Composable
private fun LumaLibraryLink(
    title: String,
    iconRes: Int,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = LumaDesign.SpacingS),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.size(28.dp)
        )
        Spacer(Modifier.width(LumaDesign.SpacingM))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        Icon(
            painter = painterResource(R.drawable.lucide_ic_chevron_right),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(16.dp)
        )
    }
}

@Composable
private fun LumaDivider() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 40.dp)
            .height(0.5.dp)
            .background(LumaDesign.SeparatorDark)
    )
}

@Composable
private fun RecentlyAddedShelf(
    albums: List<Song>,
    onAlbumClick: (Song) -> Unit
) {
    val isDark = MaterialTheme.colorScheme.background.let {
        (it.red * 0.2126f + it.green * 0.7152f + it.blue * 0.0722f) < 0.5f
    }

    Column(verticalArrangement = Arrangement.spacedBy(LumaDesign.SpacingS)) {
        Text(
            text = "Recently Added",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )

        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 140.dp),
            horizontalArrangement = Arrangement.spacedBy(LumaDesign.SpacingM),
            verticalArrangement = Arrangement.spacedBy(LumaDesign.SpacingM),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(albums, key = { it.albumId }) { album ->
                LumaAlbumGridCell(
                    title = album.albumName,
                    artist = album.artist,
                    cover = {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .lumaCoverStyle(
                                        cornerRadius = LumaDesign.CornerStandard,
                                        isDark = isDark
                                    )
                                    .background(MaterialTheme.colorScheme.surfaceVariant)
                            )
                        }
                    }
                )
            }
        }
    }
}
