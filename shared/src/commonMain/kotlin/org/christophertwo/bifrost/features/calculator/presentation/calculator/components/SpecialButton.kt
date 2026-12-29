package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SpecialButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier
) {
    CalculatorButton(
        text = text,
        onClick = onClick,
        color = colorScheme.tertiaryContainer,
        contentColor = colorScheme.onTertiaryContainer,
        modifier = modifier
    )
}
