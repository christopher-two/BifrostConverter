package org.christophertwo.bifrost.features.calculator.domain.usecase

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class GetCalculatorSessionUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(): CalculatorSession = repository.getSession()
}
