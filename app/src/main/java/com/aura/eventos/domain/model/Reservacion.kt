package com.aura.eventos.domain.model

/**
 * Detalle individual de un artículo rentado dentro de una Reservación.
 */
data class DetalleReservacion(
    val articuloId: Long,
    val sku: String? = null,
    val nombre: String,
    val cantidad: Int,
    val precioUnitario: Double,
    val subtotal: Double
)

/**
 * Modelo de Dominio para representar una Reservación/Solicitud formal en Aura Eventos.
 */
data class Reservacion(
    val id: Long,
    val folio: String,
    val clienteId: Long,
    val cliente: String,
    val correo: String? = null,
    val telefono: String? = null,
    val fechaEvento: String,
    val fechaFin: String,
    val dias: Int = 1,
    val direccion: String,
    val entorno: String = "INTERIOR",
    val notas: String? = null,
    val latitud: Double? = null,
    val longitud: Double? = null,
    val estado: String = "PENDING",
    val motivoRechazo: String? = null,
    val creadoEn: String? = null,
    val costoFlete: Double = 0.0,
    val subtotal: Double = 0.0,
    val iva: Double = 0.0,
    val total: Double = 0.0,
    val detalles: List<DetalleReservacion> = emptyList()
) {
    val esPendiente: Boolean get() = estado.equals("PENDIENTE", ignoreCase = true) || estado.equals("PENDING", ignoreCase = true)
    val esAprobado: Boolean get() = estado.equals("APROBADO", ignoreCase = true) || estado.equals("APPROVED", ignoreCase = true)
    val esRechazado: Boolean get() = estado.equals("RECHAZADO", ignoreCase = true) || estado.equals("REJECTED", ignoreCase = true)
}
