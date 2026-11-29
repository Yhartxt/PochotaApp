package com.yharim.pochota.ui.Screen.bitacora

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.yharim.pochota.ui.theme.PochotaTheme

@Preview(name = "Bitácora · diseño", showBackground = true, widthDp = 402, heightDp = 930)
@Composable
fun BitacoraScreenPreview() {
    VistaPreviaBitacora()
}

@Preview(name = "Bitácora · compacta", showBackground = true, widthDp = 320, heightDp = 640)
@Composable
fun BitacoraCompactaPreview() {
    VistaPreviaBitacora()
}

@Preview(name = "Bitácora · poco espacio", showBackground = true, widthDp = 360, heightDp = 400)
@Composable
fun BitacoraPocoEspacioPreview() {
    VistaPreviaBitacora()
}

@Composable
private fun VistaPreviaBitacora() {
    // Estado exclusivo de la vista previa. Admite escritura en modo interactivo.
    // TODO(API): en la app real usar BitacoraViewModel.uiState y actualizarAnotacion.
    var estado by remember { mutableStateOf(BitacoraUiState()) }

    PochotaTheme(darkTheme = false) {
        BitacoraScreen(
            uiState = estado,
            onAnotacionChange = { estado = estado.copy(anotacion = it) },
            onAgregarImagenesClick = {},
            onNotificacionesClick = {},
            onPerfilClick = {},
            onInicioClick = {},
            onEnciclopediaClick = {},
            onFavoritosClick = {},
            onComunidadClick = {}
        )
    }
}
