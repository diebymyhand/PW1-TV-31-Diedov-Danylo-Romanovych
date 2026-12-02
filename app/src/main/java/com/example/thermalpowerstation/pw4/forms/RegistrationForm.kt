/** Форма створення навчального облікового запису інженера чи оператора. */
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
import com.example.thermalpowerstation.pw4.validateRegistration

/** Перевіряє дані після спроби надсилання та не додає паролі до збереженого стану. */
@Composable
fun RegistrationForm(loading: Boolean, onSubmit: (String, String, String) -> Unit) {
    var name by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }
    var submitted by remember { mutableStateOf(false) }
    val errors = if (submitted) validateRegistration(name, email, password, confirmation) else null

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        AccessField("Ім’я", name, !loading, errors?.name) { name = it }
        AccessField("Email", email, !loading, errors?.email, KeyboardType.Email) { email = it }
        AccessField("Пароль", password, !loading, errors?.password, KeyboardType.Password) { password = it }
        AccessField(
            "Підтвердження пароля", confirmation, !loading, errors?.confirmation, KeyboardType.Password
        ) { confirmation = it }
        AccessSubmitButton(
            label = "Зареєструватися",
            loading = loading,
            onClick = {
                submitted = true
                if (validateRegistration(name, email, password, confirmation).isValid) {
                    onSubmit(name.trim(), email.trim(), password)
                }
            }
        )
    }
}
