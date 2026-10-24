package com.fabiancg.persistenciaroomsqlite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room.Room
import com.fabiancg.persistenciaroomsqlite.ui.theme.PersistenciaRoomSQLiteTheme
import kotlinx.coroutines.launch
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Column(modifier = Modifier.padding(50.dp)) {

                // Crea o abre la base de datos personas.db.
                val db = Room.databaseBuilder(
                    applicationContext,
                    AppDatabase::class.java,
                    "personas.db"
                ).build()

                PantallaPersonas(db.personaDao())
            }
        }
    }
}

@Composable
fun PantallaPersonas(dao: PersonaDAO) {

    val contexto = LocalContext.current
    val scope = rememberCoroutineScope()

    var nombre by remember { mutableStateOf("") }
    var edad by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") }
        )

        TextField(
            value = edad,
            onValueChange = { edad = it },
            label = { Text("Edad") }
        )

        Button(onClick = {
            val edadNumero = edad.toIntOrNull()

            if (nombre.isNotBlank() && edadNumero != null && edadNumero > 0) {
                scope.launch {
                    // Inserta una persona en SQLite.
                    dao.insertar(Persona(nombre = nombre, edad = edadNumero))
                    resultado = "Persona guardada"
                }
            } else {
                resultado = "Ingrese datos válidos"
            }
        }) {
            Text("Guardar")
        }

        Button(onClick = {
            scope.launch {
                // Consulta todas las personas.
                val personas = dao.listar()

                // Convierte los resultados en texto.
                resultado = personas.joinToString("\n") {
                    "${it.nombre} - ${it.edad} años"
                }
            }
        }) {
            Text("Listar personas")
        }

        // BOTÓN ELIMINAR TODOS
        Button(onClick = {
            // Ejecuta una corrutina para no bloquear la interfaz.
            scope.launch {
                // Elimina todos los registros de la tabla.
                dao.eliminarTodos()

                // Limpia los campos de texto.
                nombre = ""
                edad = ""

                // Actualiza el mensaje en pantalla.
                resultado = "Todos los registros fueron eliminados"
            }

        }) {
            Text("Eliminar todos")
        }
        // Se muestran los datos recuperados
        Text(resultado)

        Button(onClick = {
            // IR A LA NUEVA PANTALLA
            val intent = android.content.Intent(contexto, EliminarPorEdadActivity::class.java)
            contexto.startActivity(intent)
        }) {
            Text("Ir a eliminar por edad")
        }
    }
}