package com.example.mpaztickets.data

import com.example.mpaztickets.data.remote.ClimaActual
import com.example.mpaztickets.data.remote.ClimaApi
import com.example.mpaztickets.data.remote.ClimaResponse
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class FakeClimaApi : ClimaApi {
    override suspend fun obtenerClima(
        latitud: Double,
        longitud: Double,
        clima: Boolean
    ): ClimaResponse {
        return ClimaResponse(
            ClimaActual(temperature = 18.5, windspeed = 2.0, time = "2026-12-02T00:00")
        )
    }
}

class ClimaRepositoryTest {

    @Test
    fun obtenerClimaSantiago_devuelveTemperaturaDeLaApi() = runBlocking {
        val repository = ClimaRepository(FakeClimaApi())

        val clima = repository.obtenerClimaSantiago()

        assertEquals(18.5, clima?.temperature ?: 0.0, 0.001)
    }
}