package com.example.wheather

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.wheather.ui.screen.WeatherScreen
import com.example.wheather.ui.theme.WheatherTheme
import com.example.wheather.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WheatherTheme {
                val viewModel: WeatherViewModel = viewModel()
                WeatherScreen(viewModel)
            }
        }
    }
}