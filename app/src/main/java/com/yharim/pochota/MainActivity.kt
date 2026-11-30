package com.yharim.pochota

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.yharim.pochota.core.ui.PochotaApp
import androidx.activity.viewModels
import com.yharim.pochota.ui.Screen.login.LoginViewModel
import com.yharim.pochota.ui.Screen.registro.RegistroViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    private val loginViewModel: LoginViewModel by viewModels()
    private val registroViewModel: RegistroViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PochotaApp(loginViewModel=loginViewModel, registroViewModel=registroViewModel)
        }
    }
}
