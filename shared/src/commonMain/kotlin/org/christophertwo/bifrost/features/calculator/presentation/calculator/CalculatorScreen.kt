package org.christophertwo.bifrost.features.calculator.presentation.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.bifrost.features.calculator.presentation.calculator.components.CalculatorKeypad
import org.christophertwo.bifrost.features.calculator.presentation.calculator.components.MorphingBackdrop
import org.christophertwo.bifrost.features.calculator.presentation.calculator.components.NumeralView
import org.christophertwo.bifrost.features.calculator.presentation.calculator.components.SystemSelector
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CalculatorScreen(
    viewModel: CalculatorViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colorScheme.surface,
                        colorScheme.surfaceContainerLow
                    )
                )
            )
    ) {
        MorphingBackdrop(modifier = Modifier.fillMaxSize())
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            NumeralView(
                value = state.displayValue,
                system = state.currentSystem,
                modifier = Modifier.weight(0.42f)
            )

            SystemSelector(
                currentSystem = state.currentSystem,
                onIntent = viewModel::onIntent,
                modifier = Modifier.padding(vertical = 12.dp)
            )

            CalculatorKeypad(
                currentSystem = state.currentSystem,
                onIntent = viewModel::onIntent,
                modifier = Modifier.weight(0.58f)
            )
        }
    }
}
