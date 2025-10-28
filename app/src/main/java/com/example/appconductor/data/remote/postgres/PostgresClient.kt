package com.example.appconductor.data.remote.postgres

import com.example.appconductor.di.PostgresConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.sql.Connection
import java.sql.DriverManager
import java.sql.PreparedStatement
import java.sql.ResultSet

class PostgresClient(
    private val config: PostgresConfig
) {
    init {
        // Carga explícita del driver para Android
        Class.forName("org.postgresql.Driver")
    }

    private suspend fun <T> withConnection(block: (Connection) -> T): T =
        withContext(Dispatchers.IO) {
            DriverManager.getConnection(config.jdbcUrl, config.props).use { conn ->
                // AutoCommit por defecto: true. Cambia a false si harás transacciones.
                block(conn)
            }
        }

    suspend fun <T> query(sql: String, bind: (PreparedStatement) -> Unit, map: (ResultSet) -> T): List<T> {
        return withConnection { conn ->
            conn.prepareStatement(sql).use { st ->
                bind(st)
                st.executeQuery().use { rs ->
                    val out = mutableListOf<T>()
                    while (rs.next()) out += map(rs)
                    out
                }
            }
        }
    }

    suspend fun execute(sql: String, bind: (PreparedStatement) -> Unit): Int {
        return withConnection { conn ->
            conn.prepareStatement(sql).use { st ->
                bind(st)
                st.executeUpdate()
            }
        }
    }

    suspend fun executeBatch(sql: String, batchBinder: (PreparedStatement) -> Unit): IntArray {
        return withConnection { conn ->
            conn.autoCommit = false
            conn.prepareStatement(sql).use { st ->
                batchBinder(st)
                val res = st.executeBatch()
                conn.commit()
                res
            }
        }
    }
}