package com.aura.eventos.domain.usecase

import com.aura.eventos.domain.repository.EvidenceRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para procesar la cola de evidencias pendientes y subirlas al servidor remoto.
 */
class SincronizarEvidenciasUseCase @Inject constructor(
    private val repo: EvidenceRepositoryContract
) {
    suspend operator fun invoke(): Boolean {
        return repo.uploadQueue()
    }
}
