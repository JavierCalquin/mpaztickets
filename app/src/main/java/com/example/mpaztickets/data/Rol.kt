package com.example.mpaztickets.data


sealed class Rol(val nombre: String) {

    abstract val titulo: String

    open val puedeCrearTickets: Boolean = false
    open val puedeAsignar: Boolean = false
    open val puedeCambiarEstado: Boolean = false
    open val puedeEliminar: Boolean = false
    open val puedeOrdenarPorPrioridad: Boolean = false

    // Cada rol decide qué tickets puede ver
    abstract fun filtrarTickets(tickets: List<Ticket>, nombreUsuario: String): List<Ticket>

    object Solicitante : Rol("Usuario") {
        override val titulo = "Problemas registrados"
        override val puedeCrearTickets = true

        override fun filtrarTickets(tickets: List<Ticket>, nombreUsuario: String) =
            tickets.filter { it.solicitante == nombreUsuario }
    }

    object Responsable : Rol("Responsable") {
        override val titulo = "Mis Casos Asignados"
        override val puedeCambiarEstado = true
        override val puedeOrdenarPorPrioridad = true

        override fun filtrarTickets(tickets: List<Ticket>, nombreUsuario: String) =
            tickets.filter { it.responsable == nombreUsuario }
    }

    object Supervisor : Rol("Supervisor") {
        override val titulo = "Panel de Supervision"
        override val puedeCambiarEstado = true
        override val puedeOrdenarPorPrioridad = true

        override fun filtrarTickets(tickets: List<Ticket>, nombreUsuario: String) = tickets
    }

    object Admin : Rol("Admin") {
        override val titulo = "Panel de Administracion"
        override val puedeCrearTickets = true
        override val puedeAsignar = true
        override val puedeEliminar = true
        override val puedeOrdenarPorPrioridad = true

        override fun filtrarTickets(tickets: List<Ticket>, nombreUsuario: String) = tickets
    }

    companion object {
        val todos: List<Rol>
            get() = listOf(Solicitante, Responsable, Supervisor, Admin)

        fun desdeTexto(texto: String): Rol = when (texto.lowercase().trim()) {
            "admin", "administrador" -> Admin
            "responsable" -> Responsable
            "supervisor" -> Supervisor
            else -> Solicitante
        }
    }
}