package com.example.appconductor.data.registroLlegada

import javax.inject.Inject
import kotlinx.coroutines.flow.Flow

class RegistroLlegadaLocalDataSource @Inject constructor(
    private val dao: RegistroLlegadaDao
) {
    suspend fun upsert(entity: RegistroLlegadaEntity) = dao.upsert(entity)
    suspend fun upsertAll(list: List<RegistroLlegadaEntity>) = dao.upsertAll(list)
    fun observeByEjecucion(ejecucionLocalId: Long): Flow<List<RegistroLlegadaEntity>> =
        dao.observeByEjecucion(ejecucionLocalId)

    suspend fun pendingForSync(limit: Int) = dao.pendingForSync(limit)
    suspend fun markSynced(localId: Long, remoteId: Int?, gpsRemoteId: Int?) =
        dao.markSynced(localId, remoteId, gpsRemoteId)
}