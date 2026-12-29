package org.christophertwo.bifrost.features.calculator.domain.usecase

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class CalculateUseCase(
    private val repository: CalculatorRepository,
    private val evaluateOperation: EvaluateOperationUseCase
) {
    operator fun invoke(): CalculatorSession {
        val session = repository.getSession()
        val operand1 = session.operand1
        val operation = session.operation
        val updated = if (operand1 != null && operation != null && !session.shouldClearDisplay) {
            val result = evaluateOperation(operand1, session.currentValue, operation)
            session.copy(
                currentValue = result,
                operand1 = null,
                operation = null,
                shouldClearDisplay = true
            )
        } else {
            session
        }
        repository.saveSession(updated)
        return updated
    }
}
