package com.example.appconductor.domain.usecase.sync

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.data.sync.OutboxProcessor
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SincronizarPendientes @Inject constructor(
    private val processor: OutboxProcessor,
    private val dispatchers: DispatchersProvider
) {
    /**
     * Ejecuta una pasada de outbox y devuelve cuántos ítems se procesaron con éxito.
     */
    suspend operator fun invoke(): Int = withContext(dispatchers.io) {
        processor.processPendingOnce()
    }
}