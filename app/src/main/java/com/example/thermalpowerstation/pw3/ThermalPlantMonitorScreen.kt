/** Перегляд прогнозів для режимів роботи газової турбіни. */
package com.example.thermalpowerstation.pw3

import androidx.compose.foundation.Image
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.thermalpowerstation.R

/** Навчальні сценарії навантаження та супровідні технічні коментарі. */
private enum class OperatingMode(val title: String, val powerMw: Int, val note: String) {
    Nominal("Номінальний", 400, "Турбіна працює зі сталим навантаженням. Температура вихлопу стабільна."),
    Peak("Піковий", 440, "Підвищене навантаження. Потрібний посилений контроль температури вихлопу та вібрацій."),
    Reserve("Резервний", 0, "Блок у гарячому резерві. Допоміжні системи підтримують готовність до пуску.")
}

/** Зберігає вибраний режим і передає його дані в інформаційну картку. */
@Composable
fun ThermalPlantMonitorScreen() {
    var mode by rememberSaveable { mutableStateOf(OperatingMode.Nominal) }

    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Режими енергоблоку", style = MaterialTheme.typography.headlineMedium)
        Image(
            painter = painterResource(R.drawable.gas_turbine),
            contentDescription = "Схема газової турбіни з компресором і генератором",
            modifier = Modifier.fillMaxWidth().heightIn(max = 245.dp)
        )
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OperatingMode.entries.forEach { option ->
                ModeButton(option.title, selected = mode == option, onClick = { mode = option })
            }
        }
        InfoCard(mode)
    }
}

/** Підсвічує активний режим і передає подію вибору батьківському екрану. */
@Composable
private fun ModeButton(title: String, selected: Boolean, onClick: () -> Unit) {
    FilterChip(selected = selected, onClick = onClick, label = { Text(title) })
}

/** Відображає назву режиму, прогноз і стан обладнання для поточного сценарію. */
@Composable
private fun InfoCard(mode: OperatingMode) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(mode.title, style = MaterialTheme.typography.titleLarge)
            Text("Прогнозована потужність", style = MaterialTheme.typography.labelLarge)
            Text("${mode.powerMw} МВт", style = MaterialTheme.typography.headlineMedium)
            Text(mode.note, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
