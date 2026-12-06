package com.yharim.pochota.core.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.storage.TokenStore
import com.yharim.pochota.features.notificaciones.domain.NotificacionesRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class SesionViewModel @Inject constructor(
    private val tokenStore: TokenStore,
    private val notificacionesRepository: NotificacionesRepository,
    private val limpiables: Set<@JvmSuppressWildcards LimpiableAlCerrarSesion>
) : ViewModel() {

    /** null = todavía leyendo el disco; true/false = hay o no token guardado al abrir la app. */
    val haySesionAlArrancar: StateFlow<Boolean?> = flow {
        val haySesion = !tokenStore.token.first().isNullOrBlank()
        if (haySesion) {
            notificacionesRepository.registrarFcmTokenActual()
        }
        emit(haySesion)
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)

    fun cerrarSesion(alTerminar: () -> Unit) {
        viewModelScope.launch {
            tokenStore.limpiar()
            limpiables.forEach { it.limpiarAlCerrarSesion() }
            alTerminar()
        }
    }
}
