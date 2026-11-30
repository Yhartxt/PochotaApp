package com.yharim.pochota.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.layout.Column
import com.yharim.pochota.R

@Composable
fun InicioTopBar(
    onNotificacionesClick: () -> Unit,
    onPerfilClick: () -> Unit
) {
    Surface(color = Color(0xFFEBEBEB), contentColor = Color(0xFF222222)) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 56.dp)
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Espacio del logotipo provisional que aparece en el diseño.
                Box(Modifier.size(24.dp).background(Color(0xFFD9D9D9)))
                Text(
                    text = "Pochota",
                    color = Color(0xFF184D3B),
                    fontSize = 20.sp,
                    modifier = Modifier.weight(1f).padding(start = 12.dp)
                )
                IconButton(onClick = onNotificacionesClick) {
                    Icon(
                        painter = painterResource(R.drawable.icono_notificaciones),
                        contentDescription = "Abrir notificaciones",
                        modifier = Modifier.size(24.dp)
                    )
                }
                IconButton(onClick = onPerfilClick) {
                    Icon(
                        painter = painterResource(R.drawable.icono_perfil),
                        contentDescription = "Abrir perfil",
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFD9E8DA))
                            .padding(5.dp),
                        tint = Color(0xFF184D3B)
                    )
                }
            }
            HorizontalDivider(color = Color(0xFF999999))
        }
    }
}
