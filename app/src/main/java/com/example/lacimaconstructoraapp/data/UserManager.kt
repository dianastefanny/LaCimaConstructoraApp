package com.example.lacimaconstructoraapp.data

import android.content.Context
import android.content.SharedPreferences

class UserManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("usuarios_locales", Context.MODE_PRIVATE)

    // Registrar usuario
    fun registrarUsuario(nombre: String, usuario: String, contrasena: String): Boolean {
        if (prefs.contains(usuario)) return false // Usuario ya existe

        val editor = prefs.edit()
        editor.putString(usuario, "$nombre|$contrasena")
        editor.apply()
        return true
    }

    // Validar login
    fun validarLogin(usuario: String, contrasena: String): Boolean {
        val datos = prefs.getString(usuario, null) ?: return false
        val partes = datos.split("|")
        return partes.size == 2 && partes[1] == contrasena
    }

    // Obtener nombre del usuario
    fun obtenerNombre(usuario: String): String? {
        val datos = prefs.getString(usuario, null) ?: return null
        return datos.split("|").firstOrNull()
    }
}