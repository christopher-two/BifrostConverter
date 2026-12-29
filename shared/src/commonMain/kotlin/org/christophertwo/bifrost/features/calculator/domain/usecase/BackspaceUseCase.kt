package org.christophertwo.bifrost.features.calculator.domain.usecase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class BackspaceUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(): CalculatorSession {
        val session = repository.getSession()
        if (session.shouldClearDisplay) return session

        val currentStringValue = session.displayValue
        val updated = if (currentStringValue.isNotEmpty() && currentStringValue != "0") {
            val newStringValue = currentStringValue.dropLast(1)
            val newValue = if (newStringValue.isEmpty()) {
                BigInteger.ZERO
            } else {
                BigInteger.parseString(newStringValue, session.currentSystem.radix)
            }
            session.copy(currentValue = newValue)
        } else {
            session
        }
        repository.saveSession(updated)
        return updated
    }
}
