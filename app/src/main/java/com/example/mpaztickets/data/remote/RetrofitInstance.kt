package com.example.mpaztickets.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {
    private const val URL_USUARIOS = "http://192.168.100.9:8081/"
    private const val URL_TICKETS = "http://192.168.100.9:8082/"
//reemplazar ip

    //http://localhost:8081/
    //http://localhost:8082/

    private fun retrofit(baseUrl: String) = Retrofit.Builder()
        .baseUrl(baseUrl)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val usuarios: UsuarioApi by lazy { retrofit(URL_USUARIOS).create(UsuarioApi::class.java) }
    val tickets: TicketApi by lazy { retrofit(URL_TICKETS).create(TicketApi::class.java) }
}
