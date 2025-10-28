package com.example.appconductor.domain.usecase.tracking

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.data.registroGps.RegistroGpsRepository
import kotlinx.coroutines.withContext
import javax.inject.Inject

class LoteGpsParaSync @Inject constructor(
    private val gpsRepo: RegistroGpsRepository,
    private val dispatchers: DispatchersProvider
) {
    /**
     * Placeholder: devuelve cuántos puntos pendientes *hay*.
     * Cuando tengas outbox, aquí: toma pending → empaqueta → encola → retorna count encolado.
     */
    suspend operator fun invoke(maxItems: Int = 200): Int = withContext(dispatchers.io) {
        val pending = gpsRepo.getPending(maxItems) // List<RegistroGpsEntity>
        pending.size
    }
}