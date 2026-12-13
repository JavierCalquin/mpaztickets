package com.example.mpaztickets.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mpaztickets.ui.componentes.CampoTexto
import com.example.mpaztickets.validacion.validarConfirmacion
import com.example.mpaztickets.validacion.validarContrasena
import com.example.mpaztickets.validacion.validarCorreo
import kotlinx.coroutines.launch

@Composable
fun RecuperarScreen(
    viewModel: UsuarioViewModel,
    onVolver: () -> Unit
) {
    var correo by remember { mutableStateOf("") }
    var nuevaContrasena by remember { mutableStateOf("") }
    var confirmacion by remember { mutableStateOf("") }
    var intentoEnviar by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    val errorCorreo = validarCorreo(correo)
    val errorContrasena = validarContrasena(nuevaContrasena)
    val errorConfirmacion = validarConfirmacion(nuevaContrasena, confirmacion)
    val formularioValido = errorCorreo == null && errorContrasena == null && errorConfirmacion == null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "Recuperar contraseña", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Ingresa tu correo y tu nueva contraseña", style = MaterialTheme.typography.bodyMedium)

        Spacer(modifier = Modifier.height(24.dp))

        CampoTexto(
            valor = correo,
            onValorChange = { correo = it },
            etiqueta = "Correo electronico",
            error = errorCorreo,
            mostrarError = intentoEnviar
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            valor = nuevaContrasena,
            onValorChange = { nuevaContrasena = it },
            etiqueta = "Nueva contraseña",
            error = errorContrasena,
            mostrarError = intentoEnviar,
            esContrasena = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            valor = confirmacion,
            onValorChange = { confirmacion = it },
            etiqueta = "Repite la contraseña",
            error = errorConfirmacion,
            mostrarError = intentoEnviar,
            esContrasena = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                intentoEnviar = true
                if (formularioValido) {
                    coroutineScope.launch {
                        val exito = viewModel.recuperarContrasena(correo.trim(), nuevaContrasena)
                        if (exito) {
                            Toast.makeText(context, "Contraseña actualizada", Toast.LENGTH_SHORT).show()
                            onVolver()
                        } else {
                            Toast.makeText(context, "No existe una cuenta con ese correo", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cambiar contraseña")
        }

        TextButton(onClick = onVolver) {
            Text("Volver al inicio de sesion")
        }
    }
}