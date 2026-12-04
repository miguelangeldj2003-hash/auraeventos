package com.aura.eventos.domain.usecase

import com.aura.eventos.domain.repository.AuraRepositoryContract
import javax.inject.Inject

/**
 * Caso de Uso para autenticar a un cliente o administradora en Aura Eventos.
 */
class LoginUseCase @Inject constructor(
    private val repo: AuraRepositoryContract
) {
    suspend operator fun invoke(correo: String, password: String): Result<Unit> {
        return repo.login(correo, password)
    }
}
