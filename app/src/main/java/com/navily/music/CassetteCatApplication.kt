package com.navily.music

import com.navily.music.data.library.PlaylistRepository
import com.navily.music.data.ResetSettings
import android.app.Application
import com.navily.music.data.device.listDesktopInOutputSwitcher
import com.navily.music.data.diagnostics.CrashLogRepository
import com.navily.music.data.settings.ServiceSettingsRepository
import com.navily.music.data.streaming.CertificatePinRepository
import com.navily.music.data.streaming.blackoutActive
import com.navily.music.data.streaming.pinnedHostnameVerifier
import com.navily.music.data.streaming.tofuSslSocketFactory
import com.navily.music.data.streaming.ServerAddresses
import com.navily.music.data.settings.AppPreferencesRepository
import com.navily.music.data.streaming.StreamQuality
import javax.net.ssl.HttpsURLConnection
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import com.navily.music.data.stats.scheduleListeningNotifications
import com.navily.music.data.streaming.RemoteAlbumArtLoader
import com.navily.music.data.device.giveThisInstallItsId
import com.navily.music.data.streaming.subsonic.SubsonicApiClient

class CassetteCatApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Must run before any settings file is read.
        ResetSettings.file = java.io.File(noBackupFilesDir, "reset_settings")
        SubsonicApiClient.nameThisInstall(this)
        giveThisInstallItsId(this)
        CrashLogRepository(this).install()
        HttpsURLConnection.setDefaultSSLSocketFactory(tofuSslSocketFactory)
        HttpsURLConnection.setDefaultHostnameVerifier(pinnedHostnameVerifier)
        runBlocking { CertificatePinRepository(this@CassetteCatApplication).loadIntoMemory() }
        // Read before any request is made.
        val blackout = ServiceSettingsRepository(this).settings.map { it.offlineBlackoutMode }
        blackoutActive = runBlocking { blackout.first() }
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            blackout.collect {
                blackoutActive = it
                ServerAddresses.checkAgain()
            }
        }
        listDesktopInOutputSwitcher(this)
        scheduleListeningNotifications(this)
        ServerAddresses.start(this)
        RemoteAlbumArtLoader.diskDir = java.io.File(cacheDir, "server_covers")
        CoroutineScope(Dispatchers.IO).launch { RemoteAlbumArtLoader.trimSaved() }
        CoroutineScope(SupervisorJob() + Dispatchers.IO).launch { runCatching { PlaylistRepository(this@CassetteCatApplication).deleteUnusedCovers() } }
        CoroutineScope(SupervisorJob() + Dispatchers.Default).launch {
            AppPreferencesRepository(this@CassetteCatApplication).preferences.collect {
                StreamQuality.wifiKbps = it.streamQualityWifiKbps
                StreamQuality.mobileKbps = it.streamQualityMobileKbps
            }
        }
    }

    @Suppress("DEPRECATION")
    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        com.navily.music.ui.components.trimAlbumArtCaches(this, level)
        com.navily.music.ui.components.trimArtistImageCaches(level)
        com.navily.music.ui.components.trimPlaylistCovers(level)
        com.navily.music.data.library.CoverArtArchiveClient.getInstance().trim(level)
    }

    @Suppress("DEPRECATION")
    override fun onLowMemory() {
        super.onLowMemory()
        com.navily.music.ui.components.trimAlbumArtCaches(this, android.content.ComponentCallbacks2.TRIM_MEMORY_COMPLETE)
        com.navily.music.ui.components.trimArtistImageCaches(android.content.ComponentCallbacks2.TRIM_MEMORY_COMPLETE)
    }
}
