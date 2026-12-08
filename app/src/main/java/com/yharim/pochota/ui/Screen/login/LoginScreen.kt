package com.yharim.pochota.ui.Screen.login

import android.widget.Toast
import androidx.fragment.app.FragmentActivity
import androidx.biometric.BiometricPrompt
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.yharim.pochota.R
import com.yharim.pochota.ui.theme.PochotaTheme

@Composable
fun LoginScreen(
    uiState: LoginUiState,
    onCorreoChange: (String) -> Unit,
    onContraseñaChange: (String) -> Unit,
    onIniciarSesionClick: () -> Unit,
    onHuellaClick: () -> Unit,
    onAbrirRegistro: () -> Unit
){
    val context = LocalContext.current

    Box(
        modifier = Modifier.fillMaxSize()
    ){
        Image(
            painter = painterResource(R.drawable.fondo_login),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(
                        topStart = 24.dp,
                        topEnd = 24.dp
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
                Text(
                    text = "Bienvenido",
                    style = MaterialTheme.typography.headlineLarge,
                    color = Color(0xFF216E4E),
                )
                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Correo o Usuario")

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = uiState.correo,
                    onValueChange = onCorreoChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(text = "Tu correo")
                    },
                    singleLine = true,
                    enabled = !uiState.estaCargando
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Contraseña")

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = uiState.contraseña,
                    onValueChange = onContraseñaChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = {
                        Text(text = "Tu Contraseña")
                    },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Password
                    ),
                    singleLine = true,
                    enabled = !uiState.estaCargando
                )

                if (!uiState.mensajeError.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = uiState.mensajeError,
                        color = Color.Red,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onIniciarSesionClick,
                    enabled = !uiState.estaCargando,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF184D3B),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        text = if (uiState.estaCargando) "Iniciando sesión..." else "Iniciar sesión",
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                OutlinedButton(
                    onClick = {
                        val activity = context as? FragmentActivity
                        if (activity != null) {
                            val executor = ContextCompat.getMainExecutor(activity)
                            val biometricPrompt = BiometricPrompt(
                                activity,
                                executor,
                                object : BiometricPrompt.AuthenticationCallback() {
                                    override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                                        super.onAuthenticationSucceeded(result)
                                        Toast.makeText(context, "¡Huella verificada con éxito!", Toast.LENGTH_SHORT).show()
                                        onHuellaClick()
                                    }
                                    override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                                        super.onAuthenticationError(errorCode, errString)
                                        Toast.makeText(context, "Autenticación cancelada", Toast.LENGTH_SHORT).show()
                                    }
                                    override fun onAuthenticationFailed() {
                                        super.onAuthenticationFailed()
                                        Toast.makeText(context, "Huella no reconocida", Toast.LENGTH_SHORT).show()
                                    }
                                }
                            )
                            val promptInfo = BiometricPrompt.PromptInfo.Builder()
                                .setTitle("Acceso Biométrico - Pochota")
                                .setSubtitle("Usa tu huella dactilar para iniciar sesión")
                                .setNegativeButtonText("Cancelar")
                                .build()
                            biometricPrompt.authenticate(promptInfo)
                        } else {
                            Toast.makeText(context, "Biometría no disponible en este dispositivo", Toast.LENGTH_SHORT).show()
                        }
                    },
                    enabled = !uiState.estaCargando,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = Color(0xFF184D3B)
                    )
                ) {
                    Text(
                        text = "Entrar con huella digital 👆",
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                TextButton(
                    onClick = onAbrirRegistro,
                    enabled = !uiState.estaCargando,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                ) {
                    Text(
                        text = "Crear nueva cuenta",
                        color = Color(0xFF216E4E)
                    )
                }
            }
        }
    }

@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun LoginScreenPreview() {
    PochotaTheme(darkTheme = false) {
        LoginScreen(
            uiState = LoginUiState(),
            onCorreoChange = {},
            onContraseñaChange = {},
            onIniciarSesionClick = {},
            onHuellaClick = {},
            onAbrirRegistro = {}
        )
    }
}
