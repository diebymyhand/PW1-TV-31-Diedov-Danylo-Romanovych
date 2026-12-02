/** Візуалізація розподілу теплової потужності палива за допомогою Vico. */
package com.example.thermalpowerstation.pw2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberBottom
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberStart
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberColumnCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoScrollState
import com.patrykandpatrick.vico.core.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.core.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.core.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.core.cartesian.data.CartesianLayerRangeProvider
import com.patrykandpatrick.vico.core.cartesian.data.CartesianValueFormatter
import com.patrykandpatrick.vico.core.cartesian.data.columnSeries
import java.text.NumberFormat
import java.util.Locale

/** Оновлює дві частки після успішного розрахунку на спільній шкалі від 0 до 100%. */
@Composable
internal fun ThermalEfficiencyChart(efficiencyPercent: Double) {
    val modelProducer = remember { CartesianChartModelProducer() }
    val remainingPercent = 100.0 - efficiencyPercent
    val labels = remember { listOf("Електрика", "Решта") }
    val format = remember {
        NumberFormat.getNumberInstance(Locale.forLanguageTag("uk-UA")).apply {
            maximumFractionDigits = 2
        }
    }
    val axisFormatter = remember(labels) {
        CartesianValueFormatter { _, value, _ -> labels.getOrNull(value.toInt()).orEmpty() }
    }
    val range = remember { CartesianLayerRangeProvider.fixed(minY = 0.0, maxY = 100.0) }

    // Модель графіка отримує тільки перевірені частки від результату калькулятора.
    LaunchedEffect(efficiencyPercent) {
        modelProducer.runTransaction {
            columnSeries { series(efficiencyPercent, remainingPercent) }
        }
    }

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text("Розподіл теплової потужності палива, %", style = MaterialTheme.typography.titleMedium)
            CartesianChartHost(
                chart = rememberCartesianChart(
                    rememberColumnCartesianLayer(rangeProvider = range),
                    startAxis = VerticalAxis.rememberStart(),
                    bottomAxis = HorizontalAxis.rememberBottom(valueFormatter = axisFormatter),
                ),
                modelProducer = modelProducer,
                modifier = Modifier.fillMaxWidth().height(200.dp),
                scrollState = rememberVicoScrollState(scrollEnabled = false),
            )
            Text(
                "Електрична частка — ${format.format(efficiencyPercent)}%. " +
                    "Решта теплової потужності — ${format.format(remainingPercent)}%.",
                style = MaterialTheme.typography.bodyMedium,
            )
        }
    }
}
