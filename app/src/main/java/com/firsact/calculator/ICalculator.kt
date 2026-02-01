package com.firsact.calculator

/**
 * ABSTRACTION: Defining the behavior without the implementation details.
 */
interface ICalculator {
    fun calculate(expression: String): String
    fun handlePercent(expression: String): String
}