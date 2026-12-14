package com.example.mpaztickets

import com.example.mpaztickets.data.Usuario
import com.example.mpaztickets.data.remote.LoginRequest
import com.example.mpaztickets.data.remote.RecuperarRequest
import com.example.mpaztickets.data.remote.UsuarioApi
import okhttp3.ResponseBody.Companion.toResponseBody
import retrofit2.Response
import java.io.IOException


class FakeUsuarioApi : UsuarioApi {

    val usuarios = mutableListOf<Usuario>()
    var sinServidor = false

    private fun revisarServidor() {
        if (sinServidor) throw IOException("Servidor apagado")
    }

    override suspend fun registrar(u: Usuario): Usuario {
        revisarServidor()
        if (usuarios.any { it.correo == u.correo }) throw IllegalStateException("Correo ya registrado")
        val nuevo = u.copy(id = usuarios.size + 1)
        usuarios.add(nuevo)
        return nuevo
    }

    override suspend fun login(r: LoginRequest): Usuario {
        revisarServidor()
        return usuarios.firstOrNull { it.correo == r.correo && it.contrasena == r.contrasena }
            ?: throw IllegalStateException("Credenciales invalidas")
    }

    override suspend fun recuperar(r: RecuperarRequest): Usuario {
        revisarServidor()
        val posicion = usuarios.indexOfFirst { it.correo == r.correo }
        if (posicion == -1) throw NoSuchElementException("Usuario no encontrado")
        usuarios[posicion] = usuarios[posicion].copy(contrasena = r.nuevaContrasena)
        return usuarios[posicion]
    }

    override suspend fun listar(): List<Usuario> {
        revisarServidor()
        return usuarios.toList()
    }

    override suspend fun listarPorRol(rol: String): List<Usuario> {
        revisarServidor()
        return usuarios.filter { it.rol.equals(rol, ignoreCase = true) }
    }

    override suspend fun obtener(id: Int): Usuario {
        revisarServidor()
        return usuarios.first { it.id == id }
    }

    override suspend fun buscarPorCorreo(correo: String): Usuario {
        revisarServidor()
        return usuarios.first { it.correo == correo }
    }

    override suspend fun actualizar(id: Int, u: Usuario): Usuario {
        revisarServidor()
        val posicion = usuarios.indexOfFirst { it.id == id }
        if (posicion == -1) throw NoSuchElementException("Usuario no encontrado")
        val contrasena = if (u.contrasena.isBlank()) usuarios[posicion].contrasena else u.contrasena
        usuarios[posicion] = u.copy(contrasena = contrasena)
        return usuarios[posicion]
    }

    override suspend fun eliminar(id: Int): Response<Unit> {
        revisarServidor()
        return if (usuarios.removeAll { it.id == id }) {
            Response.success(Unit)
        } else {
            Response.error(404, "".toResponseBody(null))
        }
    }
}