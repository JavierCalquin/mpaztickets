package com.example.mpaztickets.data.remote

import com.example.mpaztickets.data.Ticket
import com.example.mpaztickets.data.Usuario
import retrofit2.Response
import retrofit2.http.*

data class LoginRequest(val correo: String, val contrasena: String)
data class AsignarRequest(val responsable: String)
data class EstadoRequest(val estado: String, val comentarios: String?)

data class RecuperarRequest(val correo: String, val nuevaContrasena: String)

interface UsuarioApi {
    @POST("usuarios/registro") suspend fun registrar(@Body u: Usuario): Usuario
    @POST("usuarios/login") suspend fun login(@Body r: LoginRequest): Usuario
    @PUT("usuarios/recuperar") suspend fun recuperar(@Body r: RecuperarRequest): Usuario
    @GET("usuarios") suspend fun listar(): List<Usuario>
    @GET("usuarios/rol/{rol}") suspend fun listarPorRol(@Path("rol") rol: String): List<Usuario>
    @GET("usuarios/{id}") suspend fun obtener(@Path("id") id: Int): Usuario
    @GET("usuarios/buscar") suspend fun buscarPorCorreo(@Query("correo") correo: String): Usuario
    @PUT("usuarios/{id}") suspend fun actualizar(@Path("id") id: Int, @Body u: Usuario): Usuario
    @DELETE("usuarios/{id}") suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}

interface TicketApi {
    @POST("tickets") suspend fun crear(@Body t: Ticket): Ticket
    @GET("tickets") suspend fun listar(
        @Query("solicitante") solicitante: String? = null,
        @Query("responsable") responsable: String? = null
    ): List<Ticket>
    @GET("tickets/{id}") suspend fun obtener(@Path("id") id: Int): Ticket
    @PUT("tickets/{id}") suspend fun actualizar(@Path("id") id: Int, @Body t: Ticket): Ticket
    @PUT("tickets/{id}/asignar") suspend fun asignar(@Path("id") id: Int, @Body r: AsignarRequest): Ticket
    @PUT("tickets/{id}/estado") suspend fun cambiarEstado(@Path("id") id: Int, @Body r: EstadoRequest): Ticket
    @DELETE("tickets/{id}") suspend fun eliminar(@Path("id") id: Int): Response<Unit>
}