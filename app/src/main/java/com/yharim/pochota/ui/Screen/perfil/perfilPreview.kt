package com.yharim.pochota.ui.Screen.perfil

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.ui.theme.PochotaTheme

// SOLO PREVIEW: usuario ficticio, no es una sesión ni un registro de la API.
private val perfilEjemplo = PerfilUsuarioUiState(
    id = -1,
    nombreUsuario = "Caza_Covenat96",
    biografia = "Me gustan las plantas tropicales y aprender a cuidarlas. Aquí comparto lo que " +
        "descubro mientras veo crecer mi jardín."
)
private val estadoPerfilEjemplo = PerfilUiState(perfil = perfilEjemplo, biografia = perfilEjemplo.biografia)

@Preview(name = "Mi perfil", showBackground = true, widthDp = 402, heightDp = 874)
@Composable
fun PerfilPreview() {
    VistaPreviaPerfil()
}

@Preview(name = "Perfil · compacta y letra grande", showBackground = true, widthDp = 320, heightDp = 640, fontScale = 1.3f)
@Composable
fun PerfilCompactoPreview() {
    VistaPreviaPerfil(estadoPerfilEjemplo.copy(biografia = "Me encanta cuidar mi jardín."))
}

@Preview(name = "Perfil · límite de biografía", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PerfilLimitePreview() {
    VistaPreviaPerfil(estadoPerfilEjemplo.copy(biografia = "a".repeat(251)))
}

@Preview(name = "Perfil · error al guardar", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PerfilErrorPreview() {
    VistaPreviaPerfil(estadoPerfilEjemplo.copy(
        biografia = "Me encanta cuidar mi jardín.",
        errorGuardado = "No se pudieron guardar tus cambios. Inténtalo de nuevo."
    ))
}

@Preview(name = "Perfil · cargando", showBackground = true, widthDp = 360, heightDp = 800)
@Composable
fun PerfilCargandoPreview() {
    VistaPreviaPerfil(PerfilUiState(estaCargando = true))
}

@Composable
internal fun VistaPreviaPerfil(
    inicial: PerfilUiState = estadoPerfilEjemplo,
    onVolverClick: () -> Unit = {}
) {
    var estado by remember { mutableStateOf(inicial) }
    PochotaTheme(darkTheme = false) {
        PerfilScreen(
            uiState = estado,
            onBiografiaChange = {
                estado = estado.copy(biografia = it, errorBiografia = null,
                    errorGuardado = null, cambiosGuardados = false)
            },
            onGuardarClick = {
                // Simulación visual EN MEMORIA, exclusiva del preview; no guarda en servidor.
                if (estado.puedeGuardar) {
                    estado = estado.copy(
                        perfil = estado.perfil?.copy(biografia = estado.biografia),
                        cambiosGuardados = true
                    )
                }
            },
            onReintentarClick = {},
            onCerrarSesionClick = {},
            onVolverClick = onVolverClick
        )
    }
}
