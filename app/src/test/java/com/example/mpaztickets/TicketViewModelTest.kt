package com.example.mpaztickets

import com.example.mpaztickets.data.Ticket
import com.example.mpaztickets.data.TicketRepository
import com.example.mpaztickets.ui.TicketViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class TicketViewModelTest {

    private lateinit var fake: FakeTicketApi
    private lateinit var viewModel: TicketViewModel

    private fun crearTicket(
        id: Int,
        solicitante: String = "Ana",
        responsable: String? = null,
        prioridad: String = "Normal"
    ) = Ticket(
        id = id,
        titulo = "Ticket $id",
        descripcion = "Descripcion de prueba",
        categoria = "Otra",
        ubicacion = "Oficina",
        prioridad = prioridad,
        solicitante = solicitante,
        responsable = responsable
    )

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())
        fake = FakeTicketApi()
        fake.tickets.add(crearTicket(1, solicitante = "Ana", responsable = "Maria", prioridad = "Baja"))
        fake.tickets.add(crearTicket(2, solicitante = "Pedro", prioridad = "Alta"))
        viewModel = TicketViewModel(TicketRepository(fake))
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun alIniciarCargaLosTickets() = runTest {
        advanceUntilIdle()
        assertEquals(2, viewModel.todosLosTickets.first().size)
    }

    @Test
    fun insertarTicketAvisaQueSeGuardo() = runTest {
        var guardado = false

        viewModel.insertarTicket(crearTicket(0, solicitante = "Luis")) { guardado = it }
        advanceUntilIdle()

        assertTrue(guardado)
        assertEquals(3, fake.tickets.size)
    }

    @Test
    fun recargarTraeLosTicketsNuevos() = runTest {
        advanceUntilIdle()
        fake.tickets.add(crearTicket(3))

        viewModel.recargar()
        advanceUntilIdle()

        assertEquals(3, viewModel.todosLosTickets.first().size)
    }

    @Test
    fun eliminarTicketAvisaQueSeElimino() = runTest {
        var eliminado = false

        viewModel.eliminarTicket(1) { eliminado = it }
        advanceUntilIdle()

        assertTrue(eliminado)
        assertEquals(1, fake.tickets.size)
    }

    @Test
    fun actualizarTicketCambiaElEstado() = runTest {
        val ticket = fake.tickets.first { it.id == 2 }.copy(estado = "En Proceso")

        viewModel.actualizarTicket(ticket)
        advanceUntilIdle()

        assertEquals("En Proceso", fake.tickets.first { it.id == 2 }.estado)
    }

    @Test
    fun asignarResponsableDejaElTicketAsignado() = runTest {
        val ticket = fake.tickets.first { it.id == 2 }

        viewModel.asignarResponsableATicket(ticket, "Maria")
        advanceUntilIdle()

        val actualizado = fake.tickets.first { it.id == 2 }
        assertEquals("Maria", actualizado.responsable)
        assertEquals("Asignado", actualizado.estado)
    }

    @Test
    fun obtenerTicketPorIdDevuelveElTicket() = runTest {
        assertEquals("Ticket 2", viewModel.obtenerTicketPorId(2)?.titulo)
    }

    @Test
    fun obtenerTicketsPorSolicitanteFiltra() = runTest {
        advanceUntilIdle()
        assertEquals(listOf(1), viewModel.obtenerTicketsPorSolicitante("Ana").first().map { it.id })
    }

    @Test
    fun obtenerTicketsPorResponsableFiltra() = runTest {
        advanceUntilIdle()
        assertEquals(listOf(1), viewModel.obtenerTicketsPorResponsable("Maria").first().map { it.id })
    }

    @Test
    fun obtenerTicketsPorPrioridadOrdenaDeAltaABaja() = runTest {
        advanceUntilIdle()
        assertEquals(listOf(2, 1), viewModel.obtenerTicketsPorPrioridad().first().map { it.id })
    }

    @Test
    fun obtenerTicketsPorResponsableYPrioridadFiltraYOrdena() = runTest {
        advanceUntilIdle()
        assertEquals(listOf(1), viewModel.obtenerTicketsPorResponsableYPrioridad("Maria").first().map { it.id })
    }
}