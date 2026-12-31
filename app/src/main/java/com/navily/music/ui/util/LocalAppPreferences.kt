package com.navily.music.ui.util

import androidx.compose.runtime.compositionLocalOf
import com.navily.music.data.settings.AppPreferences

val LocalAppPreferences = compositionLocalOf { AppPreferences() }
