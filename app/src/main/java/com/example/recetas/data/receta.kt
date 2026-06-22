package com.example.recetas.data

data class Receta(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val ingredientes: List<String>,
    val pasos: List<String>,
    val tiempoPrep: String,
    val dificultad: String,
    val imagen: Int = 0 // Opcional, si no tienes imágenes
)