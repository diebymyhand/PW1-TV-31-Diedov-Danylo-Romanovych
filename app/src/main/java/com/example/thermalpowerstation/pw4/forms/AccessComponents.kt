/** Спільні заголовки, кнопки й повідомлення форм оператора. */
package com.example.thermalpowerstation.pw4.forms

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics

/** Показує заголовок поточної форми та пояснює, як її випробувати. */
@Composable
internal fun AccessHeader(title: String, hint: String) {
    Text(title, style = MaterialTheme.typography.headlineMedium)
    Text(hint, style = MaterialTheme.typography.bodyMedium)
}

/** Блокує повторне надсилання форми, поки триває перевірка. */
@Composable
internal fun AccessSubmitButton(label: String, loading: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = !loading,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(label)
    }
}

/** Дозволяє відкрити іншу форму, коли поточний запит завершено. */
@Composable
internal fun AccessSwitchButton(registration: Boolean, loading: Boolean, onClick: () -> Unit) {
    TextButton(
        onClick = onClick,
        enabled = !loading,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Text(if (registration) "Перейти до входу" else "Створити обліковий запис")
    }
}

/** Показує помилку під полем або результат запиту й озвучує його зміну. */
@Composable
internal fun AccessMessage(message: String, success: Boolean = false) {
    Text(
        text = message,
        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
        color = if (success) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
    )
}
