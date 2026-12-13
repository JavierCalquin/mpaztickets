package com.example.mpaztickets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.mpaztickets.data.UsuarioRepository
import com.example.mpaztickets.ui.RecuperarScreen
import com.example.mpaztickets.ui.UsuarioViewModel
import com.example.mpaztickets.ui.UsuarioViewModelFactory
import com.example.mpaztickets.ui.theme.MpazticketsTheme

class RecuperarActivity : ComponentActivity() {

    private val usuarioViewModel: UsuarioViewModel by viewModels {
        UsuarioViewModelFactory(UsuarioRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MpazticketsTheme {
                RecuperarScreen(
                    viewModel = usuarioViewModel,
                    onVolver = { finish() }
                )
            }
        }
    }
}