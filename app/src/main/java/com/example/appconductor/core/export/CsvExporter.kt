package com.example.appconductor.core.export

import android.content.Context
import java.io.File
import java.io.FileOutputStream

object CsvExporter {

    /**
     * Genera un CSV en cache y devuelve el File.
     * @param headers lista de encabezados
     * @param rows lista de filas, cada fila = lista de celdas (String)
     */
    fun exportToCache(
        context: Context,
        fileName: String,
        headers: List<String>,
        rows: List<List<String>>
    ): File {
        val csv = buildString {
            appendLine(headers.joinToString(",") { it.csvEscape() })
            rows.forEach { row ->
                appendLine(row.joinToString(",") { it.csvEscape() })
            }
        }
        val out = File(context.cacheDir, fileName)
        FileOutputStream(out).use { it.write(csv.toByteArray(Charsets.UTF_8)) }
        return out
    }

    private fun String.csvEscape(): String {
        // RFC4180 básico: comillas si contiene coma, comillas o salto de línea
        val needs = contains(',') || contains('"') || contains('\n') || contains('\r')
        return if (needs) "\"${replace("\"", "\"\"")}\"" else this
    }
}