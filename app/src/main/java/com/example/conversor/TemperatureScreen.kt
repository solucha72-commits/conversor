package com.example.conversor

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TemperatureScreen(viewModel: TemperatureViewModel = viewModel()) {

    val input by viewModel.input.collectAsState()
    val result by viewModel.result.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "Conversor de Temperatura")

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = input,
            onValueChange = { viewModel.onInputChange(it) },
            label = { Text("Introduce valor") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row {
            Button(onClick = { viewModel.convertToFahrenheit() }) {
                Text("C → F")
            }

            Spacer(modifier = Modifier.width(8.dp))

            Button(onClick = { viewModel.convertToCelsius() }) {
                Text("F → C")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = result)
    }
}