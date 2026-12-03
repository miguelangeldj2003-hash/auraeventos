package com.aura.eventos.presentation.solicitudes

import com.aura.eventos.core.esAprobado
import com.aura.eventos.core.esPendiente
import com.aura.eventos.core.esRechazado
import com.aura.eventos.data.remote.EvidenciaRemoteDto
import com.aura.eventos.data.remote.ReservacionDto

// ---------- lista (cliente: "Mis solicitudes"; administradora: "Agenda") ----------
data class ListaUi(
    val lista: List<ReservacionDto> = emptyList(), val loading: Boolean = true, val error: String? = null,
    val filtro: String? = null, val busqueda: String = "", val recientesPrimero: Boolean = true
) {
    val visibles: List<ReservacionDto> get() = lista
        .filter { filtro == null || (if (filtro.esPendiente) it.estado.esPendiente else if (filtro.esAprobado) it.estado.esAprobado else if (filtro.esRechazado) it.estado.esRechazado else it.estado == filtro) }
        .filter { busqueda.isBlank() || it.folio.contains(busqueda, true) || it.cliente.contains(busqueda, true) ||
            it.detalles.any { d -> d.nombre.contains(busqueda, true) } }
        .let { l -> if (recientesPrimero) l.sortedByDescending { it.creadoEn ?: "" } else l.sortedBy { it.fechaEvento } }
    fun cuenta(estado: String?) = lista.count { estado == null || (if (estado.esPendiente) it.estado.esPendiente else if (estado.esAprobado) it.estado.esAprobado else if (estado.esRechazado) it.estado.esRechazado else it.estado == estado) }
}

// ---------- detalle / revisión de una solicitud ----------
data class DetalleUi(
    val r: ReservacionDto? = null, val loading: Boolean = true, val error: String? = null,
    val disponibles: Map<Long, Int> = emptyMap(),
    val flete: String = "", val motivo: String = "", val errorFlete: String? = null,
    val procesando: Boolean = false, val descargando: Boolean = false,
    val notaLista: Boolean = false, val confirmarRechazo: Boolean = false,
    val evidencias: List<EvidenciaRemoteDto> = emptyList(),
    val cargandoEvidencias: Boolean = false,
    val evidenciaSeleccionada: EvidenciaRemoteDto? = null,
    val baseUrl: String = ""
)
