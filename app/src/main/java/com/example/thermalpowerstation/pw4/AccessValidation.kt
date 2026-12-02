/** Правила перевірки полів входу та реєстрації. */
package com.example.thermalpowerstation.pw4

import android.util.Patterns

internal const val DEMO_EMAIL = "operator@example.com"
internal const val DEMO_PASSWORD = "Turbine5"

/** Помилки окремих полів. Відсутність усіх помилок дозволяє надіслати форму. */
internal data class AccessErrors(
    val email: String? = null,
    val password: String? = null,
    val name: String? = null,
    val confirmation: String? = null
) {
    val isValid: Boolean
        get() = email == null && password == null && name == null && confirmation == null
}

internal fun validateLogin(email: String, password: String): AccessErrors = AccessErrors(
    email = when {
        email.isBlank() -> "Введіть email."
        !Patterns.EMAIL_ADDRESS.matcher(email.trim()).matches() -> "Перевірте формат email."
        else -> null
    },
    password = if (password.isBlank()) "Введіть пароль." else null
)

internal fun validateRegistration(
    name: String,
    email: String,
    password: String,
    confirmation: String
): AccessErrors {
    val loginErrors = validateLogin(email, password)
    return loginErrors.copy(
        name = if (name.isBlank()) "Введіть ім’я." else null,
        password = loginErrors.password ?: if (password.length < 6) "Щонайменше 6 символів." else null,
        confirmation = when {
            confirmation.isBlank() -> "Повторіть пароль."
            confirmation != password -> "Паролі не збігаються."
            else -> null
        }
    )
}
