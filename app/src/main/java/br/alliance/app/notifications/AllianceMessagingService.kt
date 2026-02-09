package br.alliance.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import br.alliance.app.R
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class AllianceMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(message: RemoteMessage) {
        val tipo = message.data["type"].orEmpty()
        val sender = message.data["sender"].orEmpty()
        val body = message.data["body"] ?: message.notification?.body.orEmpty()
        showNotification("$tipo • $sender", body)

        if (tipo == "event" || tipo == "ensaio") {
            val req = OneTimeWorkRequestBuilder<ReminderWorker>()
                .setInputData(workDataOf("eventId" to message.data["eventId"], "collection" to if (tipo == "event") "events" else "rehearsals"))
                .build()
            WorkManager.getInstance(this).enqueue(req)
        }
    }

    private fun showNotification(title: String, body: String) {
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel("alliance_channel", "Notificações ALLIANCE", NotificationManager.IMPORTANCE_HIGH)
        manager.createNotificationChannel(channel)
        val n = NotificationCompat.Builder(this, "alliance_channel")
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title)
            .setContentText(body)
            .setAutoCancel(true)
            .build()
        manager.notify(System.currentTimeMillis().toInt(), n)
    }
}
