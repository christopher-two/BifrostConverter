package org.christophertwo.bifrost.features.calculator.domain.usecase

import com.ionspin.kotlin.bignum.integer.BigInteger
import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class ClearCalculatorUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(): CalculatorSession {
        val session = repository.getSession()
        val updated = session.copy(
            currentValue = BigInteger.ZERO,
            operand1 = null,
            operation = null,
            shouldClearDisplay = false
        )
        repository.saveSession(updated)
        return updated
    }
}
