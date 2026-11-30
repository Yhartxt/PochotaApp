package com.yharim.pochota.ui.Screen.registro

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.yharim.pochota.R
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.yharim.pochota.ui.theme.PochotaTheme
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults

@Composable
fun registroSreen(
    uiState: registroUiState,
    onNombreChange: (String) -> Unit,
    onUsuarioChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onContrasenaChange: (String) -> Unit,
    onConfirmacionChange: (String) -> Unit,
    onCrearCuentaClick: () -> Unit
){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Image(
            painter = painterResource(R.drawable.fondo_registro),
            contentDescription = null,
            modifier = Modifier.matchParentSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth()
                .background(
                    color = Color.White,
                    shape = RoundedCornerShape(24.dp)
                )
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ){
            Text(
                text = "Crear cuenta",
                style = MaterialTheme.typography.headlineLarge,
                color = Color(0xFF216E4E)
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(text = "Nombre completo")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.nombre,
                onValueChange = onNombreChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = "Tu nombre completo")
                },
                singleLine = true,
                enabled = !uiState.estaCargando
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Usuario")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.usuario,
                onValueChange = onUsuarioChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = "Tu nombre de usuario")
                },
                singleLine = true,
                enabled = !uiState.estaCargando
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Correo electrónico")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.correo,
                onValueChange = onCorreoChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = "Tu correo electrónico")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email
                ),
                singleLine = true,
                enabled = !uiState.estaCargando
            )
            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Contraseña")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.contraseña,
                onValueChange = onContrasenaChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = "Crea una contraseña")
                },
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Password
                ),
                singleLine = true,
                enabled = !uiState.estaCargando
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text(text = "Confirmar contraseña")

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = uiState.confirmarContraseña,
                onValueChange = onConfirmacionChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text(text = "Repite tu contraseña")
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
                onClick = onCrearCuentaClick,
                enabled = !uiState.estaCargando,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF184D3B),
                    contentColor = Color.White
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text(
                    text = if (uiState.estaCargando) {
                        "Creando cuenta…"
                    } else {
                        "Crear cuenta"
                    },
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }
        }
    }
}
@Preview(showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun RegistroScreenPreview() {
    PochotaTheme(darkTheme = false) {
        registroSreen (
            uiState = registroUiState(),
            onNombreChange = {},
            onUsuarioChange = {},
            onCorreoChange = {},
            onContrasenaChange = {},
            onConfirmacionChange = {},
            onCrearCuentaClick = {}
        )
    }
}
