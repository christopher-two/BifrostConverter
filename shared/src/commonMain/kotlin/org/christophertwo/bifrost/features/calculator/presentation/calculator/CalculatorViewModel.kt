package org.christophertwo.bifrost.features.calculator.presentation.calculator

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import org.christophertwo.bifrost.features.calculator.domain.model.CalculatorSession
import org.christophertwo.bifrost.features.calculator.domain.usecase.BackspaceUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.CalculateUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ChangeNumeralSystemUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ClearCalculatorUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.GetCalculatorSessionUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputDigitUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputOperationUseCase
import org.christophertwo.bifrost.features.calculator.presentation.calculator.effect.CalculatorEffect
import org.christophertwo.bifrost.features.calculator.presentation.calculator.effect.InvalidInputEffect
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.BackspaceIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.CalculatorIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.ChangeSystemIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.ClearIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.DigitInputIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.EqualsIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.OperationInputIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.state.CalculatorUiState

class CalculatorViewModel(
    private val getCalculatorSession: GetCalculatorSessionUseCase,
    private val changeNumeralSystem: ChangeNumeralSystemUseCase,
    private val inputDigit: InputDigitUseCase,
    private val inputOperation: InputOperationUseCase,
    private val calculate: CalculateUseCase,
    private val backspace: BackspaceUseCase,
    private val clearCalculator: ClearCalculatorUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(getCalculatorSession().toUiState())
    val state: StateFlow<CalculatorUiState> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<CalculatorEffect>(extraBufferCapacity = 1)
    val effect: SharedFlow<CalculatorEffect> = _effect.asSharedFlow()

    fun onIntent(intent: CalculatorIntent) {
        val session = when (intent) {
            is ChangeSystemIntent -> changeNumeralSystem(intent.system)
            is DigitInputIntent -> handleDigitInput(intent.digit)
            is OperationInputIntent -> inputOperation(intent.operation)
            EqualsIntent -> calculate()
            BackspaceIntent -> backspace()
            ClearIntent -> clearCalculator()
        }
        _state.value = session.toUiState()
    }

    private fun handleDigitInput(digit: Char): CalculatorSession {
        val currentSystem = _state.value.currentSystem
        if (digit !in currentSystem.validDigits) {
            _effect.tryEmit(InvalidInputEffect)
            return getCalculatorSession()
        }
        return inputDigit(digit)
    }

    private fun CalculatorSession.toUiState(): CalculatorUiState = CalculatorUiState(
        displayValue = displayValue,
        currentSystem = currentSystem
    )
}
