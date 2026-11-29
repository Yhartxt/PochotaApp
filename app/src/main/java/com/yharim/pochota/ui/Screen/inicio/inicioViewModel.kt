package com.yharim.pochota.ui.Screen.inicio

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class InicioViewModel : ViewModel() {
    // La carga de favoritos se conectará al Repository en la etapa de integración.
    var uiState by mutableStateOf(InicioUiState())
        private set
}
