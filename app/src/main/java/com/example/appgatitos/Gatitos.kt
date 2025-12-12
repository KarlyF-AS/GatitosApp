package com.example.gatitosdb

import android.provider.BaseColumns
/**
 * Estructura de la tabla.
 * Así sé los nombres de columnas y la tabla en todo el proyecto.
 */
object Gatitos {

    object GatitoEntry : BaseColumns {
        const val TABLE_NAME = "gatos"
        const val COLUMN_NAME_NOMBRE = "nombre"
        const val COLUMN_NAME_EDAD = "edad"
    }
}
