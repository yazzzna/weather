package com.example.wheather.ui.state

data class WeatherUiState(
    val selectedCity: String = "London",
    val startDate: String = "",
    val endDate: String = "",
    val generatedLink: String = ""
)