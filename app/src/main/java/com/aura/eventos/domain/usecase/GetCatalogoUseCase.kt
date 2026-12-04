package com.aura.eventos.domain.usecase

import com.aura.eventos.data.remote.ArticuloDto
import com.aura.eventos.data.remote.CategoriaDto
import com.aura.eventos.domain.repository.AuraRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para consultar categorías y catálogo de artículos con stock disponible.
 */
class GetCatalogoUseCase @Inject constructor(
    private val repo: AuraRepositoryContract
) {
    suspend fun getCategorias(): Result<List<CategoriaDto>> = repo.categorias()

    suspend operator fun invoke(desde: String? = null, hasta: String? = null): Result<List<ArticuloDto>> {
        return repo.articulos(desde, hasta)
    }
}
