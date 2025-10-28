package com.example.appconductor.di

import android.content.Context
import androidx.room.Room
import com.example.appconductor.data.AppDatabase
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionDao
import com.example.appconductor.data.registroGps.RegistroGpsDao
import com.example.appconductor.data.registroLlegada.RegistroLlegadaDao
import com.example.appconductor.data.routecache.RutaPlantillaDao
import com.example.appconductor.data.sync.SyncMetadataDao
import com.example.appconductor.data.sync.SyncOutboxDao
import com.example.appconductor.data.typeconverters.AppTypeConverters
import com.example.appconductor.data.wallet.WalletDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import kotlinx.serialization.json.Json

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        encodeDefaults = true
        explicitNulls = false
    }

    @Provides
    @Singleton
    fun provideAppDatabase(
        @ApplicationContext context: Context,
        json: Json
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "appconductor.db"
        )
            .addTypeConverter(AppTypeConverters(json))
            // .fallbackToDestructiveMigration()
            .build()
    }

    @Provides fun provideRutaEjecucionDao(db: AppDatabase): RutaEjecucionDao = db.rutaEjecucionDao()
    @Provides fun provideRegistroGpsDao(db: AppDatabase): RegistroGpsDao = db.registroGpsDao()
    @Provides fun provideRegistroLlegadaDao(db: AppDatabase): RegistroLlegadaDao = db.registroLlegadaDao()
    @Provides fun provideRutaPlantillaDao(db: AppDatabase): RutaPlantillaDao = db.rutaPlantillaDao()
    @Provides fun provideWalletDao(db: AppDatabase): WalletDao = db.walletDao()
    @Provides fun provideSyncOutboxDao(db: AppDatabase): SyncOutboxDao = db.syncOutboxDao()
    @Provides fun provideSyncMetadataDao(db: AppDatabase): SyncMetadataDao = db.syncMetadataDao()
}