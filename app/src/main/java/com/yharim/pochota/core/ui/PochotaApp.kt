package com.yharim.pochota.core.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import com.yharim.pochota.core.ui.theme.PochotaTheme
import com.yharim.pochota.ui.Screen.login.LoginViewModel
import com.yharim.pochota.ui.Screen.registro.RegistroViewModel
import com.yharim.pochota.ui.navigation.AuthNavigation

/** Estructura visual común y espacio reservado para las barras del sistema y el teclado. */
@Composable
fun PochotaApp(
    loginViewModel: LoginViewModel,
    registroViewModel: RegistroViewModel
) {
    PochotaTheme(darkTheme = false) {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .consumeWindowInsets(innerPadding)
                    .imePadding()
            ) {
                AuthNavigation(
                    loginViewModel = loginViewModel,
                    registroViewModel = registroViewModel
                )
            }
        }
    }
}
