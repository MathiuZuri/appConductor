package com.example.appconductor.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionDao
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionEntity
import com.example.appconductor.data.registroGps.RegistroGpsDao
import com.example.appconductor.data.registroGps.RegistroGpsEntity
import com.example.appconductor.data.registroLlegada.RegistroLlegadaDao
import com.example.appconductor.data.registroLlegada.RegistroLlegadaEntity
import com.example.appconductor.data.routecache.RutaPlantillaDao
import com.example.appconductor.data.routecache.RutaPlantillaEntity
import com.example.appconductor.data.sync.SyncMetadataDao
import com.example.appconductor.data.sync.SyncMetadataEntity
import com.example.appconductor.data.sync.SyncOutboxDao
import com.example.appconductor.data.sync.SyncOutboxEntity
import com.example.appconductor.data.typeconverters.AppTypeConverters
import com.example.appconductor.data.wallet.WalletDao
import com.example.appconductor.data.wallet.WalletEntity
import com.example.appconductor.data.wallet.WalletTransactionEntity

@Database(
    entities = [
        RutaEjecucionEntity::class,
        RegistroGpsEntity::class,
        RegistroLlegadaEntity::class,
        RutaPlantillaEntity::class,
        WalletEntity::class,
        WalletTransactionEntity::class,
        SyncOutboxEntity::class,
        SyncMetadataEntity::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(AppTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun rutaEjecucionDao(): RutaEjecucionDao
    abstract fun registroGpsDao(): RegistroGpsDao
    abstract fun registroLlegadaDao(): RegistroLlegadaDao
    abstract fun rutaPlantillaDao(): RutaPlantillaDao
    abstract fun walletDao(): WalletDao
    abstract fun syncOutboxDao(): SyncOutboxDao
    abstract fun syncMetadataDao(): SyncMetadataDao
}