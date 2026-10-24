package com.example.mpaztickets.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "tickets")
data class Ticket (

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val titulo: String,
    val descripcion: String,
    val categoria: String,
    val ubicacion: String,
    val estado: String = "Pendiente",
    val prioridad: String = "Normal",
    val solicitante: String,
    val responsable: String? = null,
    val comentarios: String = "",
    val fechaCreacion: Long = System.currentTimeMillis(),
    val fotoProblema: String? = null
)