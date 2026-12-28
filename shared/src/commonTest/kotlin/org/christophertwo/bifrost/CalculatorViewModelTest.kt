package org.christophertwo.bifrost

import org.christophertwo.bifrost.ui.screens.calculator.CalculatorEvent
import org.christophertwo.bifrost.ui.screens.calculator.CalculatorViewModel
import org.christophertwo.bifrost.utils.enums.NumeralSystem
import org.christophertwo.bifrost.utils.enums.Operation
import kotlin.test.Test
import kotlin.test.assertEquals

class CalculatorViewModelTest {

    @Test
    fun convertsBetweenRadices() {
        val viewModel = CalculatorViewModel()
        "255".forEach { viewModel.onEvent(CalculatorEvent.DigitInput(it)) }

        viewModel.onEvent(CalculatorEvent.ChangeSystem(NumeralSystem.HEXADECIMAL))
        assertEquals("FF", viewModel.state.value.displayValue)

        viewModel.onEvent(CalculatorEvent.ChangeSystem(NumeralSystem.BINARY))
        assertEquals("11111111", viewModel.state.value.displayValue)
    }

    @Test
    fun performsLargeArithmetic() {
        val viewModel = CalculatorViewModel()
        "999999999999999999999999".forEach { viewModel.onEvent(CalculatorEvent.DigitInput(it)) }
        viewModel.onEvent(CalculatorEvent.OperationInput(Operation.MULTIPLY))
        viewModel.onEvent(CalculatorEvent.DigitInput('2'))
        viewModel.onEvent(CalculatorEvent.Equals)

        assertEquals("1999999999999999999999998", viewModel.state.value.displayValue)
    }
}
