package com.example.wheather.ui.screen

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.wheather.viewmodel.WeatherViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {

    val uiState = viewModel.uiState
    val context = LocalContext.current
    val cities = listOf("Moscow", "Nizhny Novgorod", "London", "New York", "Tokyo", "Berlin")

    var expanded by remember { mutableStateOf(false) }
    val calendar = Calendar.getInstance()

    fun showDatePicker(onDateSelected: (String) -> Unit) {
        DatePickerDialog(
            context,
            { _, year, month, day ->
                val selected = Calendar.getInstance()
                selected.set(year, month, day)
                val format = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                onDateSelected(format.format(selected.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        ).show()
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Weather Forecast") })
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                TextField(
                    value = uiState.selectedCity,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("City") },
                    modifier = Modifier.menuAnchor()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    cities.forEach { city ->
                        DropdownMenuItem(
                            text = { Text(city) },
                            onClick = {
                                viewModel.selectCity(city)
                                expanded = false
                            }
                        )
                    }
                }
            }

            Button(
                onClick = { showDatePicker { viewModel.setStartDate(it) } },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (uiState.startDate.isEmpty())
                        "Select Start Date"
                    else
                        "Start: ${uiState.startDate}"
                )
            }

            Button(
                onClick = { showDatePicker { viewModel.setEndDate(it) } },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (uiState.endDate.isEmpty())
                        "Select End Date"
                    else
                        "End: ${uiState.endDate}"
                )
            }

            Button(
                onClick = { viewModel.generateLink() },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Generate Forecast")
            }

            if (uiState.generatedLink.isNotEmpty()) {

                OutlinedCard {
                    Text(
                        text = uiState.generatedLink,
                        modifier = Modifier.padding(8.dp)
                    )
                }

                Button(
                    onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse(uiState.generatedLink)
                        )
                        context.startActivity(intent)
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Open in Browser")
                }
            }
        }
    }
}