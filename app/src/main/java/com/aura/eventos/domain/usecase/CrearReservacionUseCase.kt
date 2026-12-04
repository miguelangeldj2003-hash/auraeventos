package com.aura.eventos.domain.usecase

import com.aura.eventos.data.remote.ReservacionDto
import com.aura.eventos.data.remote.ReservacionRequest
import com.aura.eventos.domain.repository.AuraRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para generar una nueva solicitud de reservación en el sistema.
 */
class CrearReservacionUseCase @Inject constructor(
    private val repo: AuraRepositoryContract
) {
    suspend operator fun invoke(request: ReservacionRequest): Result<ReservacionDto> {
        return repo.crearReservacion(request)
    }
}
