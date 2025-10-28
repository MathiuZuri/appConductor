package com.example.appconductor.data.sync

import javax.inject.Inject
import javax.inject.Singleton

/**
 * Procesa el outbox local: obtiene lotes, intenta sincronizar,
 * marca como processed en éxito o incrementa retries en error.
 * Ahora devuelve el conteo de ítems procesados.
 */
@Singleton
class OutboxProcessor @Inject constructor(
    private val outboxDao: SyncOutboxDao
) {
    /**
     * Procesa un solo lote (hasta maxBatch). Devuelve cuántos se subieron OK.
     */
    suspend fun processPendingOnce(maxBatch: Int = 100): Int {
        val batch = outboxDao.nextBatch(maxBatch)
        if (batch.isEmpty()) return 0

        var okCount = 0
        for (item in batch) {
            val ok = try {
                // TODO: implementar push real a Neon (via JDBC/PostgREST según tu camino).
                pushToRemote(item)
            } catch (_: Throwable) {
                false
            }

            if (ok) {
                outboxDao.markProcessed(listOf(item.id))
                okCount++
            } else {
                outboxDao.incRetries(item.id)
            }
        }
        return okCount
    }

    /**
     * (Opcional) Procesa repetidamente hasta vaciar el outbox.
     * Devuelve el total de ítems procesados en todas las iteraciones.
     */
    suspend fun processAll(maxBatch: Int = 100): Int {
        var total = 0
        while (true) {
            val processed = processPendingOnce(maxBatch)
            if (processed == 0) break
            total += processed
        }
        return total
    }

    /**
     * Placeholder de envío remoto. Conecta aquí tu ConductorRemoteDataSource/JDBC.
     */
    private suspend fun pushToRemote(item: SyncOutboxEntity): Boolean {
        // item.table, item.payloadJson, item.operation, etc.
        // Implementa el envío y retorna true/false según éxito.
        return true
    }
}