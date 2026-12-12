package com.example.mpaztickets

import com.example.mpaztickets.data.Rol
import com.example.mpaztickets.data.Ticket
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RolTest {

    private fun ticket(id: Int, solicitante: String, responsable: String?) = Ticket(
        id = id,
        titulo = "Ticket $id",
        descripcion = "Descripcion de prueba",
        categoria = "Otra",
        ubicacion = "Oficina",
        solicitante = solicitante,
        responsable = responsable
    )

    private val tickets = listOf(
        ticket(1, "Ana", "Maria"),
        ticket(2, "Pedro", null),
        ticket(3, "Ana", null)
    )

    @Test
    fun desdeTextoReconoceLosCuatroRoles() {
        assertEquals(Rol.Admin, Rol.desdeTexto("Admin"))
        assertEquals(Rol.Responsable, Rol.desdeTexto("responsable"))
        assertEquals(Rol.Supervisor, Rol.desdeTexto("Supervisor"))
        assertEquals(Rol.Solicitante, Rol.desdeTexto("Usuario"))
    }

    @Test
    fun soloAdminPuedeEliminar() {
        assertTrue(Rol.Admin.puedeEliminar)
        assertFalse(Rol.Supervisor.puedeEliminar)
        assertFalse(Rol.Responsable.puedeEliminar)
        assertFalse(Rol.Solicitante.puedeEliminar)
    }

    @Test
    fun solicitanteSoloVeSusTickets() {
        val vistos = Rol.Solicitante.filtrarTickets(tickets, "Ana")
        assertEquals(listOf(1, 3), vistos.map { it.id })
    }

    @Test
    fun responsableSoloVeSusAsignados() {
        val vistos = Rol.Responsable.filtrarTickets(tickets, "Maria")
        assertEquals(listOf(1), vistos.map { it.id })
    }

    @Test
    fun supervisorVeTodosLosTickets() {
        assertEquals(3, Rol.Supervisor.filtrarTickets(tickets, "Luis").size)
    }
}