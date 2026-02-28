package com.example.wheather

import android.app.DatePickerDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.wheather.ui.theme.WheatherTheme
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            WheatherTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    WeatherScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    val cities = listOf("London", "New York", "Tokyo", "Berlin")

    var expanded by remember { mutableStateOf(false) }
    var selectedCity by remember { mutableStateOf(cities[0]) }

    var startDate by remember { mutableStateOf("") }
    var endDate by remember { mutableStateOf("") }

    var generatedLink by remember { mutableStateOf("") }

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

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.Start
    ) {

        // 1️⃣ Dropdown - City select
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            TextField(
                value = selectedCity,
                onValueChange = {},
                readOnly = true,
                label = { Text("Select City") },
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
                            selectedCity = city
                            expanded = false
                        }
                    )
                }
            }
        }

        // 2️⃣ Date pickers
        Button(onClick = { showDatePicker { startDate = it } }) {
            Text(
                if (startDate.isEmpty())
                    "Select Start Date"
                else
                    "Start: $startDate"
            )
        }

        Button(onClick = { showDatePicker { endDate = it } }) {
            Text(
                if (endDate.isEmpty())
                    "Select End Date"
                else
                    "End: $endDate"
            )
        }

        // 3️⃣ Generate link
        Button(onClick = {
            if (startDate.isNotEmpty() && endDate.isNotEmpty()) {
                generatedLink =
                    "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/" +
                            "$selectedCity/$startDate/$endDate?key=M78H8ZATSB5VSZM72BZBV6LJW"
            }
        }) {
            Text("Generate Forecast Link")
        }

        // 4️⃣ Show generated link
        if (generatedLink.isNotEmpty()) {
            Text(text = generatedLink)
        }

        // 5️⃣ Open in browser
        if (generatedLink.isNotEmpty()) {
            Button(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(generatedLink))
                context.startActivity(intent)
            }) {
                Text("Open in Browser")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherPreview() {
    WheatherTheme {
        WeatherScreen()
    }
}