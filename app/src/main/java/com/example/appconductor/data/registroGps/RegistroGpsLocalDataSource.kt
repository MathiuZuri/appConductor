package com.example.appconductor.data.registroGps

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class RegistroGpsLocalDataSource @Inject constructor(
    private val dao: RegistroGpsDao
) {
    suspend fun upsert(entity: RegistroGpsEntity) = dao.upsert(entity)
    suspend fun upsertAll(list: List<RegistroGpsEntity>) = dao.upsertAll(list)
    fun observeByEjecucion(ejecucionLocalId: Long): Flow<List<RegistroGpsEntity>> =
        dao.observeByEjecucion(ejecucionLocalId)

    suspend fun lastForMicro(microId: Int) = dao.getLastForMicro(microId)
    suspend fun pendingForSync(limit: Int) = dao.pendingForSync(limit)
    suspend fun markSynced(ids: List<Long>) = dao.markSynced(ids)
    suspend fun purgeOlderThan(millis: Long) = dao.purgeOlderThan(millis)
}