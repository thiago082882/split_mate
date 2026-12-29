package com.splitmate.core.notifications

import android.net.Uri
import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.annotation.RequiresPermission
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.splitmate.MainActivity
import com.splitmate.R
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context
) {

    companion object {
        const val CHANNEL_ID      = "splitmate_v2"
    }

    fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val channel = NotificationChannel(
            CHANNEL_ID,
            context.getString(R.string.notif_channel_name),
            NotificationManager.IMPORTANCE_HIGH
        ).apply {
            description    = context.getString(R.string.notif_channel_description)
            enableVibration(true)
            vibrationPattern = longArrayOf(0, 150, 80, 150)
            enableLights(true)
            lightColor = 0xFF14B8A6.toInt()
        }
        context.getSystemService(NotificationManager::class.java)
            ?.createNotificationChannel(channel)
    }

    @RequiresPermission(Manifest.permission.POST_NOTIFICATIONS)
    fun dispatch(
        emoji: String,
        title: String,
        expandedMsg: String,
        tapUri: String,
        actionLabel: String,
        actionUri: String
    ) {
        if (!hasPermission()) return
        // Estável entre reinícios do processo, para um aviso novo não sobrescrever o de outra despesa.
        val id         = tapUri.hashCode()
        val tapIntent  = pendingIntentFor(tapUri, id)
        val actIntent  = pendingIntentFor(actionUri, id)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setColor(0xFF14B8A6.toInt())
            .setColorized(true)
            .setContentTitle("$emoji $title")
            .setContentText(expandedMsg.lineSequence().firstOrNull() ?: expandedMsg)
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .setBigContentTitle("$emoji $title")
                    .bigText(expandedMsg)
                    .setSummaryText(context.getString(R.string.app_name))
            )
            .setContentIntent(tapIntent)
            .addAction(android.R.drawable.ic_menu_send, actionLabel, actIntent)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(context).notify(id, notification)
    }

    private fun hasPermission(): Boolean =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context, Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else true

    private fun pendingIntentFor(uri: String, requestCode: Int): PendingIntent {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(uri), context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                Intent.FLAG_ACTIVITY_CLEAR_TOP or
                Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        return PendingIntent.getActivity(
            context, requestCode, intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }
}
