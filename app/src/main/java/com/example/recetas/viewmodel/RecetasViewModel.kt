package com.example.recetas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.recetas.data.Receta
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class RecetasViewModel : ViewModel() {

    private val _recetas = MutableStateFlow(getRecetas())
    val recetas: StateFlow<List<Receta>> = _recetas.asStateFlow()

    private val _recetaSeleccionada = MutableStateFlow<Receta?>(null)
    val recetaSeleccionada: StateFlow<Receta?> = _recetaSeleccionada.asStateFlow()

    fun seleccionarReceta(receta: Receta) {
        viewModelScope.launch {
            _recetaSeleccionada.emit(receta)
        }
    }

    fun getRecetaById(id: Int): Receta? {
        return _recetas.value.find { it.id == id }
    }

    private fun getRecetas(): List<Receta> {
        return listOf(
            Receta(
                id = 1,
                nombre = "Spaghetti Carbonara",
                descripcion = "Un clásico italiano con huevo, queso pecorino, panceta y pimienta negra.",
                ingredientes = listOf(
                    "400g de spaghetti",
                    "150g de panceta",
                    "3 huevos",
                    "50g de queso pecorino",
                    "Pimienta negra",
                    "Sal"
                ),
                pasos = listOf(
                    "Cocinar la pasta en agua con sal",
                    "Freír la panceta hasta que esté crujiente",
                    "Batir los huevos con el queso",
                    "Mezclar todo y servir con pimienta"
                ),
                tiempoPrep = "20 min",
                dificultad = "Media"
            ),
            Receta(
                id = 2,
                nombre = "Tacos al Pastor",
                descripcion = "Tacos mexicanos con carne de cerdo marinada, piña y cilantro.",
                ingredientes = listOf(
                    "500g de carne de cerdo",
                    "Piña",
                    "Cebolla",
                    "Cilantro",
                    "Salsa roja",
                    "Tortillas de maíz"
                ),
                pasos = listOf(
                    "Marinar la carne con especias",
                    "Cocinar la carne en el comal",
                    "Calentar las tortillas",
                    "Servir con piña, cebolla y cilantro"
                ),
                tiempoPrep = "45 min",
                dificultad = "Media"
            ),
            Receta(
                id = 3,
                nombre = "Ensalada César",
                descripcion = "Ensalada fresca con pollo, lechuga romana, crutones y aderezo César.",
                ingredientes = listOf(
                    "Lechuga romana",
                    "Pechuga de pollo",
                    "Crutones",
                    "Queso parmesano",
                    "Aderezo César"
                ),
                pasos = listOf(
                    "Lavar y cortar la lechuga",
                    "Cocinar y cortar el pollo",
                    "Mezclar todos los ingredientes",
                    "Agregar el aderezo"
                ),
                tiempoPrep = "25 min",
                dificultad = "Baja"
            ),
            Receta(
                id = 4,
                nombre = "Sushi Roll",
                descripcion = "Rollos de sushi con salmón, aguacate y pepino.",
                ingredientes = listOf(
                    "Arroz para sushi",
                    "Salmón",
                    "Aguacate",
                    "Pepino",
                    "Alga nori",
                    "Salsa de soja"
                ),
                pasos = listOf(
                    "Cocinar el arroz con vinagre",
                    "Cortar el salmón en tiras",
                    "Extender el arroz en el alga",
                    "Agregar los ingredientes y enrollar",
                    "Cortar en rodajas"
                ),
                tiempoPrep = "60 min",
                dificultad = "Alta"
            ),
            Receta(
                id = 5,
                nombre = "Paella Valenciana",
                descripcion = "Paella con pollo, conejo y verduras, típica de España.",
                ingredientes = listOf(
                    "Arroz",
                    "Pollo",
                    "Conejo",
                    "Judías verdes",
                    "Garrofó",
                    "Azafrán",
                    "Caldo de pollo"
                ),
                pasos = listOf(
                    "Sofreír la carne",
                    "Agregar las verduras",
                    "Añadir el arroz y el caldo",
                    "Cocinar a fuego lento"
                ),
                tiempoPrep = "50 min",
                dificultad = "Media"
            )
        )
    }
}