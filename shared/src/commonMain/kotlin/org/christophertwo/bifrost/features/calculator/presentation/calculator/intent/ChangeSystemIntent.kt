package org.christophertwo.bifrost.features.calculator.presentation.calculator.intent

import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem

data class ChangeSystemIntent(val system: NumeralSystem) : CalculatorIntent
