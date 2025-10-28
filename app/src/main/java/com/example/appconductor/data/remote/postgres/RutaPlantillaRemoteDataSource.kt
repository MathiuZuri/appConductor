package com.example.appconductor.data.remote.postgres

import com.example.appconductor.data.remote.dto.PuntoRutaDto
import com.example.appconductor.data.remote.dto.RutaDto
import javax.inject.Inject
import com.example.appconductor.data.remote.dto.RutaPlantillaDto

data class RutaRow(
    val idRutas: Int,
    val nombre: String?,
    val geom: String?,
    val geomIda: String?,
    val geomVuelta: String?,
    val totalMin: Int?
)
data class PuntoRow(
    val idPunto: Int,
    val nombre: String?,
    val orden: Int?,
    val lat: String?,
    val lon: String?,
    val geom: String?,
    val tminDesdePrev: Int?,
    val tipoSentidoId: Int?,
    val radioM: Int?
)

class RutaPlantillaRemoteDataSource @Inject constructor(
    private val pg: PostgresClient
) {

    suspend fun fetchRutaPlantilla(rutaRemoteId: Int): RutaPlantillaDto? {
        val r = getRuta(rutaRemoteId) ?: return null
        val puntos = getPuntos(rutaRemoteId)

        return RutaPlantillaDto(
            ruta = RutaDto(
                idRutas = r.idRutas,
                nombreRuta = r.nombre,
                geom = r.geom,
                geomIda = r.geomIda,
                geomVuelta = r.geomVuelta,
                tiempoEstimadoTotalMin = r.totalMin
            ),
            puntos = puntos.map { p ->
                PuntoRutaDto(
                    idPuntoRuta = p.idPunto,
                    rutasIdRutas = r.idRutas,
                    orden = p.orden,
                    nombrePuntoRuta = p.nombre,
                    latitud = p.lat,
                    longitud = p.lon,
                    geom = p.geom,
                    tiempoEstimadoMinutoDesdePrev = p.tminDesdePrev,
                    tipoSentidoId = p.tipoSentidoId,
                    radioDeteccionM = p.radioM
                )
            }
        )
    }

    suspend fun getRuta(rutaId: Int): RutaRow? {
        val sql = """
            SELECT "idRutas","nombreRuta","geom","geomIda","geomVuelta","tiempoEstimadoTotalMin"
            FROM "mydb"."Rutas" WHERE "idRutas" = ?
        """.trimIndent()
        return pg.query(sql, { it.setInt(1, rutaId) }) { rs ->
            RutaRow(
                rs.getInt("idRutas"),
                rs.getString("nombreRuta"),
                rs.getString("geom"),
                rs.getString("geomIda"),
                rs.getString("geomVuelta"),
                rs.getObject("tiempoEstimadoTotalMin")?.let { rs.getInt("tiempoEstimadoTotalMin") }
            )
        }.firstOrNull()
    }

    suspend fun getPuntos(rutaId: Int): List<PuntoRow> {
        val sql = """
            SELECT "idPuntoRuta","nombrePuntoRuta","orden","latitud","longitud","geom",
                   "tiempoEstimadoMinutoDesdePrev","tipoSentido_idTipoSentido","radioDeteccionM"
            FROM "mydb"."PuntoRuta" WHERE "rutas_idRutas" = ? ORDER BY "orden" ASC
        """.trimIndent()
        return pg.query(sql, { it.setInt(1, rutaId) }) { rs ->
            PuntoRow(
                rs.getInt("idPuntoRuta"),
                rs.getString("nombrePuntoRuta"),
                rs.getObject("orden")?.let { rs.getInt("orden") },
                rs.getString("latitud"),
                rs.getString("longitud"),
                rs.getString("geom"),
                rs.getObject("tiempoEstimadoMinutoDesdePrev")?.let { rs.getInt("tiempoEstimadoMinutoDesdePrev") },
                rs.getObject("tipoSentido_idTipoSentido")?.let { rs.getInt("tipoSentido_idTipoSentido") },
                rs.getObject("radioDeteccionM")?.let { rs.getInt("radioDeteccionM") }
            )
        }
    }

}