package com.example.thermalpowerstation

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.thermalpowerstation.pw1.PowerMonitoringScreen
import com.example.thermalpowerstation.pw2.ThermalPlantCalculatorScreen
import com.example.thermalpowerstation.pw3.ThermalPlantMonitorScreen
import com.example.thermalpowerstation.pw4.OperatorAccessScreen

/** Зберігає вибір заняття та чернетки екранів під час перемикання й повороту. */
@Composable
fun PracticalWorkSelector() {
    var selected by rememberSaveable { mutableStateOf(1) }
    val screenStates = rememberSaveableStateHolder()

    Scaffold { insets ->
        Column(
            modifier = Modifier.fillMaxSize().padding(insets)
                .consumeWindowInsets(insets).imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                for (work in 1..4) {
                    FilterChip(
                        selected = work == selected,
                        onClick = { selected = work },
                        label = { Text("ПЗ №$work", style = MaterialTheme.typography.labelLarge) }
                    )
                }
            }
            HorizontalDivider()
            screenStates.SaveableStateProvider(selected) {
                Box(
                    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Column(
                        modifier = Modifier.widthIn(max = 680.dp).fillMaxWidth().padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        when (selected) {
                            1 -> PowerMonitoringScreen()
                            2 -> ThermalPlantCalculatorScreen()
                            3 -> ThermalPlantMonitorScreen()
                            4 -> OperatorAccessScreen()
                        }
                    }
                }
            }
        }
    }
}
