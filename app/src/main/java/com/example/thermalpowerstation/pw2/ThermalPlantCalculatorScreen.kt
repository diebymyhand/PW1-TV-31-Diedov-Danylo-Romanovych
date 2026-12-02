/** Форма введення параметрів і відображення потужності. */
package com.example.thermalpowerstation.pw2

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.thermalpowerstation.pw2.data.ThermalPlantCalculator
import java.text.NumberFormat
import java.util.Locale

/** Зберігає чернетку та показує висновок калькулятора після натискання кнопки. */
@Composable
fun ThermalPlantCalculatorScreen() {
    var flow by rememberSaveable { mutableStateOf("64000") }
    var heat by rememberSaveable { mutableStateOf("35,8") }
    var efficiency by rememberSaveable { mutableStateOf("50") }
    var submitted by rememberSaveable { mutableStateOf(false) }
    val calculator = remember { ThermalPlantCalculator() }
    val formatter = remember {
        NumberFormat.getNumberInstance(Locale.forLanguageTag("uk-UA")).apply {
            minimumFractionDigits = 2
            maximumFractionDigits = 2
        }
    }
    val result = remember(submitted, flow, heat, efficiency) {
        if (submitted) calculator.calculate(flow, heat, efficiency) else null
    }
    val focusManager = LocalFocusManager.current

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Розрахунок потужності", style = MaterialTheme.typography.headlineMedium)
        Text("P = B × Q × (η / 100) / 3 600", style = MaterialTheme.typography.bodyLarge)
        ParameterField("Витрата газу B · м³/год", flow, result?.gasFlowError) {
            flow = it
            submitted = false
        }
        ParameterField("Теплота згоряння Q · МДж/м³", heat, result?.heatingValueError) {
            heat = it
            submitted = false
        }
        ParameterField("ККД η · %", efficiency, result?.efficiencyError) {
            efficiency = it
            submitted = false
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = {
                submitted = true
                focusManager.clearFocus()
            }
        ) {
            Text("Розрахувати")
        }
        result?.powerMw?.let { power ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
            ) {
                Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Вихідна електрична потужність")
                    Text("${formatter.format(power)} МВт", style = MaterialTheme.typography.headlineMedium)
                }
            }
        }
        result?.efficiencyPercent?.let { percentage ->
            if ((result.powerMw ?: 0.0) > 0.0) ThermalEfficiencyChart(percentage)
        }
        result?.calculationError?.let {
            Text(it, color = MaterialTheme.colorScheme.error)
        }
    }
}

/** Відображає введене число та повідомлення для конкретного параметра. */
@Composable
private fun ParameterField(label: String, value: String, error: String?, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        isError = error != null,
        supportingText = error?.let { message -> { Text(message) } }
    )
}
