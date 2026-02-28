package com.example.wheather.data

class WeatherRepository {

    private val apiKey = "M78H8ZATSB5VSZM72BZBV6LJW"

    fun generateForecastLink(
        city: String,
        startDate: String,
        endDate: String
    ): String {

        return "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/" +
                "$city/$startDate/$endDate?key=$apiKey"
    }
}