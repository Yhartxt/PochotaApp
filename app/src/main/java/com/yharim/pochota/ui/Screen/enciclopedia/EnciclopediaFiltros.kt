package com.yharim.pochota.ui.Screen.enciclopedia

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.yharim.pochota.R

@Composable
internal fun EnciclopediaFiltros(
    uiState: EnciclopediaUiState,
    onBusquedaChange: (String) -> Unit,
    onCategoriaChange: (Int?) -> Unit,
    modifier: Modifier = Modifier
) {
    var mostrarCategorias by remember { mutableStateOf(false) }
    val focusManager = LocalFocusManager.current
    val categoriaSeleccionada = uiState.categorias.firstOrNull {
        it.id == uiState.categoriaSeleccionadaId
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = uiState.busqueda,
            onValueChange = onBusquedaChange,
            modifier = Modifier
                .weight(1.2f)
                .semantics { contentDescription = "Buscar plantas por nombre común o científico" },
            placeholder = { Text("Buscar", fontSize = 16.sp) },
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.icono_buscar),
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
            },
            singleLine = true,
            textStyle = TextStyle(fontSize = 16.sp),
            shape = RoundedCornerShape(50),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
            keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedTextColor = Color(0xFF222222),
                unfocusedTextColor = Color(0xFF222222),
                focusedBorderColor = Color(0xFF216E4E),
                unfocusedBorderColor = Color(0xFFB9B9B9),
                cursorColor = Color(0xFF216E4E)
            )
        )

        Spacer(Modifier.width(12.dp))

        Box(modifier = Modifier.weight(1f)) {
            OutlinedButton(
                onClick = {
                    focusManager.clearFocus()
                    mostrarCategorias = true
                },
                enabled = uiState.categorias.isNotEmpty(),
                modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, Color(0xFFB9B9B9)),
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                colors = ButtonDefaults.outlinedButtonColors(
                    containerColor = Color.White,
                    contentColor = Color(0xFF444444),
                    disabledContainerColor = Color.White
                )
            ) {
                Text(
                    text = categoriaSeleccionada?.nombre ?: "Categorías",
                    fontSize = 14.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f)
                )
                Spacer(Modifier.width(4.dp))
                Icon(
                    painter = painterResource(R.drawable.icono_categorias),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
            }

            DropdownMenu(
                expanded = mostrarCategorias,
                onDismissRequest = { mostrarCategorias = false }
            ) {
                DropdownMenuItem(
                    text = {
                        Text(
                            "Todas las categorías",
                            fontWeight = if (uiState.categoriaSeleccionadaId == null) {
                                FontWeight.Bold
                            } else {
                                FontWeight.Normal
                            }
                        )
                    },
                    onClick = {
                        onCategoriaChange(null)
                        mostrarCategorias = false
                    }
                )
                uiState.categorias.forEach { categoria ->
                    DropdownMenuItem(
                        text = {
                            Text(
                                categoria.nombre,
                                fontWeight = if (categoria.id == uiState.categoriaSeleccionadaId) {
                                    FontWeight.Bold
                                } else {
                                    FontWeight.Normal
                                }
                            )
                        },
                        onClick = {
                            onCategoriaChange(categoria.id)
                            mostrarCategorias = false
                        }
                    )
                }
            }
        }
    }
}
