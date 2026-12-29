package org.christophertwo.bifrost.features.calculator.domain.usecase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class InputDigitUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(digit: Char): CalculatorSession {
        val session = repository.getSession()
        val currentStringValue = if (session.shouldClearDisplay) {
            ""
        } else {
            session.currentValue.toString(session.currentSystem.radix)
        }
        val newStringValue = if (currentStringValue == "0") digit.toString() else currentStringValue + digit
        val updated = try {
            val newValue = BigInteger.parseString(newStringValue, session.currentSystem.radix)
            session.copy(currentValue = newValue, shouldClearDisplay = false)
        } catch (e: NumberFormatException) {
            session
        }
        repository.saveSession(updated)
        return updated
    }
}
