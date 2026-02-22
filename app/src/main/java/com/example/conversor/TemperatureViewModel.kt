// TemperatureViewModel.kt
package com.example.conversor

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale
class TemperatureViewModel : ViewModel() {

    private val valor_privado_input = MutableStateFlow("")
    val input: StateFlow<String> = valor_privado_input.asStateFlow()

    private val resultado_privado = MutableStateFlow("")
    val result: StateFlow<String> = resultado_privado.asStateFlow()

    fun onInputChange(value: String) {
        valor_privado_input.value = value
    }

    fun convertToFahrenheit() {
        val celsius = valor_privado_input.value.toDoubleOrNull()
        if (celsius != null) {
            val fahrenheit = (celsius * 9 / 5) + 32
            resultado_privado.value = String.format(Locale.US, "%.2f °F", fahrenheit)        } else {
            resultado_privado.value = "Valor inválido"
        }
    }

    fun convertToCelsius() {
        val fahrenheit = valor_privado_input.value.toDoubleOrNull()
        if (fahrenheit != null) {
            val celsius = (fahrenheit - 32) * 5 / 9
            resultado_privado.value = String.format(Locale.US, "%.2f °C", celsius)        } else {
            resultado_privado.value = "Valor inválido"
        }
    }
}