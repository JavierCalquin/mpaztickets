package com.example.mpaztickets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.mpaztickets.data.UsuarioRepository
import com.example.mpaztickets.ui.PerfilScreen
import com.example.mpaztickets.ui.UsuarioViewModel
import com.example.mpaztickets.ui.UsuarioViewModelFactory
import com.example.mpaztickets.ui.theme.MpazticketsTheme
import com.example.mpaztickets.util.Sesion

class PerfilActivity : ComponentActivity() {

    private val usuarioViewModel: UsuarioViewModel by viewModels {
        UsuarioViewModelFactory(UsuarioRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MpazticketsTheme {
                PerfilScreen(
                    viewModel = usuarioViewModel,
                    idUsuario = Sesion.id(this),
                    nombreUsuario = Sesion.nombre(this) ?: "",
                    correoActual = Sesion.correo(this) ?: "",
                    rolUsuario = Sesion.rol(this) ?: "",
                    onPerfilActualizado = { nuevoCorreo ->
                        Sesion.actualizarCorreo(this, nuevoCorreo)
                        finish()
                    },
                    onVolver = { finish() }
                )
            }
        }
    }
}