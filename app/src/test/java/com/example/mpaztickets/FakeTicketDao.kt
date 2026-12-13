package com.example.mpaztickets

import com.example.mpaztickets.data.local.TicketDao
import com.example.mpaztickets.data.local.TicketEntity

//guarda en una lista en memoria en vez de una base real
class FakeTicketDao : TicketDao {

    val guardados = mutableListOf<TicketEntity>()

    override suspend fun obtenerTodos(): List<TicketEntity> =
        guardados.sortedByDescending { it.fechaCreacion }

    override suspend fun insertarTodos(tickets: List<TicketEntity>) {
        guardados.addAll(tickets)
    }

    override suspend fun borrarTodos() {
        guardados.clear()
    }
}