package org.christophertwo.bifrost.features.calculator.domain.model

import com.ionspin.kotlin.bignum.integer.BigInteger

data class CalculatorSession(
    val currentValue: BigInteger = BigInteger.ZERO,
    val operand1: BigInteger? = null,
    val operation: Operation? = null,
    val shouldClearDisplay: Boolean = false,
    val currentSystem: NumeralSystem = NumeralSystem.DECIMAL
) {
    val displayValue: String
        get() = currentValue.toString(currentSystem.radix).uppercase()
}
