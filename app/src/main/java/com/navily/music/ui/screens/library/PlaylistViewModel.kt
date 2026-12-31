package com.navily.music.ui.screens.library

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.navily.music.data.library.Playlist
import com.navily.music.data.library.PlaylistCoverType
import com.navily.music.data.library.PlaylistRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PlaylistViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = PlaylistRepository(app)

    val playlists: StateFlow<List<Playlist>> =
        repository.playlists.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun create(
        name: String,
        songIds: List<String> = emptyList(),
        coverType: PlaylistCoverType = PlaylistCoverType.NONE,
        coverValue: String? = null,
        onCreated: (Playlist) -> Unit = {}
    ) {
        viewModelScope.launch { onCreated(repository.create(name, songIds, coverType, coverValue)) }
    }

    fun createSmartPlaylist(name: String, criteria: com.navily.music.data.library.SmartPlaylistCriteria, onCreated: (Playlist) -> Unit = {}) {
        viewModelScope.launch { onCreated(repository.createSmartPlaylist(name, criteria)) }
    }

    fun rename(id: String, name: String) {
        viewModelScope.launch { repository.rename(id, name) }
    }

    fun delete(id: String) {
        viewModelScope.launch { repository.delete(id) }
    }

    fun addSong(playlistId: String, songId: String) {
        viewModelScope.launch { repository.addSong(playlistId, songId) }
    }

    fun setSongs(playlistId: String, songIds: List<String>) {
        viewModelScope.launch { repository.setSongs(playlistId, songIds) }
    }

    fun addSongs(playlistId: String, songIds: List<String>) {
        viewModelScope.launch { repository.addSongs(playlistId, songIds) }
    }

    fun removeSong(playlistId: String, songId: String, copy: Int = 1) {
        viewModelScope.launch { repository.removeSong(playlistId, songId, copy) }
    }

    fun setCover(playlistId: String, type: PlaylistCoverType, value: String?) {
        viewModelScope.launch { repository.setCover(playlistId, type, value) }
    }

    fun clearCover(playlistId: String) {
        viewModelScope.launch { repository.clearCover(playlistId) }
    }
}
