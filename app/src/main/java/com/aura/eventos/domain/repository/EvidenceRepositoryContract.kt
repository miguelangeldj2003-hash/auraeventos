package com.aura.eventos.domain.repository

import com.aura.eventos.data.local.EvidenceEntity
import kotlinx.coroutines.flow.Flow

/**
 * Contrato de repositorio para gestión y sincronización de evidencias de entrega/recolección.
 */
interface EvidenceRepositoryContract {
    fun observeAll(): Flow<List<EvidenceEntity>>
    suspend fun saveLocal(e: EvidenceEntity)
    suspend fun resetStuck()
    suspend fun requeueFailed()
    suspend fun uploadQueue(): Boolean
}
