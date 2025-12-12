package com.example.gatitosdb

import android.os.Bundle
import android.util.Log
import android.content.ContentValues
import android.provider.BaseColumns
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

/**
 *@author: Karly Albarrán
 */
class MainActivity : AppCompatActivity() {

    // Aquí guardo mi helper de la base de datos
    lateinit var dbHelper: BdGato

    /**
     * onCreate se ejecuta cuando abro la app.
     * Aquí hago todo: creo la UI y pruebo la base de datos.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Creo un layout simple programáticamente (sin XML)
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL

        val texto = TextView(this)
        texto.text = "Misuu" // Mensaje de bienvenida
        layout.addView(texto)

        // Asigno el layout a la pantalla
        setContentView(layout)

        // Inicializo mi base de datos
        dbHelper = BdGato(this)

        // Aquí pruebo todas las funciones con gatitos
        insertarGatito("Dobby", 2)
        insertarGatito("Caraota", 1)

        leerGatitos()

        actualizarGatito("Caraota", "Caraotica")

        leerGatitos()

        borrarGatito("Dobby")

        leerGatitos()
    }

    /**
     * Inserta un gatito en la base de datos.
     * @param nombre Nombre del gatito.
     * @param edad Edad del gatito.
     */
    fun insertarGatito(nombre: String, edad: Int) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE, nombre)
            put(Gatitos.GatitoEntry.COLUMN_NAME_EDAD, edad)
        }
        val newRowId = db.insert(Gatitos.GatitoEntry.TABLE_NAME, null, values)
        Log.d("DB_TEST", "Insertado gatito ID: $newRowId")
    }

    /**
     * Lee todos los gatitos de la base de datos y los imprime en Logcat.
     */
    fun leerGatitos() {
        val db = dbHelper.readableDatabase
        val projection = arrayOf(
            BaseColumns._ID,
            Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE,
            Gatitos.GatitoEntry.COLUMN_NAME_EDAD
        )

        val cursor = db.query(
            Gatitos.GatitoEntry.TABLE_NAME,
            projection,
            null,
            null,
            null,
            null,
            null
        )

        Log.d("DB_TEST", "Lista de Gatitos")
        with(cursor) {
            while (moveToNext()) {
                val id = getLong(getColumnIndexOrThrow(BaseColumns._ID))
                val nombre = getString(getColumnIndexOrThrow(Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE))
                val edad = getInt(getColumnIndexOrThrow(Gatitos.GatitoEntry.COLUMN_NAME_EDAD))
                Log.d("DB_TEST", "ID: $id | Nombre: $nombre | Edad: $edad")
            }
        }
        cursor.close()
    }

    /**
     * Actualiza el nombre de un gatito en la base de datos.
     * @param nombreViejo Nombre que quiero cambiar.
     * @param nombreNuevo Nuevo nombre que le pongo.
     */
    fun actualizarGatito(nombreViejo: String, nombreNuevo: String) {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE, nombreNuevo)
        }
        val selection = "${Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE} LIKE ?"
        val selectionArgs = arrayOf(nombreViejo)

        val count = db.update(
            Gatitos.GatitoEntry.TABLE_NAME,
            values,
            selection,
            selectionArgs
        )
        Log.d("DB_TEST", "Gatitos actualizados: $count")
    }

    /**
     * Borra un gatito de la base de datos según su nombre.
     * @param nombre Nombre del gatito que quiero borrar.
     */
    fun borrarGatito(nombre: String) {
        val db = dbHelper.writableDatabase
        val selection = "${Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE} LIKE ?"
        val selectionArgs = arrayOf(nombre)

        val deletedRows = db.delete(
            Gatitos.GatitoEntry.TABLE_NAME,
            selection,
            selectionArgs
        )
        Log.d("DB_TEST", "Gatitos borrados: $deletedRows")
    }

    /**
     * Cierro la base de datos cuando la app se destruye para no dejarla abierta.
     */
    override fun onDestroy() {
        dbHelper.close()
        super.onDestroy()
    }
}
