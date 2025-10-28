package com.example.appconductor.data.typeconverters

import androidx.room.ProvidedTypeConverter
import androidx.room.TypeConverter
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.json.Json
import com.example.appconductor.data.routecache.PuntoRutaCache

@ProvidedTypeConverter
class AppTypeConverters(
    private val json: Json = Json { ignoreUnknownKeys = true; encodeDefaults = true }
) {
    @TypeConverter
    fun fromPuntos(list: List<PuntoRutaCache>?): String? =
        list?.let { json.encodeToString(it) }

    @TypeConverter
    fun toPuntos(raw: String?): List<PuntoRutaCache>? =
        raw?.let { json.decodeFromString<List<PuntoRutaCache>>(it) }

    @TypeConverter
    fun fromStringList(list: List<String>?): String? =
        list?.let { json.encodeToString(it) }

    @TypeConverter
    fun toStringList(raw: String?): List<String>? =
        raw?.let { json.decodeFromString<List<String>>(it) }
}