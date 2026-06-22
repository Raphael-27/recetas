package com.example.recetas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.recetas.screens.DetalleRecetaScreen
import com.example.recetas.screens.ListaRecetasScreen
import com.example.recetas.ui.theme.RecetasTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RecetasTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                ListaRecetasScreen(navController = navController)
            }

            composable(
                route = "detail/{recetaId}",
                arguments = listOf(
                    navArgument("recetaId") { type = NavType.IntType }
                )
            ) { backStackEntry ->
                val recetaId = backStackEntry.arguments?.getInt("recetaId") ?: 0
                DetalleRecetaScreen(
                    navController = navController,
                    recetaId = recetaId
                )
            }
        }
    }
}