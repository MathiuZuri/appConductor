package com.example.appconductor.data.registroGps

import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow

@Singleton
class RegistroGpsRepository @Inject constructor(
    private val local: RegistroGpsLocalDataSource
) {
    suspend fun insertSample(sample: RegistroGpsEntity) = local.upsert(sample)
    suspend fun insertBatch(samples: List<RegistroGpsEntity>) = local.upsertAll(samples)
    fun observeTrace(ejecucionLocalId: Long): Flow<List<RegistroGpsEntity>> =
        local.observeByEjecucion(ejecucionLocalId)

    suspend fun getPending(limit: Int) = local.pendingForSync(limit)
    suspend fun markSynced(ids: List<Long>) = local.markSynced(ids)
    suspend fun cleanup(beforeMillis: Long) = local.purgeOlderThan(beforeMillis)
}