package com.example.mpaztickets

import com.example.mpaztickets.data.Usuario
import com.example.mpaztickets.data.UsuarioRepository
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test


class UsuarioRepositoryTest {

    private fun crearApiConUsuarios(): FakeUsuarioApi {
        val fake = FakeUsuarioApi()
        fake.usuarios.add(Usuario(1, "Ana Soto", "ana@correo.cl", "ana123", "Usuario"))
        fake.usuarios.add(Usuario(2, "Maria Flores", "maria@correo.cl", "maria123", "Responsable"))
        return fake
    }

    @Test
    fun registrarUsuarioNuevoDevuelveTrue() = runBlocking {
        val fake = crearApiConUsuarios()
        val repository = UsuarioRepository(fake)

        val resultado = repository.registrarUsuario(Usuario(nombre = "Luis", correo = "luis@correo.cl", contrasena = "luis123", rol = "Usuario"))

        assertTrue(resultado)
        assertEquals(3, fake.usuarios.size)
    }

    @Test
    fun registrarCorreoRepetidoDevuelveFalse() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        val resultado = repository.registrarUsuario(Usuario(nombre = "Otra Ana", correo = "ana@correo.cl", contrasena = "otra123", rol = "Usuario"))

        assertFalse(resultado)
    }

    @Test
    fun iniciarSesionCorrectoDevuelveElUsuario() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        val usuario = repository.iniciarSesion("ana@correo.cl", "ana123")

        assertEquals("Ana Soto", usuario?.nombre)
    }

    @Test
    fun iniciarSesionConContrasenaMalaDevuelveNull() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        assertNull(repository.iniciarSesion("ana@correo.cl", "mala"))
    }

    @Test
    fun recuperarContrasenaCambiaLaContrasena() = runBlocking {
        val fake = crearApiConUsuarios()
        val repository = UsuarioRepository(fake)

        val resultado = repository.recuperarContrasena("ana@correo.cl", "nueva123")

        assertTrue(resultado)
        assertEquals("nueva123", fake.usuarios.first { it.id == 1 }.contrasena)
    }

    @Test
    fun recuperarContrasenaDeCorreoInexistenteDevuelveFalse() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        assertFalse(repository.recuperarContrasena("nadie@correo.cl", "nueva123"))
    }

    @Test
    fun buscarPorCorreoDevuelveElUsuario() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        assertEquals(2, repository.buscarPorCorreo("maria@correo.cl")?.id)
    }

    @Test
    fun actualizarUsuarioCambiaElCorreo() = runBlocking {
        val fake = crearApiConUsuarios()
        val repository = UsuarioRepository(fake)

        val resultado = repository.actualizarUsuario(Usuario(1, "Ana Soto", "ana.nueva@correo.cl", "", "Usuario"))

        assertTrue(resultado)
        assertEquals("ana.nueva@correo.cl", fake.usuarios.first { it.id == 1 }.correo)
        assertEquals("ana123", fake.usuarios.first { it.id == 1 }.contrasena)
    }

    @Test
    fun obtenerResponsablesSoloDevuelveResponsables() = runBlocking {
        val repository = UsuarioRepository(crearApiConUsuarios())

        val responsables = repository.obtenerResponsables().first()

        assertEquals(listOf("Maria Flores"), responsables.map { it.nombre })
    }

    @Test
    fun sinServidorObtenerResponsablesDevuelveListaVacia() = runBlocking {
        val fake = crearApiConUsuarios()
        fake.sinServidor = true
        val repository = UsuarioRepository(fake)

        assertTrue(repository.obtenerResponsables().first().isEmpty())
    }
}