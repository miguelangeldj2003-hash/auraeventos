package com.aura.eventos.presentation.reserva

import java.time.LocalDate
import java.time.YearMonth

data class ReservaUi(
    val mes: YearMonth = YearMonth.now(), val ocupadas: Set<LocalDate> = emptySet(),
    val inicio: LocalDate? = null, val fin: LocalDate? = null,
    val direccion: String = "", val entorno: String = "INTERIOR", val notas: String = "",
    val latitud: Double? = null, val longitud: Double? = null,
    val ubicando: Boolean = false, val errorUbicacion: String? = null,
    val enviando: Boolean = false, val conflicto: String? = null, val error: String? = null
) {
    val finEfectivo: LocalDate? get() = fin ?: inicio
    val dias: Int get() = if (inicio == null) 0 else maxOf(1, java.time.temporal.ChronoUnit.DAYS.between(inicio, finEfectivo).toInt())
}
