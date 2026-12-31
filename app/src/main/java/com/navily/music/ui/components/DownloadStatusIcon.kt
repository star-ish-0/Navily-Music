@file:androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)

package com.navily.music.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.media3.exoplayer.offline.Download
import com.composables.icons.lucide.R
import com.navily.music.R as AppR
import com.navily.music.data.download.SongDownloadRepository
import com.navily.music.data.library.MusicSource
import com.navily.music.data.library.Song
import com.navily.music.data.streaming.ServerAddresses
import com.navily.music.data.streaming.StreamingProtocol

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
fun DownloadStatusIcon(song: Song, modifier: Modifier = Modifier) {
    if (song.source == MusicSource.Local) return
    val context = LocalContext.current
    val repository = remember { SongDownloadRepository.getInstance(context) }
    val downloads by repository.downloads.collectAsStateWithLifecycle()
    val state = downloads[song.id]?.state ?: return

    when (state) {
        Download.STATE_COMPLETED -> Icon(
            painter = painterResource(R.drawable.lucide_ic_circle_check),
            contentDescription = stringResource(AppR.string.desc_downloaded),
            tint = MaterialTheme.colorScheme.tertiary,
            modifier = modifier.size(16.dp)
        )
        Download.STATE_DOWNLOADING, Download.STATE_QUEUED, Download.STATE_RESTARTING -> CircularProgressIndicator(
            modifier = modifier.size(14.dp),
            strokeWidth = 2.dp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Download.STATE_FAILED -> Icon(
            painter = painterResource(R.drawable.lucide_ic_circle_alert),
            contentDescription = stringResource(AppR.string.desc_download_failed),
            tint = MaterialTheme.colorScheme.error,
            modifier = modifier.size(16.dp)
        )
        else -> Unit
    }
}

@androidx.annotation.OptIn(androidx.media3.common.util.UnstableApi::class)
@Composable
fun isSongUnavailable(song: Song): Boolean {
    val protocol = when (song.source) {
        MusicSource.Subsonic -> StreamingProtocol.SUBSONIC
        MusicSource.Jellyfin -> StreamingProtocol.JELLYFIN
        else -> return false
    }
    val offline by ServerAddresses.offline.collectAsStateWithLifecycle()
    if (protocol !in offline) return false
    val context = LocalContext.current
    val repository = remember { SongDownloadRepository.getInstance(context) }
    val downloads by repository.downloads.collectAsStateWithLifecycle()
    return downloads[song.id]?.state != Download.STATE_COMPLETED
}
