package org.christophertwo.bifrost.features.calculator.domain.usecase

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.model.Operation
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class InputOperationUseCase(
    private val repository: CalculatorRepository,
    private val evaluateOperation: EvaluateOperationUseCase
) {
    operator fun invoke(operation: Operation): CalculatorSession {
        val session = repository.getSession()
        val updated = if (session.operand1 != null && session.operation != null && !session.shouldClearDisplay) {
            val operand2 = session.currentValue
            val result = evaluateOperation(session.operand1, operand2, session.operation)
            session.copy(
                currentValue = result,
                operand1 = result,
                operation = operation,
                shouldClearDisplay = true
            )
        } else {
            session.copy(
                operand1 = session.currentValue,
                operation = operation,
                shouldClearDisplay = true
            )
        }
        repository.saveSession(updated)
        return updated
    }
}
