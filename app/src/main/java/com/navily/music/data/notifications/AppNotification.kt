package com.navily.music.data.notifications

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.drawable.Icon
import androidx.core.app.NotificationCompat
import com.navily.music.MainActivity
import com.navily.music.R
import com.navily.music.data.settings.ThemeAccent

/** The look every notification shares. Tapping it opens the app, at [action] if there is one. */
internal fun appNotification(
    context: Context,
    channel: String,
    id: Int,
    title: String,
    text: String?,
    action: String? = null,
    query: String? = null
): NotificationCompat.Builder {
    val open = Intent(context, MainActivity::class.java).setAction(action).putExtra("query", query)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP)
    return NotificationCompat.Builder(context, channel)
        .setSmallIcon(R.drawable.ic_notification_small)
        .setLargeIcon(Icon.createWithResource(context, R.drawable.ic_app_icon))
        .setColor(ThemeAccent.RECORD_RED.colorValue.toInt())
        .setContentTitle(title)
        .setContentText(text)
        .setStyle(NotificationCompat.BigTextStyle().bigText(text))
        .setContentIntent(PendingIntent.getActivity(context, id, open, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT))
        .setAutoCancel(true)
}
