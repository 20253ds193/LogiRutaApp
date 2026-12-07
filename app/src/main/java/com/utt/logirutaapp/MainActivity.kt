package com.utt.logirutaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LogiRutaPortalScreen()
                }
            }
        }
    }
}

@Composable
fun LogiRutaPortalScreen() {
    var modoApp by remember { mutableStateOf("Cliente") }
    var guia by remember { mutableStateOf("") }
    var estadoEntrega by remember { mutableStateOf("En camino - Ciudad de México") }
    var permisoUbicacion by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "LogiRuta - Sistema de Distribución",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )

        // Selector de módulo (Cliente vs Conductor)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(
                onClick = { modoApp = "Cliente" },
                modifier = Modifier.weight(1f)
            ) {
                Text("LogiRuta Cliente")
            }
            OutlinedButton(
                onClick = { modoApp = "Conductor" },
                modifier = Modifier.weight(1f)
            ) {
                Text("LogiRuta Conductor")
            }
        }

        HorizontalDivider()

        if (modoApp == "Cliente") {
            // SECCIÓN 1: LOGIRUTA CLIENTE (App Pública)
            Text("Módulo Público: Rastreo de Paquetes", fontWeight = FontWeight.Bold)
            OutlinedTextField(
                value = guia,
                onValueChange = { guia = it },
                label = { Text("Número de guía (ej. LR-2026)") },
                modifier = Modifier.fillMaxWidth()
            )
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Checkbox(
                    checked = permisoUbicacion,
                    onCheckedChange = { permisoUbicacion = it }
                )
                Text("Aceptar ubicación en segundo plano para alertas de entrega")
            }
            Button(
                onClick = { if (guia.isNotBlank()) estadoEntrega = "Guía $guia: Llega hoy 16:30 hrs" },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Rastrear Envío")
            }
            Text("Estatus actual: $estadoEntrega", fontWeight = FontWeight.Medium)
        } else {
            // SECCIÓN 2: LOGIRUTA CONDUCTOR (App Privada / Empresarial)
            Text("Módulo Corporativo: Repartidor Interno", fontWeight = FontWeight.Bold)
            Text("Unidad asignada: Van-04 | Ruta Centro")
            Button(
                onClick = { estadoEntrega = "Entregado con evidencia fotográfica" },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Confirmar Entrega y Subir Evidencia")
            }
            Text("Registro operativo: $estadoEntrega", fontWeight = FontWeight.Medium)
        }
    }
}