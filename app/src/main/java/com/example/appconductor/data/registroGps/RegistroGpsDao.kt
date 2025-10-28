package com.example.appconductor.data.registroGps

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RegistroGpsDao {

    @Upsert
    suspend fun upsert(entity: RegistroGpsEntity): Long

    @Upsert
    suspend fun upsertAll(list: List<RegistroGpsEntity>): List<Long>

    @Query("""
        SELECT * FROM registro_gps_local
        WHERE ejecucionLocalId = :ejecucionLocalId
        ORDER BY timestampMillis ASC
    """)
    fun observeByEjecucion(ejecucionLocalId: Long): Flow<List<RegistroGpsEntity>>

    @Query("""
        SELECT * FROM registro_gps_local
        WHERE microBusRemoteId = :microId
        ORDER BY timestampMillis DESC
        LIMIT 1
    """)
    suspend fun getLastForMicro(microId: Int): RegistroGpsEntity?

    @Query("""
        SELECT * FROM registro_gps_local
        WHERE synced = 0
        ORDER BY timestampMillis ASC
        LIMIT :limit
    """)
    suspend fun pendingForSync(limit: Int): List<RegistroGpsEntity>

    @Query("""
        UPDATE registro_gps_local
        SET synced = 1, updatedAtMillis = :nowMillis
        WHERE localId IN (:ids)
    """)
    suspend fun markSynced(ids: List<Long>, nowMillis: Long = System.currentTimeMillis())

    @Query("DELETE FROM registro_gps_local WHERE timestampMillis < :olderThanMillis")
    suspend fun purgeOlderThan(olderThanMillis: Long)
}