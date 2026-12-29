package org.christophertwo.bifrost.features.calculator.domain.repository

import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession

interface CalculatorRepository {
    fun getSession(): CalculatorSession
    fun saveSession(session: CalculatorSession)
}
