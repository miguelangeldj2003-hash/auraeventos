package com.aura.eventos.domain.model

/**
 * Modelo de Dominio para representar una Evidencia fotográfica de entrega o recolección.
 */
data class Evidencia(
    val id: String,
    val eventFolio: String,
    val type: String,
    val photoPath: String? = null,
    val comment: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val accuracyMeters: Float? = null,
    val capturedAt: Long? = null,
    val status: String? = null
)
