/** Форма входу оператора за адресою email і паролем. */
package com.example.thermalpowerstation.pw4.forms

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.thermalpowerstation.pw4.validateLogin

/** Передає правильні за форматом дані на перевірку, тримаючи пароль лише в пам’яті. */
@Composable
fun LoginForm(loading: Boolean, onSubmit: (String, String) -> Unit) {
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    val errors = if (submitted) validateLogin(email, password) else null

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AccessField("Email", email, !loading, errors?.email, KeyboardType.Email) { email = it }
        AccessField("Пароль", password, !loading, errors?.password, KeyboardType.Password) { password = it }
        AccessSubmitButton(
            label = "Увійти",
            loading = loading,
            onClick = {
                submitted = true
                if (validateLogin(email, password).isValid) onSubmit(email.trim(), password)
            }
        )
    }
}
