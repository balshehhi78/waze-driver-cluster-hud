package com.wazeclusterhud

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class WazeNotificationListener : NotificationListenerService() {

    companion object {
        const val WAZE_PACKAGE = "com.waze"
        var latestInstruction: String = ""
        var latestDetails: String = ""
    }

    override fun onNotificationPosted(sbn: StatusBarNotification?) {
        val notificationData = sbn ?: return
        if (notificationData.packageName != WAZE_PACKAGE) return

        val extras = notificationData.notification.extras
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString().orEmpty()
        val subText = extras.getCharSequence(Notification.EXTRA_SUB_TEXT)?.toString().orEmpty()

        if (title.isNotBlank() || text.isNotBlank()) {
            latestInstruction = title
            latestDetails = if (text.isNotBlank()) text else subText
        }
    }
}
