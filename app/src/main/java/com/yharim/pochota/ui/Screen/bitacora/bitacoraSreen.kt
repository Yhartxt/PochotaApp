package com.yharim.pochota.ui.Screen.bitacora

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal
import com.yharim.pochota.ui.components.PochotaScaffold

private val VerdeBitacora = Color(0xFF216E4E)
private val FondoFormulario = Color(0xFFFFF8F8)

/**
 * Formulario de una anotación privada. La escritura solo comunica cambios de estado.
 * TODO(API): conectar el estado del ViewModel desde la navegación. Las solicitudes
 * y sus resultados pertenecen al ViewModel/Repository, no a este composable.
 */
@Composable
fun BitacoraScreen(
    uiState: BitacoraUiState,
    onAnotacionChange: (String) -> Unit,
    onAgregarImagenesClick: () -> Unit,
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit,
    onInicioClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    PochotaScaffold(
        destinoActual = DestinoPrincipal.BITACORA,
        onNotificacionesClick = onNotificacionesClick,
        onPerfilClick = onPerfilClick,
        onInicioClick = onInicioClick,
        onBitacoraClick = { /* La pestaña de bitácora ya está abierta. */ },
        onEnciclopediaClick = onEnciclopediaClick,
        onFavoritosClick = onFavoritosClick,
        onComunidadClick = onComunidadClick
    ) { innerPadding ->
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        ) {
            // Se reduce al abrir el teclado. Con poco espacio, el formulario se desplaza.
            val alturaEditor = (maxHeight - 256.dp).coerceAtLeast(220.dp)

            Image(
                // El archivo del proyecto se llama "fonodo_bitacora.png".
                painter = painterResource(R.drawable.fonodo_bitacora),
                contentDescription = null,
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 16.dp, end = 16.dp, top = 18.dp, bottom = 48.dp)
            ) {
                EncabezadoBitacora()
                Spacer(Modifier.height(48.dp))

                OutlinedTextField(
                    value = uiState.anotacion,
                    onValueChange = onAnotacionChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(alturaEditor)
                        .semantics { contentDescription = "Anotación de bitácora" },
                    placeholder = {
                        Text(
                            text = "Escribe aquí lo que has hecho hoy...",
                            fontSize = 16.sp,
                            lineHeight = 24.sp
                        )
                    },
                    textStyle = TextStyle(fontSize = 16.sp, lineHeight = 24.sp),
                    keyboardOptions = KeyboardOptions(
                        capitalization = KeyboardCapitalization.Sentences
                    ),
                    singleLine = false,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedTextColor = Color(0xFF222222),
                        unfocusedTextColor = Color(0xFF222222),
                        focusedContainerColor = FondoFormulario,
                        unfocusedContainerColor = FondoFormulario,
                        focusedBorderColor = VerdeBitacora,
                        unfocusedBorderColor = Color(0xFFD8D8D8),
                        focusedPlaceholderColor = Color(0xFF777777),
                        unfocusedPlaceholderColor = Color(0xFF777777),
                        cursorColor = VerdeBitacora
                    )
                )

                Spacer(Modifier.height(16.dp))

                // TODO(INTEGRACION): el contenedor abrirá el selector de imágenes y pasará
                // la selección al ViewModel. El botón solo emite el evento.
                // TODO(API): subir los archivos mediante el Repository cuando esté
                // confirmado el contrato de imágenes de bitácora; no enviar un URI local
                // como si fuera una URL remota ni simular una subida exitosa.
                Button(
                    onClick = onAgregarImagenesClick,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp),
                    shape = RoundedCornerShape(8.dp),
                    border = BorderStroke(1.dp, VerdeBitacora),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFD9E8D5),
                        contentColor = Color(0xFF222222)
                    )
                ) {
                    Icon(
                        painter = painterResource(R.drawable.icono_imagen),
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(Modifier.width(10.dp))
                    Text("Agregar imágenes", fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
private fun EncabezadoBitacora() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = FondoFormulario,
        contentColor = Color(0xFF222222),
        shape = RoundedCornerShape(10.dp),
        border = BorderStroke(1.dp, Color(0xFF888888))
    ) {
        Column(modifier = Modifier.padding(horizontal = 6.dp, vertical = 6.dp)) {
            Text(
                text = "Mi bitácora",
                fontSize = 32.sp,
                lineHeight = 38.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Escribe lo que has hecho hoy con tus plantas.",
                color = VerdeBitacora,
                fontSize = 16.sp,
                lineHeight = 20.sp
            )
        }
    }
}
