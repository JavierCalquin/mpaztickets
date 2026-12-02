# MPAZ Tickets

Aplicación Android para la gestión de tickets de incidencias, desarrollada para la asignatura DSY1105 (Duoc UC).

## Repositorios

| Parte | Repositorio |
|---|---|
| App móvil (este repositorio) | https://github.com/JavierCalquin/mpaztickets |
| Microservicios Spring Boot | https://github.com/JavierCalquin/mpaztickets-backend |

## Integrantes

- Javier Calquin
- Steven Peralta

## Repositorios

| Componente | Repositorio |
|---|---|
| App Android | https://github.com/JavierCalquin/mpaztickets |
| Backend (microservicios Spring Boot) | https://github.com/JavierCalquin/mpaztickets-backend |

## Tablero Trello

https://trello.com/invite/b/6ae16b3952a3171159b73c04/ATTId5f6450b3e597b616efea983d5111d219E2B3E9B/mpaz-ticket

## Funcionalidades

- Inicio de sesión de usuarios con roles (solicitante, responsable y administrador).
- CRUD de tickets: crear, ver, editar y eliminar.
- Asignación de responsable y cambio de estado de un ticket.
- Ordenamiento de tickets por prioridad.
- Foto del problema desde la cámara o la galería.
- Clima actual de Santiago obtenido desde Open-Meteo.

## Arquitectura

- Android: Kotlin, Jetpack Compose, MVVM (ViewModel + StateFlow), Retrofit 2 con Gson, Coil.
- Backend: Spring Boot con dos microservicios: ms-usuarios (puerto 8081) y ms-tickets (puerto 8082), con base de datos MySQL.

## Clima (Open-Meteo)

La app consume https://api.open-meteo.com/v1/forecast con latitud -33.45 y longitud -70.67 (Santiago). No requiere API key. Se usa `ClimaRepository` y `ClimaViewModel`, y la tarjeta se muestra en la pantalla de tickets.

## Cómo ejecutar

1. Iniciar MySQL desde XAMPP.
2. Levantar ms-usuarios (puerto 8081) y ms-tickets (puerto 8082) desde el repositorio del backend.
3. Abrir el proyecto en Android Studio y ejecutarlo en el emulador.
4. La app se conecta al backend con la dirección 10.0.2.2.
5. Si el login falla en el emulador, ejecutar en la terminal de Android Studio: adb reverse tcp:8081 tcp:8081 y adb reverse tcp:8082 tcp:8082.

## Pruebas unitarias

Pruebas con JUnit 4 y un Fake de la API en app/src/test: ValidacionesTest, TicketRepositoryTest, ClimaRepositoryTest y ClimaViewModelTest.

![Tests ClimaRepository](docs/evidencias/tests-clima-repository.png)

![Tests ClimaViewModel](docs/evidencias/tests-clima-viewmodel.png)

## APK firmado

- Archivo: entrega-mpaz/app-release.apk
- El keystore (app/mpaz-release.jks) no se incluye en el repositorio por seguridad. Sus credenciales se entregan por separado.

## Evidencias

![Login](docs/evidencias/login.png)

![Pantalla de tickets con clima](docs/evidencias/tickets-clima.png)

![APK generado](docs/evidencias/apk-generado.png)

