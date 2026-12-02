/** Розрахунок електричної потужності без залежності від Android або Compose. */
package com.example.thermalpowerstation.pw2.data

/** Перетворює введені величини й перевіряє їхні фізичні межі. */
class ThermalPlantCalculator {
    /** Містить результат у МВт і повідомлення для окремих полів. */
    data class Result(
        val powerMw: Double? = null,
        val gasFlowError: String? = null,
        val heatingValueError: String? = null,
        val efficiencyError: String? = null,
        val calculationError: String? = null,
        val efficiencyPercent: Double? = null
    )

    fun calculate(gasFlow: String, heatingValue: String, efficiency: String): Result {
        val flow = parseNumber(gasFlow)?.takeIf { it >= 0 }
        val heat = parseNumber(heatingValue)?.takeIf { it > 0 }
        val eta = parseNumber(efficiency)?.takeIf { it > 0 && it <= 100 }

        if (flow == null || heat == null || eta == null) {
            return Result(
                gasFlowError = if (flow == null) "Введіть число від 0" else null,
                heatingValueError = if (heat == null) "Введіть число більше за 0" else null,
                efficiencyError = if (eta == null) "ККД має бути більшим за 0 і не перевищувати 100%" else null
            )
        }

        // м^3/год × МДж/м^3 ÷ 3600 дає МДж/с (МВт). ККД переводимо у частку.
        val power = (flow / 3600) * (eta / 100) * heat
        return if (power.isFinite()) Result(powerMw = power, efficiencyPercent = eta)
        else Result(calculationError = "Значення потужності виходить за межі розрахунку.")
    }

    private fun parseNumber(value: String): Double? =
        value.trim().replace(',', '.').toDoubleOrNull()?.takeIf { it.isFinite() }
}
