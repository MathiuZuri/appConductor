package com.example.appconductor.data.sync

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert

@Dao
interface SyncMetadataDao {
    @Upsert
    suspend fun upsert(meta: SyncMetadataEntity)

    @Query("SELECT * FROM sync_metadata WHERE meta_key = :key LIMIT 1")
    suspend fun get(key: String): SyncMetadataEntity?
}