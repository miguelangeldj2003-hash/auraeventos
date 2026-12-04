package com.aura.eventos.domain.model

/**
 * Modelo de Dominio para representar un Artículo del Inventario/Catálogo en Aura Eventos.
 */
data class Articulo(
    val id: Long,
    val categoriaId: Long,
    val categoria: String,
    val seccion: String,
    val nombre: String,
    val descripcion: String? = null,
    val precioBase: Double,
    val stockTotal: Int,
    val disponibles: Int? = null,
    val imagenUrl: String? = null,
    val activo: Boolean = true,
    val sku: String? = null,
    val dimensiones: String? = null,
    val material: String? = null,
    val incluye: String? = null,
    val pesoMax: String? = null,
    val enMantenimiento: Boolean = false,
    val rentas: Int = 0
)
