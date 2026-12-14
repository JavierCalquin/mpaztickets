package com.example.mpaztickets.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.mpaztickets.ui.componentes.CampoTexto
import com.example.mpaztickets.validacion.validarConfirmacion
import com.example.mpaztickets.validacion.validarContrasenaOpcional
import com.example.mpaztickets.validacion.validarCorreo
import kotlinx.coroutines.launch

@Composable
fun PerfilScreen(
    viewModel: UsuarioViewModel,
    idUsuario: Int,
    nombreUsuario: String,
    correoActual: String,
    rolUsuario: String,
    onPerfilActualizado: (String) -> Unit,
    onVolver: () -> Unit
) {
    var correo by remember { mutableStateOf(correoActual) }
    var nuevaContrasena by remember { mutableStateOf("") }
    var confirmacion by remember { mutableStateOf("") }
    var intentoGuardar by remember { mutableStateOf(false) }

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    val errorCorreo = validarCorreo(correo)
    val errorContrasena = validarContrasenaOpcional(nuevaContrasena)
    val errorConfirmacion =
        if (nuevaContrasena.isEmpty() && confirmacion.isEmpty()) null
        else validarConfirmacion(nuevaContrasena, confirmacion)
    val formularioValido = errorCorreo == null && errorContrasena == null && errorConfirmacion == null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(text = "Mi perfil", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(text = "Nombre: $nombreUsuario", style = MaterialTheme.typography.bodyLarge)
                Text(
                    text = "Rol: $rolUsuario",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            valor = correo,
            onValorChange = { correo = it },
            etiqueta = "Correo electronico",
            error = errorCorreo,
            mostrarError = intentoGuardar
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            valor = nuevaContrasena,
            onValorChange = { nuevaContrasena = it },
            etiqueta = "Nueva contraseña (opcional)",
            error = errorContrasena,
            mostrarError = intentoGuardar,
            esContrasena = true
        )

        Spacer(modifier = Modifier.height(16.dp))

        CampoTexto(
            valor = confirmacion,
            onValorChange = { confirmacion = it },
            etiqueta = "Repite la nueva contraseña",
            error = errorConfirmacion,
            mostrarError = intentoGuardar,
            esContrasena = true
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                intentoGuardar = true
                if (formularioValido) {
                    coroutineScope.launch {
                        val exito = viewModel.actualizarPerfil(
                            idUsuario, nombreUsuario, correo.trim(), nuevaContrasena, rolUsuario
                        )
                        if (exito) {
                            Toast.makeText(context, "Perfil actualizado", Toast.LENGTH_SHORT).show()
                            onPerfilActualizado(correo.trim())
                        } else {
                            Toast.makeText(context, "No se pudo actualizar el perfil", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar cambios")
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(onClick = onVolver, modifier = Modifier.fillMaxWidth()) {
            Text("Volver")
        }
    }
}