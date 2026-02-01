package com.firsact.calculator

import net.objecthunter.exp4j.ExpressionBuilder

/**
 * ENCAPSULATION: Internal state and logic are hidden here.
 * INHERITANCE: Implements ICalculator interface.
 */
class CalculatorEngine : ICalculator {

    override fun calculate(expression: String): String {
        if (expression.isEmpty()) return ""

        return try {
            // Internal logic is hidden from the UI
            val sanitized = expression
                .replace("×", "*")
                .replace("÷", "/")
                .replace("−", "-")

            val result = ExpressionBuilder(sanitized).build().evaluate()
            formatResult(result)
        } catch (e: Exception) {
            "Error"
        }
    }

    override fun handlePercent(expression: String): String {
        return try {
            val value = expression.toDouble() / 100
            formatResult(value)
        } catch (e: Exception) {
            expression
        }
    }

    /**
     * POLYMORPHISM: Handled via specialized formatting logic
     * that behaves differently based on the numeric input type.
     */
    private fun formatResult(result: Double): String {
        return if (result == result.toLong().toDouble()) {
            result.toLong().toString()
        } else {
            result.toString()
        }
    }
}