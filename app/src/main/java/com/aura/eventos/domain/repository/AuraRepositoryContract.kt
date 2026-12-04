package com.aura.eventos.domain.repository

import com.aura.eventos.data.remote.*
import com.aura.eventos.data.repository.CartItem
import java.io.File
import java.time.YearMonth

/**
 * Contrato de repositorio de la aplicación Aura Eventos.
 */
interface AuraRepositoryContract {
    fun reiniciarDemo()
    suspend fun login(correo: String, password: String): Result<Unit>
    suspend fun registro(nombre: String, correo: String, telefono: String, password: String): Result<Boolean>
    fun cerrarSesion()
    fun articuloEnCache(id: Long): ArticuloDto?
    suspend fun categorias(): Result<List<CategoriaDto>>
    suspend fun articulos(desde: String? = null, hasta: String? = null): Result<List<ArticuloDto>>
    suspend fun articulo(id: Long): ArticuloDto?
    suspend fun fechasOcupadas(items: List<CartItem>, mes: YearMonth): Result<Set<String>>
    suspend fun adminArticulos(): Result<List<ArticuloDto>>
    suspend fun crearArticulo(r: ArticuloRequest): Result<ArticuloDto>
    suspend fun actualizarArticulo(id: Long, r: ArticuloRequest): Result<ArticuloDto>
    suspend fun subirImagenArticulo(id: Long, fotoFile: File): Result<ArticuloDto>
    suspend fun cambiarEstado(id: Long, activo: Boolean): Result<ArticuloDto>
    suspend fun crearReservacion(r: ReservacionRequest): Result<ReservacionDto>
    suspend fun reservaciones(estado: String? = null): Result<List<ReservacionDto>>
    suspend fun reservacion(id: Long): Result<ReservacionDto>
    suspend fun aprobar(id: Long, flete: Double?): Result<ReservacionDto>
    suspend fun rechazar(id: Long, motivo: String?): Result<ReservacionDto>
    suspend fun dashboard(): Result<DashboardDto>
    suspend fun descargarNota(id: Long, folio: String): Result<File>
}
