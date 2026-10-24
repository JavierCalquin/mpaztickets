package com.fabiancg.persistenciaroomsqlite

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.room.Room
import kotlinx.coroutines.launch

class EliminarPorEdadActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(50.dp)) {

                val db = Room.databaseBuilder(
                    applicationContext,
                    AppDatabase::class.java,
                    "personas.db"
                ).build()

                PantallaEliminar(db.personaDao())
            }
        }
    }
}

@Composable
fun PantallaEliminar(dao: PersonaDAO) {

    val scope = rememberCoroutineScope()
    val contexto = LocalContext.current // Necesario para el botón de volver

    var edad by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(
            value = edad,
            onValueChange = { edad = it },
            label = { Text("Edad a eliminar") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
        )


        Button(onClick = {
            val edadNumero = edad.toIntOrNull()

            if (edadNumero != null && edadNumero > 0) {
                scope.launch {
                    dao.eliminarPorEdad(edadNumero)
                    resultado = "Registros eliminados"
                    edad = ""
                }
            } else {
                resultado = "Ingrese una edad válida"
            }
        }) {
            Text("Eliminar")
        }

        Button(onClick = {
            val intent = Intent(contexto, MainActivity::class.java)
            contexto.startActivity(intent)
        }) {
            Text("volver")
        }

        Text(resultado)
    }
}