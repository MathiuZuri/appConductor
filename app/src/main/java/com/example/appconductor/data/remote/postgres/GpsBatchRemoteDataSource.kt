package com.example.appconductor.data.remote.postgres

import java.sql.Timestamp
import java.sql.Types
import javax.inject.Inject

data class GpsRow(
    val microBusId: Int,
    val tsMillis: Long,
    val latText: String,
    val lonText: String,
    val geomText: String?,      // opcional (GeoJSON)
    val velMs: Double?
)

class GpsBatchRemoteDataSource @Inject constructor(
    private val pg: PostgresClient
) {
    suspend fun insertBatch(rows: List<GpsRow>): Int {
        if (rows.isEmpty()) return 0
        val sql = """
            INSERT INTO "mydb"."RegistroGps"
            ("microBus_idMicroBus","timestamp","latitud","longitud","geom","velocidadMS")
            VALUES (?,?,?,?,?,?)
        """.trimIndent()

        val result = pg.executeBatch(sql) { st ->
            rows.forEach { r ->
                st.setInt(1, r.microBusId)
                st.setTimestamp(2, Timestamp(r.tsMillis))
                st.setString(3, r.latText)
                st.setString(4, r.lonText)
                st.setString(5, r.geomText)
                if (r.velMs == null) st.setNull(6, Types.NUMERIC) else st.setDouble(6, r.velMs)
                st.addBatch()
            }
        }
        return result.sum()
    }
}