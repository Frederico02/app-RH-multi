package br.com.apprh

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class AppRhApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        createNotificationChannels()
    }

    private fun createNotificationChannels() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = getSystemService(NotificationManager::class.java)

            NotificationChannel(
                CHANNEL_GENERAL,
                "Notificações gerais",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Comunicados e novidades do RH"
                manager.createNotificationChannel(this)
            }

            NotificationChannel(
                CHANNEL_URGENT,
                "Avisos urgentes",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Avisos importantes que requerem atenção imediata"
                manager.createNotificationChannel(this)
            }

            NotificationChannel(
                CHANNEL_JOBS,
                "Vagas internas",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Novas oportunidades internas"
                manager.createNotificationChannel(this)
            }
        }
    }

    companion object {
        const val CHANNEL_GENERAL = "rh_notifications"
        const val CHANNEL_URGENT = "rh_urgent"
        const val CHANNEL_JOBS = "rh_jobs"
    }
}
