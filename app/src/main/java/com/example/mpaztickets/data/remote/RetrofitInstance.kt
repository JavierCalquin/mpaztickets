package com.example.mpaztickets.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val URL_USUARIOS = "http://10.0.2.2:8081/"
    private const val URL_TICKETS = "http://10.0.2.2:8082/"

    //http://localhost:8081/
    //http://localhost:8082/

    private fun retrofit(baseUrl: String) = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val usuarios: UsuarioApi by lazy { retrofit(URL_USUARIOS).create(UsuarioApi::class.java) }
    val tickets: TicketApi by lazy { retrofit(URL_TICKETS).create(TicketApi::class.java) }
}