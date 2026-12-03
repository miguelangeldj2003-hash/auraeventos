package com.aura.eventos.presentation.catalogo

import com.aura.eventos.data.remote.ArticuloDto
import com.aura.eventos.data.remote.CategoriaDto

fun ArticuloDto.estadoStock(): Triple<String, Boolean, Boolean> = when {   // texto, esAlerta, esError
    stockTotal <= 0 -> Triple("No disponible", false, true)
    stockTotal <= 5 -> Triple("Stock bajo", true, false)
    else -> Triple("Disponible", false, false)
}

data class CatalogoUi(
    val seccion: String = "MOBILIARIO", val categoriaId: Long? = null, val soloDisponible: Boolean = false,
    val busqueda: String = "", val categorias: List<CategoriaDto> = emptyList(), val articulos: List<ArticuloDto> = emptyList(),
    val loading: Boolean = true, val error: String? = null
) {
    val categoriasDeSeccion get() = categorias.filter { it.seccion == seccion }
    val deSeccion get() = articulos.filter { it.seccion == seccion }
    val visibles get() = deSeccion.filter {
        (categoriaId == null || it.categoriaId == categoriaId) && (!soloDisponible || it.stockTotal > 0) &&
            (busqueda.isBlank() || it.nombre.contains(busqueda, true) || it.categoria.contains(busqueda, true))
    }
    /** El artículo con más rentas aprobadas lleva la etiqueta "Más rentado". */
    val masRentadoId: Long? get() = articulos.filter { it.rentas > 0 }.maxByOrNull { it.rentas }?.id
}
