package org.christophertwo.bifrost.features.start.presentation.start

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import org.christophertwo.bifrost.features.start.domain.usecase.GetStartContentUseCase
import org.christophertwo.bifrost.features.start.presentation.start.effect.NavigateToCalculatorEffect
import org.christophertwo.bifrost.features.start.presentation.start.effect.StartEffect
import org.christophertwo.bifrost.features.start.presentation.start.intent.StartClickedIntent
import org.christophertwo.bifrost.features.start.presentation.start.intent.StartIntent
import org.christophertwo.bifrost.features.start.presentation.start.state.StartUiState

class StartViewModel(
    private val getStartContent: GetStartContentUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(StartUiState(content = getStartContent()))
    val state: StateFlow<StartUiState> = _state.asStateFlow()

    private val _effect = Channel<StartEffect>(Channel.BUFFERED)
    val effect: Flow<StartEffect> = _effect.receiveAsFlow()

    fun onIntent(intent: StartIntent) {
        when (intent) {
            StartClickedIntent -> viewModelScope.launch {
                _effect.send(NavigateToCalculatorEffect)
            }
        }
    }
}
