package com.example.appconductor.data.routecache

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface RutaPlantillaDao {
    @Upsert
    suspend fun upsert(entity: RutaPlantillaEntity)

    @Query("SELECT * FROM ruta_plantilla_cache WHERE rutaRemoteId = :rutaRemoteId LIMIT 1")
    fun observe(rutaRemoteId: Int): Flow<RutaPlantillaEntity?>

    @Query("DELETE FROM ruta_plantilla_cache WHERE rutaRemoteId = :rutaRemoteId")
    suspend fun delete(rutaRemoteId: Int)
}