package com.yharim.pochota.ui.Screen.perfil

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.yharim.pochota.R

/** Perfil propio: nombre/foto informativos, únicamente biografía editable. */
@Composable
fun PerfilScreen(
    uiState: PerfilUiState,
    onBiografiaChange: (String) -> Unit,
    onGuardarClick: () -> Unit,
    onReintentarClick: () -> Unit,
    onCerrarSesionClick: () -> Unit,
    onVolverClick: () -> Unit
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color.White,
        contentColor = Color(0xFF222222),
        // PochotaApp gestiona las barras del sistema y el teclado.
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            Surface(color = Color(0xFFF4F4F4)) {
                Row(
                    Modifier.fillMaxWidth().heightIn(min = 56.dp).padding(horizontal = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onVolverClick) {
                        Icon(painterResource(R.drawable.icono_volver), "Volver",
                            Modifier.size(24.dp), tint = Color(0xFF222222))
                    }
                    Text("Pochota", fontSize = 20.sp, modifier = Modifier.padding(start = 8.dp))
                }
            }
        }
    ) { innerPadding ->
        Column(
            Modifier.fillMaxSize().padding(innerPadding).consumeWindowInsets(innerPadding)
                .verticalScroll(rememberScrollState()).padding(horizontal = 16.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Tu espacio", color = Color(0xFF216E4E), fontSize = 17.sp, fontWeight = FontWeight.Bold)
            Text("Mi perfil", fontSize = 32.sp, lineHeight = 38.sp, fontWeight = FontWeight.Bold)
            if (uiState.estaCargando) {
                Box(Modifier.fillMaxWidth().padding(24.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = Color(0xFF216E4E))
                }
            }
            uiState.errorCarga?.let {
                Text(it, color = Color(0xFFB3261E))
                TextButton(onClick = onReintentarClick, enabled = !uiState.estaCargando) {
                    Text("Reintentar", color = Color(0xFF216E4E))
                }
            }
            val perfil = uiState.perfil
            if (perfil != null) {
                Spacer(Modifier.height(12.dp))
                IdentidadPerfil(perfil)
                Spacer(Modifier.height(12.dp))
                Text("Biografía", fontSize = 17.sp)
                Text("Puedes editar tu biografía cuando quieras.",
                    color = Color(0xFF777777), fontSize = 16.sp, lineHeight = 22.sp)
                val error = uiState.errorBiografia ?: if (uiState.longitudBiografia > MAX_CARACTERES_BIOGRAFIA) {
                    "La biografía no puede superar los 250 caracteres."
                } else null
                OutlinedTextField(
                    value = uiState.biografia,
                    onValueChange = onBiografiaChange,
                    enabled = !uiState.estaGuardando && !uiState.estaCargando,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("Escribe algo sobre ti…") },
                    minLines = 3,
                    maxLines = 6,
                    shape = RoundedCornerShape(10.dp),
                    isError = error != null,
                    supportingText = {
                        Column {
                            error?.let { Text(it) }
                            Text("${uiState.longitudBiografia}/$MAX_CARACTERES_BIOGRAFIA",
                                modifier = Modifier.align(Alignment.End))
                        }
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF216E4E),
                        unfocusedBorderColor = Color(0xFFD6D6D6),
                        focusedTextColor = Color(0xFF222222),
                        unfocusedTextColor = Color(0xFF222222),
                        cursorColor = Color(0xFF216E4E)
                    )
                )
                uiState.errorGuardado?.let { Text(it, color = Color(0xFFB3261E)) }
                Button(
                    onClick = onGuardarClick,
                    enabled = uiState.puedeGuardar,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF216E4E),
                        contentColor = Color.White
                    )
                ) {
                    Text(if (uiState.estaGuardando) "Guardando…" else "Guardar cambios", fontSize = 17.sp)
                }
                if (uiState.cambiosGuardados) {
                    Text("Biografía guardada.", color = Color(0xFF216E4E))
                }
            } else if (!uiState.estaCargando && uiState.errorCarga == null) {
                Text("No hay información de tu perfil para mostrar.", color = Color(0xFF777777))
            }
            Spacer(Modifier.height(24.dp))
            OutlinedButton(
                onClick = onCerrarSesionClick,
                modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFB3261E))
            ) {
                Text("Cerrar sesión", fontSize = 17.sp)
            }
        }
    }
}

@Composable
private fun IdentidadPerfil(perfil: PerfilUsuarioUiState) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            Modifier.size(64.dp).clip(CircleShape).background(Color(0xFFD9E8D6)),
            contentAlignment = Alignment.Center
        ) {
            val foto = perfil.fotoDecodificada
            val recurso = perfil.fotoLocal
            val url = perfil.fotoUrl
            when {
                url != null -> AsyncImage(
                    model = url,
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                foto != null -> Image(foto, null, Modifier.fillMaxSize(), contentScale = ContentScale.Crop)
                recurso != null -> Image(painterResource(recurso), null, Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop)
                else -> Icon(painterResource(R.drawable.icono_perfil), null,
                    Modifier.size(44.dp), tint = Color(0xFF216E4E))
            }
        }
        Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Nombre de perfil", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(perfil.nombreUsuario, fontSize = 25.sp, lineHeight = 30.sp)
            Text("El nombre de perfil no se puede cambiar.",
                color = Color(0xFF777777), fontSize = 14.sp, lineHeight = 19.sp)
        }
    }
}
