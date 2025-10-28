package com.example.appconductor.data.remote.preferences

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private const val PREFS_NAME = "conductor_prefs"

// Extension DataStore en el contexto de la app
private val Context.dataStore by preferencesDataStore(name = PREFS_NAME)

@Singleton
class ConductorPreferences @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private object Keys {
        val EN_RUTA = booleanPreferencesKey("en_ruta")
        val LAST_RUTA_ID = intPreferencesKey("last_ruta_id")                 // id de public."Rutas"
        val LAST_EJECUCION_ID = intPreferencesKey("last_ejecucion_id")       // id remoto public."RutaEjecucion" (si lo guardas)
        val LAST_MICROBUS_ID = intPreferencesKey("last_microbus_id")
        val LAST_SYNC_MILLIS = longPreferencesKey("last_sync_millis")
    }

    val enRutaFlow: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.EN_RUTA] ?: false }

    val lastRutaIdFlow: Flow<Int?> =
        context.dataStore.data.map { it[Keys.LAST_RUTA_ID] }

    val lastEjecucionIdFlow: Flow<Int?> =
        context.dataStore.data.map { it[Keys.LAST_EJECUCION_ID] }

    val lastMicroBusIdFlow: Flow<Int?> =
        context.dataStore.data.map { it[Keys.LAST_MICROBUS_ID] }

    val lastSyncMillisFlow: Flow<Long?> =
        context.dataStore.data.map { it[Keys.LAST_SYNC_MILLIS] }

    suspend fun setEnRuta(value: Boolean) {
        context.dataStore.edit { it[Keys.EN_RUTA] = value }
    }

    suspend fun setLastRutaId(id: Int?) {
        context.dataStore.edit { prefs ->
            if (id == null) prefs.remove(Keys.LAST_RUTA_ID) else prefs[Keys.LAST_RUTA_ID] = id
        }
    }

    suspend fun setLastEjecucionId(id: Int?) {
        context.dataStore.edit { prefs ->
            if (id == null) prefs.remove(Keys.LAST_EJECUCION_ID) else prefs[Keys.LAST_EJECUCION_ID] = id
        }
    }

    suspend fun setLastMicroBusId(id: Int?) {
        context.dataStore.edit { prefs ->
            if (id == null) prefs.remove(Keys.LAST_MICROBUS_ID) else prefs[Keys.LAST_MICROBUS_ID] = id
        }
    }

    suspend fun setLastSyncMillis(tsMillis: Long?) {
        context.dataStore.edit { prefs ->
            if (tsMillis == null) prefs.remove(Keys.LAST_SYNC_MILLIS) else prefs[Keys.LAST_SYNC_MILLIS] = tsMillis
        }
    }

    suspend fun clear() {
        context.dataStore.edit { it.clear() }
    }
}