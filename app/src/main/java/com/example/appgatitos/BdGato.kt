package com.example.gatitosdb

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.provider.BaseColumns

/**
 * Helper de la base de datos.
 * Creo y actualizo la tabla de gatitos.
 * @author: Karly Albarrán
 */
class BdGato(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    /**
     * Se ejecuta la primera vez que creo la base de datos.
     * Aquí creo la tabla de gatitos.
     */
    override fun onCreate(db: SQLiteDatabase) {
        val SQL_CREATE_ENTRIES =
            "CREATE TABLE ${Gatitos.GatitoEntry.TABLE_NAME} (" +
                    "${BaseColumns._ID} INTEGER PRIMARY KEY," +
                    "${Gatitos.GatitoEntry.COLUMN_NAME_NOMBRE} TEXT," +
                    "${Gatitos.GatitoEntry.COLUMN_NAME_EDAD} INTEGER)"
        db.execSQL(SQL_CREATE_ENTRIES)
    }

    /**
     * Si cambio de versión la base de datos, borro la tabla vieja y creo la nueva.
     */
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        val SQL_DELETE_ENTRIES =
            "DROP TABLE IF EXISTS ${Gatitos.GatitoEntry.TABLE_NAME}"
        db.execSQL(SQL_DELETE_ENTRIES)
        onCreate(db)
    }

    companion object {
        const val DATABASE_VERSION = 1      // Versión de la base de datos
        const val DATABASE_NAME = "Gatitos.db" // Nombre del archivo
    }
}
