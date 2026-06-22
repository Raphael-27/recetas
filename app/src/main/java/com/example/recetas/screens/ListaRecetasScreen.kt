package com.example.recetas.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.recetas.data.Receta
import com.example.recetas.viewmodel.RecetasViewModel
import com.example.recetas.ui.theme.RecetasTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRecetasScreen(
    navController: NavController,
    viewModel: RecetasViewModel = viewModel()
) {
    val recetas by viewModel.recetas.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recetas") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(recetas) { receta ->
                TarjetaReceta(
                    receta = receta,
                    onClick = {
                        viewModel.seleccionarReceta(receta)
                        navController.navigate("detail/${receta.id}")
                    }
                )
            }
        }
    }
}

@Composable
fun TarjetaReceta(
    receta: Receta,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = receta.nombre,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = receta.descripcion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2
                )
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "⏱ ${receta.tiempoPrep}",
                        style = MaterialTheme.typography.bodySmall
                    )
                    Text(
                        text = "• ${receta.dificultad}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "→",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        }
    }
}

//  PREVIEW - Vista previa para diseño
@Preview(showBackground = true)
@Composable
fun PreviewListaRecetas() {
    RecetasTheme {
        ListaRecetasScreen(
            navController = rememberNavController()
        )
    }
}