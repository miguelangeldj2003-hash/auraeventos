package com.aura.eventos.presentation.perfil

import androidx.lifecycle.ViewModel
import com.aura.eventos.data.local.SessionManager
import com.aura.eventos.data.repository.AuraRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class PerfilViewModel @Inject constructor(
    val session: SessionManager,
    private val repo: AuraRepository
) : ViewModel() {
    fun cerrarSesion() = repo.cerrarSesion()
    fun reiniciarDemo() = repo.reiniciarDemo()
}
