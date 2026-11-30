package com.yharim.pochota.core.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yharim.pochota.core.storage.TokenStore
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class SesionViewModel @Inject constructor(
    tokenStore: TokenStore
) : ViewModel() {

    /** null = todavía leyendo el disco; true/false = hay o no token guardado al abrir */
    val haySesionAlArrancar: StateFlow<Boolean?> = flow {
        emit(!tokenStore.token.first().isNullOrBlank())
    }.stateIn(viewModelScope, SharingStarted.Eagerly, null)
}
