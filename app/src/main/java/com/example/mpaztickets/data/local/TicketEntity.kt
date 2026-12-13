package com.example.mpaztickets.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.mpaztickets.data.Ticket

@Entity(tableName = "tickets")
data class TicketEntity(
    @PrimaryKey val id: Int,
    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val ubicacion: String,
    val estado: String,
    val prioridad: String,
    val solicitante: String,
    val responsable: String?,
    val comentarios: String,
    val fechaCreacion: Long
) {
    fun aTicket() = Ticket(
        id = id,
        titulo = titulo,
        descripcion = descripcion,
        categoria = categoria,
        ubicacion = ubicacion,
        estado = estado,
        prioridad = prioridad,
        solicitante = solicitante,
        responsable = responsable,
        comentarios = comentarios,
        fechaCreacion = fechaCreacion
    )

    companion object {
        fun desdeTicket(t: Ticket) = TicketEntity(
            id = t.id,
            titulo = t.titulo,
            descripcion = t.descripcion,
            categoria = t.categoria,
            ubicacion = t.ubicacion,
            estado = t.estado,
            prioridad = t.prioridad,
            solicitante = t.solicitante,
            responsable = t.responsable,
            comentarios = t.comentarios,
            fechaCreacion = t.fechaCreacion
        )
    }
}