package com.example.miapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.miapp.components.SimpleTopBar
import com.example.miapp.data.UserRepo.registros


@Composable
fun HomeScreen(
    onLogout: () -> Unit,
    onGoAgendar: () -> Unit
) {
    val opciones = listOf("Perfil", "Ajustes", "Ayuda", "Acerca de")

    Scaffold(
        topBar = { SimpleTopBar(title = "Home", showBack = false, onBack = {}) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Bienvenido/a 👋", fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
            Text("Usuarios registrados: ${registros.size}") // conteo de usuarios registrados


            // grid con lista/botones para interactuar con el perfil en entrega próxima traidos desde
            // variable "opciones"
            LazyVerticalGrid(
                columns = GridCells.Adaptive(140.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f, fill = true)
            ) {
                items(opciones) { item ->
                    ElevatedCard(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(item)
                        }
                    }
                }
            }

            // NUEVO: botón para ir a la pantalla de Agenda
            Button(
                onClick = onGoAgendar,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Agendar servicio") }
            // Boton cerrar sesión
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth()
            ) { Text("Cerrar sesión") }
        }
    }
}