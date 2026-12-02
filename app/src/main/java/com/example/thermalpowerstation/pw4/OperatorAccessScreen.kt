/** Перемикання форм та імітація перевірки облікових даних. */
package com.example.thermalpowerstation.pw4

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.thermalpowerstation.pw4.forms.AccessHeader
import com.example.thermalpowerstation.pw4.forms.AccessMessage
import com.example.thermalpowerstation.pw4.forms.AccessSwitchButton
import com.example.thermalpowerstation.pw4.forms.LoginForm
import com.example.thermalpowerstation.pw4.forms.RegistrationForm
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/** Керує вибором форми та скасовує запит при виході з екрана. */
@Composable
fun OperatorAccessScreen() {
    var registration by rememberSaveable { mutableStateOf(false) }
    var loading by remember { mutableStateOf(false) }
    var feedback by remember { mutableStateOf<AccessFeedback?>(null) }
    val accounts = remember { DemoOperatorAccess() }
    val scope = rememberCoroutineScope()
    val focusManager = LocalFocusManager.current

    fun submit(request: () -> AccessFeedback) {
        if (loading) return
        focusManager.clearFocus()
        loading = true
        feedback = null
        scope.launch {
            try {
                delay(900)
                feedback = request()
            } finally {
                loading = false
            }
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (registration) {
            AccessHeader(
                title = "Реєстрація оператора",
                hint = "Навчальний запис доступний до виходу з цього екрана або його перезапуску.",
            )
            RegistrationForm(loading) { name, email, password ->
                submit {
                    val result = accounts.register(name, email, password)
                    if (result.success) registration = false
                    result
                }
            }
        } else {
            AccessHeader(
                title = "Вхід оператора",
                hint = "Демонстраційний вхід · $DEMO_EMAIL / $DEMO_PASSWORD",
            )
            LoginForm(loading) { email, password ->
                submit { accounts.login(email, password) }
            }
        }
        if (loading) AccessProgress()

        feedback?.let { AccessMessage(it.message, it.success) }
        AccessSwitchButton(registration, loading) {
            focusManager.clearFocus()
            registration = !registration
            feedback = null
        }
    }
}

/** Позначає перевірку облікових даних для візуального та голосового доступу. */
@Composable
private fun AccessProgress() {
    CircularProgressIndicator(
        modifier = Modifier.semantics { contentDescription = "Перевірка облікових даних" },
    )
}
