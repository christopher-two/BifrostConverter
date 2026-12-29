package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem
import org.christophertwo.bifrost.features.calculator.domain.model.Operation
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.BackspaceIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.CalculatorIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.ClearIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.DigitInputIntent

@Composable
fun CalculatorKeypad(
    currentSystem: NumeralSystem,
    onIntent: (CalculatorIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    val currentSystemDigits = currentSystem.validDigits

    val keypadLayout = listOf(
        listOf("A", "B", "C", Operation.DIVIDE.symbol),
        listOf("7", "8", "9", Operation.MULTIPLY.symbol),
        listOf("4", "5", "6", Operation.SUBTRACT.symbol),
        listOf("1", "2", "3", Operation.ADD.symbol),
        listOf("D", "E", "F", "="),
        listOf("Clear", "0", "⌫", Operation.MODULO.symbol)
    )

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        color = colorScheme.surfaceContainerLow.copy(alpha = 0.88f),
        tonalElevation = 1.dp,
        border = BorderStroke(1.dp, colorScheme.outlineVariant.copy(alpha = 0.35f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            keypadLayout.forEach { row ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
                ) {
                    row.forEach { key ->
                        val itemModifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                        when (key) {
                            Operation.ADD.symbol -> OperationButton(key, Operation.ADD, onIntent, itemModifier)
                            Operation.SUBTRACT.symbol -> OperationButton(key, Operation.SUBTRACT, onIntent, itemModifier)
                            Operation.MULTIPLY.symbol -> OperationButton(key, Operation.MULTIPLY, onIntent, itemModifier)
                            Operation.DIVIDE.symbol -> OperationButton(key, Operation.DIVIDE, onIntent, itemModifier)
                            Operation.MODULO.symbol -> OperationButton(key, Operation.MODULO, onIntent, itemModifier)
                            "=" -> EqualsButton(key, onIntent, itemModifier)
                            "Clear" -> SpecialButton("C", { onIntent(ClearIntent) }, itemModifier)
                            "⌫" -> SpecialButton(key, { onIntent(BackspaceIntent) }, itemModifier)
                            else -> {
                                val digitChar = key.first()
                                val isEnabled = currentSystemDigits.contains(digitChar)
                                val colorAnimatedButton = animateColorAsState(
                                    targetValue = if (isEnabled) {
                                        colorScheme.surfaceContainerHighest
                                    } else {
                                        colorScheme.surfaceContainerLow
                                    },
                                    animationSpec = MaterialTheme.motionScheme.defaultEffectsSpec(),
                                    label = "Digit button color"
                                )
                                CalculatorButton(
                                    text = key,
                                    onClick = { onIntent(DigitInputIntent(digitChar)) },
                                    enabled = isEnabled,
                                    color = colorAnimatedButton.value,
                                    contentColor = colorScheme.onSurface,
                                    modifier = itemModifier
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
