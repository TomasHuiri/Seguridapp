package com.example.seguridapp.data.model

enum class Categoria(val etiqueta: String) {
    INCENDIO("Incendio estructural"),
    ROBO("Robo en la vía pública"),
    SOSPECHOSO("Persona sospechosa"),
    ACCIDENTE("Accidente de tránsito"),
    VANDALISMO("Vandalismo"),
    OTRO("Otra situación");

    fun prioridadPredeterminada(): Prioridad = when (this) {
        INCENDIO, ROBO, ACCIDENTE -> Prioridad.ALTA
        SOSPECHOSO, VANDALISMO -> Prioridad.MEDIA
        OTRO -> Prioridad.BAJA
    }

    companion object {
        fun desde(nombre: String): Categoria =
            entries.firstOrNull { it.name == nombre } ?: OTRO
    }
}