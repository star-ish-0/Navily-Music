package com.navily.music

import android.net.Uri
import com.navily.music.data.library.MusicSource
import com.navily.music.data.library.Song
import com.navily.music.ui.screens.nowplaying.movingCoverKey
import com.navily.music.ui.screens.nowplaying.withCoverMovedTo
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test
import org.mockito.Mockito

class MovingCoverTest {
    private fun song(albumId: String, album: String, source: MusicSource) = Song(
        id = "id", title = "Song", artist = "Artist", album = album, albumId = albumId,
        durationMs = 1_000L, contentUri = Mockito.mock(Uri::class.java), source = source
    )

    @Test
    fun aMovingCoverStaysWithItsAlbumWhenAnotherServerUsesTheSameId() {
        val home = song("subsonic:5", "Home", MusicSource.Subsonic)
        val other = song("subsonic:5", "Other", MusicSource.Subsonic)
        assertNotEquals(home.movingCoverKey, other.movingCoverKey)
        assertEquals(mapOf(home.movingCoverKey to "a"), mapOf(home.movingCoverKey to "a").withCoverMovedTo(other))
        assertEquals("local:1", song("local:1", "Album", MusicSource.Local).movingCoverKey)
    }

    @Test
    fun aMovingCoverSavedEarlierIsKept() {
        val server = song("subsonic:5", "Home", MusicSource.Subsonic)
        val saved = mapOf("subsonic:5" to "a", "local:1" to "b")
        assertEquals(mapOf(server.movingCoverKey to "a", "local:1" to "b"), saved.withCoverMovedTo(server))
        assertEquals(saved, saved.withCoverMovedTo(song("local:1", "Album", MusicSource.Local)))
    }
}
