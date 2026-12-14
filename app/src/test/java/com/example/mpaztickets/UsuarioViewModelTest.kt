package com.example.mpaztickets

import com.example.mpaztickets.data.Usuario
import com.example.mpaztickets.data.UsuarioRepository
import com.example.mpaztickets.ui.UsuarioViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class UsuarioViewModelTest {

    private fun crearViewModel(fake: FakeUsuarioApi = FakeUsuarioApi()): UsuarioViewModel {
        fake.usuarios.add(Usuario(1, "Ana Soto", "ana@correo.cl", "ana123", "Usuario"))
        fake.usuarios.add(Usuario(2, "Maria Flores", "maria@correo.cl", "maria123", "Responsable"))
        return UsuarioViewModel(UsuarioRepository(fake))
    }

    @Test
    fun registrarUsuarioDevuelveTrue() = runBlocking {
        val viewModel = crearViewModel()

        assertTrue(viewModel.registrarUsuario("Luis Perez", "luis@correo.cl", "luis123", "Supervisor"))
    }

    @Test
    fun iniciarSesionGuardaElUsuarioActual() = runBlocking {
        val viewModel = crearViewModel()

        val exito = viewModel.iniciarSesion("ana@correo.cl", "ana123")

        assertTrue(exito)
        assertEquals("Ana Soto", viewModel.usuarioActual.value?.nombre)
    }

    @Test
    fun iniciarSesionIncorrectoNoGuardaUsuario() = runBlocking {
        val viewModel = crearViewModel()

        val exito = viewModel.iniciarSesion("ana@correo.cl", "mala")

        assertFalse(exito)
        assertNull(viewModel.usuarioActual.value)
    }

    @Test
    fun cerrarSesionLimpiaElUsuarioActual() = runBlocking {
        val viewModel = crearViewModel()
        viewModel.iniciarSesion("ana@correo.cl", "ana123")

        viewModel.cerrarSesion()

        assertNull(viewModel.usuarioActual.value)
    }

    @Test
    fun recuperarContrasenaDevuelveTrue() = runBlocking {
        val viewModel = crearViewModel()

        assertTrue(viewModel.recuperarContrasena("maria@correo.cl", "nueva123"))
    }

    @Test
    fun actualizarPerfilCambiaElCorreo() = runBlocking {
        val fake = FakeUsuarioApi()
        val viewModel = crearViewModel(fake)

        val exito = viewModel.actualizarPerfil(1, "Ana Soto", "ana.nueva@correo.cl", "", "Usuario")

        assertTrue(exito)
        assertEquals("ana.nueva@correo.cl", fake.usuarios.first { it.id == 1 }.correo)
    }

    @Test
    fun listaResponsablesSoloTraeResponsables() = runBlocking {
        val viewModel = crearViewModel()

        assertEquals(listOf("Maria Flores"), viewModel.listaResponsables.first().map { it.nombre })
    }
}