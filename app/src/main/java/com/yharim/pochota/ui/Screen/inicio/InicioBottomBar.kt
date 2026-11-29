package com.yharim.pochota.ui.Screen.inicio

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.yharim.pochota.R
import com.yharim.pochota.ui.components.DestinoPrincipal

@Composable
fun InicioBottomBar(
    destinoActual: DestinoPrincipal,
    onInicioClick: () -> Unit,
    onBitacoraClick: () -> Unit,
    onEnciclopediaClick: () -> Unit,
    onFavoritosClick: () -> Unit,
    onComunidadClick: () -> Unit
) {
    NavigationBar(
        modifier = Modifier.height(64.dp),
        containerColor = Color(0xFFEBEBEB),
        windowInsets = WindowInsets(0, 0, 0, 0)
    ) {
        DestinoInferior(
            R.drawable.icono_casita, "Inicio",
            destinoActual == DestinoPrincipal.INICIO, onInicioClick
        )
        DestinoInferior(
            R.drawable.icono_bitacora, "Bitácora",
            destinoActual == DestinoPrincipal.BITACORA, onBitacoraClick
        )
        DestinoInferior(
            R.drawable.icono_enciclopedia, "Enciclopedia",
            destinoActual == DestinoPrincipal.ENCICLOPEDIA, onEnciclopediaClick
        )
        DestinoInferior(
            R.drawable.icono_favoritos, "Favoritos",
            destinoActual == DestinoPrincipal.FAVORITOS, onFavoritosClick
        )
        DestinoInferior(
            R.drawable.icono_comunidad, "Comunidad",
            destinoActual == DestinoPrincipal.COMUNIDAD, onComunidadClick
        )
    }
}

@Composable
private fun RowScope.DestinoInferior(
    @DrawableRes icono: Int,
    descripcion: String,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    NavigationBarItem(
        selected = seleccionado,
        onClick = onClick,
        icon = {
            Icon(
                painter = painterResource(icono),
                contentDescription = descripcion,
                modifier = Modifier.size(28.dp)
            )
        },
        colors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color(0xFF216E4E),
            unselectedIconColor = Color(0xFF222222),
            indicatorColor = Color.Transparent
        )
    )
}
