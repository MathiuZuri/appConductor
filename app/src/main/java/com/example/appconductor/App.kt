package com.example.appconductor

import android.app.Application
import android.os.Build
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.example.appconductor.di.NotificationInitializer
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class App : Application(), Configuration.Provider {

    @Inject lateinit var workerFactory: HiltWorkerFactory
    @Inject lateinit var notificationInitializer: NotificationInitializer

    override fun onCreate() {
        super.onCreate()
        // Crear canales de notificación (tracking / sync / pagos)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            notificationInitializer.ensureChannels()
        }
    }

    override fun getWorkManagerConfiguration(): Configuration {
        return Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()
    }
}