package org.christophertwo.bifrost.features.calculator.domain.usecase

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class ChangeNumeralSystemUseCase(
    private val repository: CalculatorRepository
) {
    operator fun invoke(system: NumeralSystem): CalculatorSession {
        val updated = repository.getSession().copy(currentSystem = system)
        repository.saveSession(updated)
        return updated
    }
}
