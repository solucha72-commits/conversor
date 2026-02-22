package com.example.conversor

import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class TemperatureViewModelTest {

    private lateinit var viewModel: TemperatureViewModel

    @Before
    fun setup() {
        viewModel = TemperatureViewModel()
    }

    @Test
    fun convert_celsius_to_fahrenheit_correctly() {
        viewModel.onInputChange("0")
        viewModel.convertToFahrenheit()

        assertEquals("32.00 °F", viewModel.result.value)
    }

    @Test
    fun convert_fahrenheit_to_celsius_correctly() {
        viewModel.onInputChange("32")
        viewModel.convertToCelsius()

        assertEquals("0.00 °C", viewModel.result.value)
    }

    @Test
    fun invalid_input_returns_error_message() {
        viewModel.onInputChange("abc")
        viewModel.convertToFahrenheit()

        assertEquals("Valor inválido", viewModel.result.value)
    }
}