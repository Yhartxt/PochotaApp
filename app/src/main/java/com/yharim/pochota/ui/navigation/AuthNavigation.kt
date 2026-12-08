package com.yharim.pochota.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigationevent.NavigationEventInfo
import androidx.navigationevent.compose.NavigationBackHandler
import androidx.navigationevent.compose.rememberNavigationEventState
import com.yharim.pochota.ui.Screen.login.LoginScreen
import com.yharim.pochota.ui.Screen.login.LoginViewModel
import com.yharim.pochota.ui.Screen.registro.RegistroViewModel
import com.yharim.pochota.ui.Screen.registro.registroSreen

/** Navegación entre login y registro, y conexión de cada formulario con su ViewModel. perfecto */
@Composable
fun AuthNavigation(
    loginViewModel: LoginViewModel,
    registroViewModel: RegistroViewModel,
    onSesionIniciada: () -> Unit = {}
) {
    var mostrarRegistro by rememberSaveable { mutableStateOf(false) }

    val estadoNavegacion = rememberNavigationEventState(
        currentInfo = NavigationEventInfo.None
    )

    NavigationBackHandler(
        state = estadoNavegacion,
        isBackEnabled = mostrarRegistro,
        onBackCompleted = { mostrarRegistro = false }
    )

    LaunchedEffect(loginViewModel.uiState.sesionIniciada) {
        if (loginViewModel.uiState.sesionIniciada) {
            onSesionIniciada()
        }
    }

    LaunchedEffect(registroViewModel.uiState.registroExitoso) {
        if (registroViewModel.uiState.registroExitoso) {
            onSesionIniciada()
        }
    }

    if (mostrarRegistro) {
        registroSreen(
            uiState = registroViewModel.uiState,
            onNombreChange = registroViewModel::actualizarNombre,
            onUsuarioChange = registroViewModel::actualizarUsuario,
            onCorreoChange = registroViewModel::actualizarCorreo,
            onContrasenaChange = registroViewModel::actualizarContrasena,
            onConfirmacionChange = registroViewModel::actualizarConfirmacion,
            onCrearCuentaClick = registroViewModel::registrar
        )
    } else {
        LoginScreen(
            uiState = loginViewModel.uiState,
            onCorreoChange = loginViewModel::actualizarCorreo,
            onContraseñaChange = loginViewModel::actualizarContrasena,
            onIniciarSesionClick = loginViewModel::iniciarSesion,
            onHuellaClick = loginViewModel::iniciarSesionConHuella,
            onAbrirRegistro = { mostrarRegistro = true }
        )
    }
}
