package com.example.appconductor.core.tracking

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private const val DS_NAME = "tracker_state_prefs"
private val Context.dataStore by preferencesDataStore(DS_NAME)

@Singleton
class TrackerStateStore @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object K {
        val EN_RUTA = booleanPreferencesKey("en_ruta")
        val RUTA_REMOTE_ID = intPreferencesKey("ruta_remote_id")
        val MICROBUS_REMOTE_ID = intPreferencesKey("microbus_remote_id")
        val EJECUCION_LOCAL_ID = longPreferencesKey("ejecucion_local_id")
    }

    val enRuta: Flow<Boolean> = context.dataStore.data.map { it[K.EN_RUTA] ?: false }
    val rutaId: Flow<Int?> = context.dataStore.data.map { it[K.RUTA_REMOTE_ID] }
    val microId: Flow<Int?> = context.dataStore.data.map { it[K.MICROBUS_REMOTE_ID] }
    val ejecucionLocalId: Flow<Long?> = context.dataStore.data.map { it[K.EJECUCION_LOCAL_ID] }

    suspend fun setEnRuta(value: Boolean) {
        context.dataStore.edit { it[K.EN_RUTA] = value }
    }
    suspend fun setRutaRemoteId(id: Int?) = context.dataStore.edit {
        if (id == null) it.remove(K.RUTA_REMOTE_ID) else it[K.RUTA_REMOTE_ID] = id
    }
    suspend fun setMicroBusRemoteId(id: Int?) = context.dataStore.edit {
        if (id == null) it.remove(K.MICROBUS_REMOTE_ID) else it[K.MICROBUS_REMOTE_ID] = id
    }
    suspend fun setEjecucionLocalId(id: Long?) = context.dataStore.edit {
        if (id == null) it.remove(K.EJECUCION_LOCAL_ID) else it[K.EJECUCION_LOCAL_ID] = id
    }
}