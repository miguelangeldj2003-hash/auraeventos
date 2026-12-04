package com.aura.eventos.domain.model

/**
 * Modelo de Dominio para representar a un Usuario (Cliente o Administradora) en Aura Eventos.
 */
data class Usuario(
    val id: Long,
    val nombre: String,
    val correo: String,
    val telefono: String? = null,
    val rol: String = "CLIENTE"
) {
    val esAdmin: Boolean get() = rol.equals("ADMIN", ignoreCase = true)
}
