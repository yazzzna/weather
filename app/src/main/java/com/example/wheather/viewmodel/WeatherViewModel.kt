package com.example.wheather.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.wheather.data.WeatherRepository
import com.example.wheather.ui.state.WeatherUiState

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    var uiState by mutableStateOf(WeatherUiState())
        private set

    fun selectCity(city: String) {
        uiState = uiState.copy(selectedCity = city)
    }

    fun setStartDate(date: String) {
        uiState = uiState.copy(startDate = date)
    }

    fun setEndDate(date: String) {
        uiState = uiState.copy(endDate = date)
    }

    fun generateLink() {
        if (uiState.startDate.isNotEmpty() && uiState.endDate.isNotEmpty()) {

            val link = repository.generateForecastLink(
                uiState.selectedCity,
                uiState.startDate,
                uiState.endDate
            )

            uiState = uiState.copy(generatedLink = link)
        }
    }
}