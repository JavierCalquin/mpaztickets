package com.example.mpaztickets.ui

import com.example.mpaztickets.data.ClimaRepository
import com.example.mpaztickets.data.FakeClimaApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class ClimaViewModelTest {

    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun cargarClima_guardaTemperaturaYNoMuestraError() = runTest {
        val viewModel = ClimaViewModel(ClimaRepository(FakeClimaApi()))
        advanceUntilIdle()

        assertEquals(18.5, viewModel.clima.value?.temperature ?: 0.0, 0.001)
        assertFalse(viewModel.error.value)
    }
}