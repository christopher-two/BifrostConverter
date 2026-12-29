package org.christophertwo.bifrost.features.calculator.data.repository

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository

class CalculatorRepositoryImpl : CalculatorRepository {
    private var session: CalculatorSession = CalculatorSession()

    override fun getSession(): CalculatorSession = session

    override fun saveSession(session: CalculatorSession) {
        this.session = session
    }
}
