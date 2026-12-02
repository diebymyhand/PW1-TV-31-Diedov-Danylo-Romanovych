/** Демонстраційна перевірка облікових даних у межах екрана оператора. */
package com.example.thermalpowerstation.pw4

/** Повідомлення та ознака успіху для зворотного зв’язку у формі. */
internal data class AccessFeedback(val message: String, val success: Boolean)

/** Зберігає навчальний обліковий запис в оперативній пам’яті. */
internal class DemoOperatorAccess {
    /** Дані для імітації входу під час роботи з формами. */
    private data class Account(val name: String, val email: String, val password: String)

    private var account: Account? = null

    fun login(email: String, password: String): AccessFeedback {
        val registered = account
        return when {
            registered != null && registered.email.equals(email, ignoreCase = true) &&
                registered.password == password ->
                AccessFeedback("Вхід виконано. Вітаємо, ${registered.name}!", success = true)
            email.equals(DEMO_EMAIL, ignoreCase = true) && password == DEMO_PASSWORD ->
                AccessFeedback("Вхід виконано. Вітаємо, операторе!", success = true)
            else -> AccessFeedback("Невірний email або пароль.", success = false)
        }
    }

    fun register(name: String, email: String, password: String): AccessFeedback {
        if (email.equals(DEMO_EMAIL, ignoreCase = true) || email.equals(account?.email, ignoreCase = true)) {
            return AccessFeedback("Цей email уже зареєстровано.", success = false)
        }

        account = Account(name, email, password)
        return AccessFeedback("Реєстрацію завершено. Увійдіть із новими даними.", success = true)
    }
}
