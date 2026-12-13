package com.example.mpaztickets.data

import com.example.mpaztickets.data.remote.LoginRequest
import com.example.mpaztickets.data.remote.RetrofitInstance
import com.example.mpaztickets.data.remote.UsuarioApi
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import com.example.mpaztickets.data.remote.RecuperarRequest

class UsuarioRepository(
    private val api: UsuarioApi = RetrofitInstance.usuarios
) {

    suspend fun registrarUsuario(usuario: Usuario): Boolean {
        return try {
            api.registrar(usuario)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun iniciarSesion(correo: String, contrasena: String): Usuario? {
        return try {
            api.login(LoginRequest(correo, contrasena))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    suspend fun recuperarContrasena(correo: String, nuevaContrasena: String): Boolean {
        return try {
            api.recuperar(RecuperarRequest(correo, nuevaContrasena))
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    suspend fun buscarPorCorreo(correo: String): Usuario? {
        return try {
            api.buscarPorCorreo(correo)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
    }

    suspend fun actualizarUsuario(usuario: Usuario): Boolean {
        return try {
            api.actualizar(usuario.id, usuario)
            true
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    fun obtenerResponsables(): Flow<List<Usuario>> = flow {
        val lista = try {
            api.listarPorRol("Responsable")
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
        emit(lista)
    }
}