package br.alliance.app.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import br.alliance.app.R

class ReminderWorker(appContext: Context, params: WorkerParameters) : CoroutineWorker(appContext, params) {
    override suspend fun doWork(): Result {
        val eventId = inputData.getString("eventId").orEmpty()
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.createNotificationChannel(NotificationChannel("alliance_reminder", "Lembretes ALLIANCE", NotificationManager.IMPORTANCE_DEFAULT))
        manager.notify(
            eventId.hashCode(),
            NotificationCompat.Builder(applicationContext, "alliance_reminder")
                .setSmallIcon(R.drawable.ic_notification)
                .setContentTitle("Lembrete de presença")
                .setContentText("Você ainda não visualizou/confimou o evento $eventId.")
                .build()
        )
        return Result.success()
    }
}
