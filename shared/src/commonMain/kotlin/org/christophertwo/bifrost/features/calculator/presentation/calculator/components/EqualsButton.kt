package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.CalculatorIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.EqualsIntent

@Composable
fun EqualsButton(
    text: String,
    onIntent: (CalculatorIntent) -> Unit,
    modifier: Modifier
) {
    CalculatorButton(
        text = text,
        onClick = { onIntent(EqualsIntent) },
        color = colorScheme.tertiary,
        contentColor = colorScheme.onTertiary,
        modifier = modifier
    )
}
