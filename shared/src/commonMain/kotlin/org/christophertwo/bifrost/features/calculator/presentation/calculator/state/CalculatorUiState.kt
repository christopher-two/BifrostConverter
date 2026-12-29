package org.christophertwo.bifrost.features.calculator.presentation.calculator.state

import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem

data class CalculatorUiState(
    val displayValue: String = "0",
    val currentSystem: NumeralSystem = NumeralSystem.DECIMAL
)
