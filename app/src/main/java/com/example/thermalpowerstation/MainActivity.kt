package com.example.thermalpowerstation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.thermalpowerstation.ui.theme.ThermalPowerStationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ThermalPowerStationTheme {
                PracticalWorkSelector()
            }
        }
    }
}
