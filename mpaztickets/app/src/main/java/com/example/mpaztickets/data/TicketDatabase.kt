package com.example.mpaztickets.data

import android.content.Context
import androidx.room3.Database
import androidx.room3.Room
import androidx.room3.RoomDatabase

import kotlin.jvm.Volatile;

@Database(entities = [Ticket::class], version = 1, exportSchema = false)
abstract class TicketDatabase : RoomDatabase() {

    abstract fun ticketDao(): TicketDAO

    companion object {
        @Volatile
        private var INSTANCE: TicketDatabase? = null

        fun getDatabase(context: Context): TicketDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                        context.applicationContext,
                        TicketDatabase::class.java,
                        "mpaz_tickets_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}