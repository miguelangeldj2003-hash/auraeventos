package com.aura.eventos.domain.usecase

import com.aura.eventos.data.remote.ReservacionDto
import com.aura.eventos.domain.repository.AuraRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para que la administradora apruebe (asignando flete) o rechace solicitudes.
 */
class GestionarSolicitudUseCase @Inject constructor(
    private val repo: AuraRepositoryContract
) {
    suspend fun aprobar(id: Long, flete: Double): Result<ReservacionDto> {
        return repo.aprobar(id, flete)
    }

    suspend fun rechazar(id: Long, motivo: String?): Result<ReservacionDto> {
        return repo.rechazar(id, motivo)
    }
}
