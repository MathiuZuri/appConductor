package com.example.appconductor.core.map

import android.content.Context
import org.osmdroid.config.Configuration
import java.io.File

object TileCacheManager {
    fun configure(context: Context) {
        val base = File(context.cacheDir, "osmdroid")
        if (!base.exists()) base.mkdirs()
        Configuration.getInstance().userAgentValue = context.packageName
        Configuration.getInstance().osmdroidBasePath = base
        Configuration.getInstance().osmdroidTileCache = File(base, "tiles").apply { mkdirs() }
    }
}