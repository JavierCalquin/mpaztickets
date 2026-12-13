package com.example.mpaztickets.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface TicketDao {

    @Query("SELECT * FROM tickets ORDER BY fechaCreacion DESC")
    suspend fun obtenerTodos(): List<TicketEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarTodos(tickets: List<TicketEntity>)

    @Query("DELETE FROM tickets")
    suspend fun borrarTodos()
}