package com.example.appconductor

object BuildConfig {
    const val NEON_JDBC_URL   = "jdbc:postgresql://<pooler-host>/neondb?sslmode=require&channelBinding=disable&preferQueryMode=simple&reWriteBatchedInserts=true"
    const val NEON_DB_USER    = "app_conductor"
    const val NEON_DB_PASS_B64= "ZU16NXI2dEZMSmU5TXRjeUgzeWwyMGo=" // eMz5r6tFLJe9MtcyH3yl20j
}