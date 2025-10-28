package com.example.appconductor.di

import android.app.NotificationManager
import android.content.Context
import androidx.core.content.getSystemService
import com.example.appconductor.core.tracking.GpsSampler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ServiceModule {

    @Provides
    @Singleton
    fun provideNotificationManager(
        @ApplicationContext context: Context
    ): NotificationManager = context.getSystemService<NotificationManager>()!!

    // Si usas GpsSampler con @Inject constructor() quita este provide.
    @Provides
    @Singleton
    fun provideGpsSampler(): GpsSampler = GpsSampler()
}