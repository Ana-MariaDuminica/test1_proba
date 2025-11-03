package ro.pub.cs.systems.eim.lab03.practicalprobatest

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat

class PracticalProbaTest01Service : Service() {

    private var processingThread: ProcessingThread? = null

    override fun onCreate() {
        super.onCreate()
        // Foreground service "minimal" ca în rezolvare
        val channelId = "pt01_channel"
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                channelId,
                "PracticalTest01 Channel",
                NotificationManager.IMPORTANCE_LOW
            )
            val nm = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            nm.createNotificationChannel(channel)
        }

        val notification: Notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.stat_notify_sync) // orice icon valid
            .setContentTitle("PracticalTest01Service")
            .setContentText("Running…")
            .build()

        startForeground(1, notification)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Folosește cheile tale din Constants (INPUT1/INPUT2)
        val first = intent?.getIntExtra(Constants.INPUT1, 0) ?: 0
        val second = intent?.getIntExtra(Constants.INPUT2, 0) ?: 0

        // Oprește thread-ul vechi (dacă există) și pornește unul nou (ca în Java)
        processingThread?.stopThread()
        processingThread = ProcessingThread(this, first, second).also { it.start() }

        return START_REDELIVER_INTENT
    }

    override fun onDestroy() {
        processingThread?.stopThread()
        processingThread = null
        super.onDestroy()
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
