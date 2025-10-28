package com.example.appconductor.core.export

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

object ShareHelper {

    /**
     * Lanza un chooser para compartir un archivo CSV.
     * Asegúrate de declarar FileProvider en AndroidManifest y un paths.xml.
     */
    fun shareCsv(context: Context, file: File, title: String = "Compartir CSV") {
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, title))
    }
}