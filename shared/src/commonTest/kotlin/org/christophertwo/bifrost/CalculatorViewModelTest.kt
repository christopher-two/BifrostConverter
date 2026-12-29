package org.christophertwo.bifrost

import org.christophertwo.bifrost.features.calculator.data.repository.CalculatorRepositoryImpl
import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem
import org.christophertwo.bifrost.features.calculator.domain.model.Operation
import org.christophertwo.bifrost.features.calculator.domain.usecase.BackspaceUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.CalculateUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ChangeNumeralSystemUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ClearCalculatorUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.EvaluateOperationUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.GetCalculatorSessionUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputDigitUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputOperationUseCase
import org.christophertwo.bifrost.features.calculator.presentation.calculator.CalculatorViewModel
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.ChangeSystemIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.DigitInputIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.EqualsIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.OperationInputIntent
import kotlin.test.Test
import kotlin.test.assertEquals

class CalculatorViewModelTest {

    @Test
    fun convertsBetweenRadices() {
        val viewModel = createViewModel()
        "255".forEach { viewModel.onIntent(DigitInputIntent(it)) }

        viewModel.onIntent(ChangeSystemIntent(NumeralSystem.HEXADECIMAL))
        assertEquals("FF", viewModel.state.value.displayValue)

        viewModel.onIntent(ChangeSystemIntent(NumeralSystem.BINARY))
        assertEquals("11111111", viewModel.state.value.displayValue)
    }

    @Test
    fun performsLargeArithmetic() {
        val viewModel = createViewModel()
        "999999999999999999999999".forEach { viewModel.onIntent(DigitInputIntent(it)) }
        viewModel.onIntent(OperationInputIntent(Operation.MULTIPLY))
        viewModel.onIntent(DigitInputIntent('2'))
        viewModel.onIntent(EqualsIntent)

        assertEquals("1999999999999999999999998", viewModel.state.value.displayValue)
    }

    private fun createViewModel(): CalculatorViewModel {
        val repository = CalculatorRepositoryImpl()
        val evaluateOperation = EvaluateOperationUseCase()
        return CalculatorViewModel(
            getCalculatorSession = GetCalculatorSessionUseCase(repository),
            changeNumeralSystem = ChangeNumeralSystemUseCase(repository),
            inputDigit = InputDigitUseCase(repository),
            inputOperation = InputOperationUseCase(repository, evaluateOperation),
            calculate = CalculateUseCase(repository, evaluateOperation),
            backspace = BackspaceUseCase(repository),
            clearCalculator = ClearCalculatorUseCase(repository)
        )
    }
}
