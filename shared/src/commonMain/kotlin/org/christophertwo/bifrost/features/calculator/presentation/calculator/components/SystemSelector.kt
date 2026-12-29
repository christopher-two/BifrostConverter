package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.ToggleButton
import androidx.compose.material3.ToggleButtonDefaults
import androidx.compose.material3.ToggleButtonShapes
import androidx.compose.material3.ToggleButtonSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import org.christophertwo.bifrost.features.calculator.domain.model.NumeralSystem
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.CalculatorIntent
import org.christophertwo.bifrost.features.calculator.presentation.calculator.intent.ChangeSystemIntent

@Composable
fun SystemSelector(
    currentSystem: NumeralSystem,
    onIntent: (CalculatorIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val shapes = ToggleButtonShapes(
        shape = MaterialTheme.shapes.large,
        pressedShape = MaterialTheme.shapes.medium,
        checkedShape = MaterialTheme.shapes.extraLarge
    )

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        NumeralSystem.entries.forEach { system ->
            ToggleButton(
                checked = currentSystem == system,
                onCheckedChange = { onIntent(ChangeSystemIntent(system)) },
                modifier = Modifier.weight(1f),
                buttonSize = ToggleButtonSize.Medium,
                shapes = shapes,
                colors = ToggleButtonDefaults.colors(
                    containerColor = colorScheme.surfaceContainerHigh,
                    contentColor = colorScheme.onSurfaceVariant,
                    checkedContainerColor = colorScheme.primary,
                    checkedContentColor = colorScheme.onPrimary
                )
            ) {
                Text(
                    text = system.displayName,
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
