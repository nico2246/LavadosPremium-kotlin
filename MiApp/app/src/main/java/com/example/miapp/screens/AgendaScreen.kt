@file:Suppress("DEPRECATION")

package com.example.miapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale
import com.example.miapp.components.SimpleTopBar


data class Servicio(val id: String, val nombre: String, val precio: Int)

@Composable
fun AgendaScreen(
    onBack: () -> Unit,
    onConfirm: (List<Servicio>, Int) -> Unit = { _, _ -> }
) {
    // catalogo de servicios
    // *******se envuelve en REMEMBER para que la lista no se reconstruya*******
    val servicios = remember {
        listOf(
            Servicio("ext", "Lavado exterior", 7000),
            Servicio("int", "Lavado interior", 8000),
            Servicio("full", "Lavado full", 14000),
            Servicio("enc", "Encerado", 6000),
            Servicio("tap", "Limpieza de tapiz", 12000)
        )
    }

    val seleccionados = remember { mutableStateListOf<String>() }

    // derivedStateOf recalcula el valor solo cuando cambian sus dependencias

    val total by remember {
        derivedStateOf {
            servicios
                .filter { it.id in seleccionados }
                .sumOf { it.precio }
        }
    }

    Scaffold(
        topBar = { SimpleTopBar(title = "Agendar", showBack = true, onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // titulo de la seccion de seleccion
            Text("Selecciona servicios", fontSize = 18.sp, fontWeight = FontWeight.SemiBold)

            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(servicios) { s ->

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .clickable {
                                if (s.id in seleccionados) seleccionados.remove(s.id)
                                else seleccionados.add(s.id)
                            }
                            .padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // onCheckedChange permite seleccionar/deseleccionar sin depender del click de la fila
                        Checkbox(
                            checked = s.id in seleccionados,
                            onCheckedChange = { checked ->
                                if (checked) {
                                    if (s.id !in seleccionados) seleccionados.add(s.id)
                                } else {
                                    seleccionados.remove(s.id)
                                }
                            }
                        )
                        Spacer(Modifier.width(12.dp))
                        //formateo en CLP.
                        Column(Modifier.weight(1f)) {
                            Text(s.nombre, fontWeight = FontWeight.Medium)
                            Text(
                                formatCLP(s.precio),       //precio como "$ 12.345"
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Fila con el total calculado
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Total", fontWeight = FontWeight.Bold)
                Text(formatCLP(total), fontWeight = FontWeight.Bold, fontSize = 20.sp)
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { seleccionados.clear() },     // limpia todos los servicios seleccionados
                    modifier = Modifier.weight(1f)
                ) { Text("Limpiar") }

                Button(
                    onClick = {
                        val seleccion = servicios.filter { it.id in seleccionados }
                        onConfirm(seleccion, total)
                    },
                    enabled = seleccionados.isNotEmpty(),
                    modifier = Modifier.weight(1f)
                ) { Text("Confirmar") }
            }
        }
    }
}

// funcion de formateo $$
private fun formatCLP(monto: Int): String =
    "$ " + String.format(Locale("es", "CL"), "%,d", monto)