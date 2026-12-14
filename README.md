# MPAZ Ticket

Aplicación Android para reportar y gestionar incidencias (tickets) dentro de una institución, desarrollada para la asignatura DSY1105 (Duoc UC).

## Integrantes

- Javier Calquin
- Steven Peralta

## Repositorios (código fuente)

| Componente | Repositorio |
|---|---|
| App Android | https://github.com/JavierCalquin/mpaztickets |
| Microservicios (Spring Boot) | https://github.com/JavierCalquin/mpaztickets-backend |

## Tablero Trello

https://trello.com/invite/b/6ae16b3952a3171159b73c04/ATTId5f6450b3e597b616efea983d5111d219E2B3E9B/mpaz-ticket

## Funcionalidades

- Inicio de sesión, registro, recuperación de contraseña y edición de perfil.
- 4 roles con permisos distintos, implementados con herencia y polimorfismo (`data/Rol.kt`):

| Rol | Ve | Crea | Asigna | Cambia estado | Elimina |
|---|---|---|---|---|---|
| Usuario (solicitante) | Sus tickets | Sí | No | No | No |
| Responsable | Sus asignados | No | No | Sí | No |
| Supervisor | Todos | No | No | Sí | No |
| Admin | Todos | Sí | Sí | No | Sí |

- CRUD de tickets, asignación de responsable, cambio de estado y orden por prioridad.
- Foto del problema con la cámara o la galería (recursos nativos con permiso de cámara).
- Persistencia local con Room: los tickets se guardan en el teléfono y se muestran sin conexión.
- Clima actual de Santiago desde la API externa Open-Meteo.
- Formularios con validaciones separadas de la UI (`validacion/Validaciones.kt`), con íconos y mensajes de error.
- Animaciones en listas, mensajes de error y transiciones entre pantallas.

## Arquitectura

- **App:** Kotlin, Jetpack Compose, Material Design 3, MVVM (ViewModel + StateFlow), Retrofit 2 con Gson, Room, Coil.
- **Backend:** dos microservicios Spring Boot con MySQL, cada uno con su propia base de datos.
- **Almacenamiento:** MySQL (externo) es la fuente oficial y compartida de los datos; Room (local) guarda una copia de los tickets en el teléfono para verlos sin conexión.

## Endpoints

### Propios: ms-usuarios (puerto 8081)

| Método | Ruta | Uso |
|---|---|---|
| POST | `/usuarios/registro` | Registrar usuario |
| POST | `/usuarios/login` | Iniciar sesión |
| PUT | `/usuarios/recuperar` | Recuperar contraseña |
| GET | `/usuarios` | Listar usuarios |
| GET | `/usuarios/rol/{rol}` | Listar por rol |
| GET | `/usuarios/{id}` | Obtener usuario |
| GET | `/usuarios/buscar?correo=` | Buscar por correo |
| PUT | `/usuarios/{id}` | Editar perfil |
| DELETE | `/usuarios/{id}` | Eliminar usuario |

### Propios: ms-tickets (puerto 8082)

| Método | Ruta | Uso |
|---|---|---|
| POST | `/tickets` | Crear ticket |
| GET | `/tickets` | Listar tickets |
| GET | `/tickets/{id}` | Obtener ticket |
| PUT | `/tickets/{id}` | Actualizar ticket |
| PUT | `/tickets/{id}/asignar` | Asignar responsable |
| PUT | `/tickets/{id}/estado` | Cambiar estado |
| DELETE | `/tickets/{id}` | Eliminar ticket |

### Externo: Open-Meteo

| Método | Ruta | Uso |
|---|---|---|
| GET | `https://api.open-meteo.com/v1/forecast?latitude=-33.45&longitude=-70.67&current_weather=true` | Clima actual de Santiago (sin API key) |

## Cómo ejecutar

1. Iniciar MySQL desde XAMPP. Las bases `mpaz_usuarios` y `mpaz_tickets` se crean solas.
2. Desde el repositorio del backend, levantar `ms-usuarios` (8081) y `ms-tickets` (8082).
3. Ver la IP del PC con `ipconfig` (Dirección IPv4) y ponerla en `app/src/main/java/com/example/mpaztickets/data/remote/RetrofitInstance.kt`, en `URL_USUARIOS` y `URL_TICKETS`.
4. Comprobar en el navegador que `http://IP:8081/usuarios` responde.
5. Abrir la app en Android Studio y ejecutarla en el emulador.

## Pruebas unitarias

57 pruebas con JUnit 4 en `app/src/test`, usando Fakes de las APIs y del DAO (sin servidor ni internet):
`ValidacionesTest`, `RolTest`, `TicketRepositoryTest`, `UsuarioRepositoryTest`, `TicketViewModelTest`, `UsuarioViewModelTest`, `ClimaRepositoryTest` y `ClimaViewModelTest`.

La cobertura de la lógica (ViewModels, Repositories, validaciones y roles) supera el 90% de las líneas.

<img src="docs/evidencias/tests-57.png" width="700">

<img src="docs/evidencias/cobertura.png" width="700">

## APK firmado

- APK: `apk/mpaz-ticket.apk`
- Keystore: `app/mpaz-release.jks` (alias `mpazkey`)
- Configuración de firma: `app/build.gradle.kts`, en `signingConfigs` y `buildTypes > release`.

<img src="docs/evidencias/apk-generado.png" width="500">

## Trabajo colaborativo

Cada funcionalidad se desarrolló en su propia rama y se integró a `master` con un pull request. El detalle de commits por persona está en la pestaña **Insights > Contributors** de cada repositorio.

| Integrante | Aportes principales |
|---|---|
| Javier Calquin | Integración Open-Meteo, roles con POO, recuperar contraseña, perfil, persistencia con Room, pruebas unitarias, identidad visual, APK firmado y documentación |
| Steven Peralta | Microservicio de usuarios, cifrado de contraseñas y primera generación del APK |

## Evidencias

<table>
  <tr>
    <td align="center"><img src="docs/evidencias/login.png" width="220"><br>Login</td>
    <td align="center"><img src="docs/evidencias/recuperar.png" width="220"><br>Recuperar contraseña</td>
    <td align="center"><img src="docs/evidencias/perfil.png" width="220"><br>Perfil</td>
  </tr>
  <tr>
    <td align="center"><img src="docs/evidencias/panel-supervisor.png" width="220"><br>Panel Supervisor</td>
    <td align="center"><img src="docs/evidencias/tickets-clima.png" width="220"><br>Tickets con clima</td>
    <td align="center"><img src="docs/evidencias/sin-conexion.png" width="220"><br>Sin conexión (Room)</td>
  </tr>
</table>