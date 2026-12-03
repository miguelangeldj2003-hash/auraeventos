package com.aura.eventos.presentation.auth

data class AuthUi(
    val correo: String = "", val password: String = "",
    val nombre: String = "", val apellidos: String = "", val telefono: String = "", val confirmar: String = "",
    val acepta: Boolean = false, val loading: Boolean = false, val error: String? = null
) {
    /** 0 a 4 según largo, mayúscula, número y símbolo. */
    val fuerza: Int get() = listOf(password.length >= 8, password.any { it.isUpperCase() }, password.any { it.isDigit() },
        password.any { !it.isLetterOrDigit() }).count { it }
    val correoValido: Boolean get() = Regex("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$").matches(correo.trim())
}
