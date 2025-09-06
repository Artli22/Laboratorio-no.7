package com.limaa.laboratoriono7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.limaa.laboratoriono7.ui.theme.LaboratorioNo7Theme

enum class TipoNotificacion { INFORMATIVA, CAPACITACION }

data class Notificacion(
    val titulo: String,
    val descripcion: String,
    val fecha: String,
    val tipo: TipoNotificacion
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaboratorioNo7Theme {
                Surface {
                    VistaNotificaciones()
                }
            }
        }
    }
}

@Composable
fun VistaNotificaciones() {
    var filtrar by remember { mutableStateOf<TipoNotificacion?>(null) }

    val notificaciones = listOf(
        Notificacion(
            "Nueva versión disponible",
            "La aplicación ha sido actualizada a v1.1.0. Ve a la PlayStore y actualizala!",
            "19 ago · 2:30 p.m.",
            TipoNotificacion.INFORMATIVA
        ),
        Notificacion(
            "Nueva capacitación",
            "El día Martes 21 de Agosto tendremos una nueva capacitación en el INTECAP, no faltes!",
            "15 ago · 3:00 p.m.",
            TipoNotificacion.CAPACITACION
        ),
        Notificacion(
            "¡Mañana capacitación de ICTA!",
            "No te olvides de asistir a esta capacitación mañana, a las 6pm, en el Intecap.",
            "05 ago · 11:30 a.m.",
            TipoNotificacion.CAPACITACION
        ),
        Notificacion(
            "Nueva versión disponible",
            "La aplicación ha sido actualizada a v1.0.2. Ve a la PlayStore y actualizala!",
            "19 jul · 2:30 p.m.",
            TipoNotificacion.INFORMATIVA
        )
    )

    val notificacionesFiltradas = filtrar?.let {
        notificaciones.filter { it.tipo == filtrar }
    } ?: notificaciones

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFEFF6E9))
            .padding(16.dp)
    ) {
        Text(
            text = "Tipos de Notificaciones",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button(
                onClick = {
                    filtrar = if (filtrar == TipoNotificacion.INFORMATIVA) null else TipoNotificacion.INFORMATIVA
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (filtrar == TipoNotificacion.INFORMATIVA) Color(0xFF1B5E20) else Color.LightGray
                ),
                shape = CircleShape
            ) {
                if (filtrar == TipoNotificacion.INFORMATIVA) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Seleccionado",
                        tint = Color.White,
                        modifier = Modifier.padding(end = 4.dp)
                    )
                }
                Text("Informativas", color = Color.White)
            }

            Button(
                onClick = {
                    filtrar = if (filtrar == TipoNotificacion.CAPACITACION) null else TipoNotificacion.CAPACITACION
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (filtrar == TipoNotificacion.CAPACITACION) Color(0xFF1B5E20) else Color.LightGray
                ),
                shape = CircleShape
            ) {
                if (filtrar == TipoNotificacion.CAPACITACION) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = "Seleccionado",
                        tint = Color.White,
                        modifier = Modifier.padding(end = 4.dp)
                    )
                }
                Text("Capacitaciones", color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(notificacionesFiltradas) { notificacion ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .padding(12.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        val icono = when (notificacion.tipo) {
                            TipoNotificacion.INFORMATIVA -> Icons.Filled.Notifications
                            TipoNotificacion.CAPACITACION -> Icons.Filled.DateRange
                        }

                        Icon(
                            imageVector = icono,
                            contentDescription = null,
                            tint = if (notificacion.tipo == TipoNotificacion.INFORMATIVA) Color.Yellow else Color.Blue,
                            modifier = Modifier
                                .size(32.dp)
                                .padding(end = 12.dp)
                        )

                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = notificacion.titulo,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Text(
                                text = notificacion.descripcion,
                                fontSize = 14.sp,
                                color = Color.DarkGray,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                            Text(
                                text = notificacion.fecha,
                                fontSize = 12.sp,
                                color = Color.Gray,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewNotificaciones() {
    LaboratorioNo7Theme {
        VistaNotificaciones()
    }
}

