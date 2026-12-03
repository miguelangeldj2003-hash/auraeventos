package com.aura.eventos.presentation.inicio

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aura.eventos.data.local.Session
import com.aura.eventos.data.local.SessionManager
import com.aura.eventos.data.remote.ReservacionDto
import com.aura.eventos.data.repository.AuraRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

// ---------- inicio del cliente (Mi Dashboard) ----------
@HiltViewModel
class InicioViewModel @Inject constructor(private val repo: AuraRepository, sessionManager: SessionManager) : ViewModel() {
    val session: StateFlow<Session?> = sessionManager.session
    private val _lista = MutableStateFlow<List<ReservacionDto>>(emptyList())
    val lista: StateFlow<List<ReservacionDto>> = _lista.asStateFlow()
    val cargando = MutableStateFlow(true)
    val error = MutableStateFlow<String?>(null)

    init { cargar() }

    fun cargar() {
        cargando.value = true; error.value = null
        viewModelScope.launch {
            val r = repo.reservaciones()
            _lista.value = r.getOrDefault(emptyList())
            error.value = r.exceptionOrNull()?.message
            cargando.value = false
        }
    }
}
