/** Імітація оновлення поточної електричної потужності. */
package com.example.thermalpowerstation.pw1

import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private const val RatedPower = 400

/** Зберігає останній замір і плавно змінює число та шкалу навантаження. */
@Composable
fun PowerMonitoringScreen() {
    val samples = remember { listOf(320, 348, 305, 372, 334) }
    var currentPower by rememberSaveable { mutableStateOf(samples.first()) }
    val power by animateIntAsState(
        targetValue = currentPower,
        animationSpec = tween(durationMillis = 650),
        label = "Електрична потужність"
    )
    val colors = MaterialTheme.colorScheme
    val typography = MaterialTheme.typography

    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Теплова електростанція на природному газі", style = typography.headlineMedium)
        Text("Демонстраційні дані енергоблоку", color = colors.onSurfaceVariant)
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(
                containerColor = colors.inverseSurface,
                contentColor = colors.inverseOnSurface
            )
        ) {
            Column(Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Поточна електрична потужність", style = typography.titleMedium)
                Text("$power МВт", style = typography.displayLarge, color = colors.inversePrimary)
                LinearProgressIndicator(
                    progress = { power.toFloat() / RatedPower },
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.inversePrimary,
                    trackColor = colors.inverseOnSurface.copy(alpha = 0.22f)
                )
                Text("Номінал енергоблоку · $RatedPower МВт", style = typography.bodyMedium)
            }
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = { currentPower = samples[(samples.indexOf(currentPower) + 1) % samples.size] }
        ) {
            Text("Оновити дані", style = typography.labelLarge)
        }
    }
}
