package com.example.appconductor.di

import com.example.appconductor.data.ejecucionRuta.RutaEjecucionLocalDataSource
import com.example.appconductor.data.ejecucionRuta.RutaEjecucionRepository
import com.example.appconductor.data.registroGps.RegistroGpsLocalDataSource
import com.example.appconductor.data.registroGps.RegistroGpsRepository
import com.example.appconductor.data.registroLlegada.RegistroLlegadaLocalDataSource
import com.example.appconductor.data.registroLlegada.RegistroLlegadaRepository
import com.example.appconductor.data.routecache.RutaPlantillaRepository
import com.example.appconductor.data.sync.OutboxProcessor
import com.example.appconductor.data.wallet.WalletLocalDataSource
import com.example.appconductor.data.wallet.WalletRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Provides @Singleton
    fun provideRutaEjecucionRepository(
        local: RutaEjecucionLocalDataSource
    ) = RutaEjecucionRepository(local)

    @Provides @Singleton
    fun provideRegistroGpsRepository(
        local: RegistroGpsLocalDataSource
    ) = RegistroGpsRepository(local)

    @Provides @Singleton
    fun provideRegistroLlegadaRepository(
        local: RegistroLlegadaLocalDataSource
    ) = RegistroLlegadaRepository(local)

    @Provides @Singleton
    fun provideWalletRepository(
        local: WalletLocalDataSource
    ) = WalletRepository(local)

    @Provides @Singleton
    fun provideRutaPlantillaRepository(
        repo: RutaPlantillaRepository
    ) = repo

    @Provides @Singleton
    fun provideOutboxProcessor(
        processor: OutboxProcessor
    ) = processor
}