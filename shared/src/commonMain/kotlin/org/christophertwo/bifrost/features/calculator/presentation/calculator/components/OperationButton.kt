package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.christophertwo.bifrost.features.calculator.domain.model.Operation
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.CalculatorIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.OperationInputIntent

@Composable
fun OperationButton(
    text: String,
    operation: Operation,
    onIntent: (CalculatorIntent) -> Unit,
    modifier: Modifier
) {
    CalculatorButton(
        text = text,
        onClick = { onIntent(OperationInputIntent(operation)) },
        color = colorScheme.secondaryContainer,
        contentColor = colorScheme.onSecondaryContainer,
        modifier = modifier
    )
}
