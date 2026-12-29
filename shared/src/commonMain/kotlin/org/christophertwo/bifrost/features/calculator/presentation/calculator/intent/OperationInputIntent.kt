package org.christophertwo.bifrost.features.calculator.presentation.calculator.intent

import org.christophertwo.bifrost.features.calculator.domain.model.Operation

data class OperationInputIntent(val operation: Operation) : CalculatorIntent
