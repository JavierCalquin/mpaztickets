package com.example.mpaztickets.util

import android.content.Context
import com.example.mpaztickets.data.Usuario

object Sesion {
    private fun prefs(c: Context) = c.getSharedPreferences("sesion", Context.MODE_PRIVATE)

    fun guardar(c: Context, usuario: Usuario) {
        prefs(c).edit()
            .putInt("id", usuario.id)
            .putString("nombre", usuario.nombre)
            .putString("correo", usuario.correo)
            .putString("rol", usuario.rol)
            .apply()
    }

    fun actualizarCorreo(c: Context, correo: String) {
        prefs(c).edit().putString("correo", correo).apply()
    }

    fun id(c: Context): Int = prefs(c).getInt("id", 0)
    fun nombre(c: Context): String? = prefs(c).getString("nombre", null)
    fun correo(c: Context): String? = prefs(c).getString("correo", null)
    fun rol(c: Context): String? = prefs(c).getString("rol", null)

    fun cerrar(c: Context) {
        prefs(c).edit().clear().apply()
    }
}