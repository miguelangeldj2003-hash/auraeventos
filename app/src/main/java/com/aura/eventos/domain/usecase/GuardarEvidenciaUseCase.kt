package com.aura.eventos.domain.usecase

import com.aura.eventos.data.local.EvidenceEntity
import com.aura.eventos.domain.repository.EvidenceRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para guardar localmente en Room una evidencia fotográfica capturada en campo.
 */
class GuardarEvidenciaUseCase @Inject constructor(
    private val repo: EvidenceRepositoryContract
) {
    suspend operator fun invoke(evidencia: EvidenceEntity) {
        repo.saveLocal(evidencia)
    }
}
