package com.example.appconductor.di

import android.util.Base64
import com.example.appconductor.BuildConfig
import com.example.appconductor.data.remote.postgres.PostgresClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import java.util.Properties
import javax.inject.Singleton

data class PostgresConfig(
    val jdbcUrl: String,
    val user: String,
    val password: String,
    val props: Properties
)

@Module
@InstallIn(SingletonComponent::class)
object PostgresModule {

    @Provides @Singleton
    fun providePostgresConfig(): PostgresConfig {
        val url = BuildConfig.NEON_JDBC_URL
        val user = BuildConfig.NEON_DB_USER
        val password = String(Base64.decode(BuildConfig.NEON_DB_PASS_B64, Base64.DEFAULT))

        val p = Properties().apply {
            put("user", user)
            put("password", password)
            put("sslmode", "require")
            // Con pooler: evita prepared statements de sesión
            put("preferQueryMode", "simple")
            // Lotes más eficientes
            put("reWriteBatchedInserts", "true")
            // Timeouts (segundos)
            put("socketTimeout", "15")
            put("connectTimeout", "10")
            // Mantener la conexión viva en redes móviles/NAT
            put("tcpKeepAlive", "true")
            // Verlo fácil en pg_stat_activity
            put("ApplicationName", "appConductor")
            // Garantiza search_path aunque cambie config del rol
            put("currentSchema", "public")
            // Si la URL no lo trae, fuerza aquí (Android suele requerirlo)
            // put("channelBinding", "disable")
        }
        return PostgresConfig(url, user, password, p)
    }

    @Provides @Singleton
    fun providePostgresClient(config: PostgresConfig): PostgresClient =
        PostgresClient(config)
}