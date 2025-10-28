package com.example.appconductor.domain.usecase.sync

import com.example.appconductor.core.common.DispatchersProvider
import com.example.appconductor.data.routecache.RutaPlantillaRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import javax.inject.Inject

class RefrescarRutaPlantilla @Inject constructor(
    private val repo: RutaPlantillaRepository,
    private val dispatchers: DispatchersProvider
) {
    /**
     * Placeholder: devuelve true si hay cache local de la ruta.
     * Cuando implementes el remoto, reemplaza por: fetch remoto + repo.save(entity).
     */
    suspend operator fun invoke(rutaRemoteId: Int): Boolean = withContext(dispatchers.io) {
        repo.observe(rutaRemoteId).first() != null
    }
}