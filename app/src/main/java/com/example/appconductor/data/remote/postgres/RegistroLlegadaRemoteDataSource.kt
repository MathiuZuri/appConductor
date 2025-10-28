package com.example.appconductor.data.remote.postgres

import javax.inject.Inject

class RegistroLlegadaRemoteDataSource @Inject constructor(
    private val pg: PostgresClient
) {
    suspend fun insertarLlegada(
        puntoRutaId: Int,
        registroGpsId: Int,
        estado: Boolean
    ): Int {
        val sql = """
            INSERT INTO "mydb"."HistorialNavegacion"
            ("puntoRuta_idPuntoRuta","registroGps_idRegistroGps","estado")
            VALUES (?,?,?)
        """.trimIndent()
        return pg.execute(sql, { st ->
            st.setInt(1, puntoRutaId)
            st.setInt(2, registroGpsId)
            st.setBoolean(3, estado)
        })
    }
}