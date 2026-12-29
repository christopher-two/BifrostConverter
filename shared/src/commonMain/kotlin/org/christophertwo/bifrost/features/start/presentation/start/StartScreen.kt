package org.christophertwo.bifrost.features.start.presentation.start

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.christophertwo.bifrost.features.start.presentation.start.components.backgroundAnimated
import org.christophertwo.bifrost.features.start.presentation.start.effect.NavigateToCalculatorEffect
import org.christophertwo.bifrost.features.start.presentation.start.intent.StartClickedIntent
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun StartScreen(
    onNavigateToCalculator: () -> Unit,
    viewModel: StartViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel, onNavigateToCalculator) {
        viewModel.effect.collect { effect ->
            when (effect) {
                NavigateToCalculatorEffect -> onNavigateToCalculator()
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = backgroundAnimated(
                    colorPrimary = colorScheme.background,
                    colorSecondary = colorScheme.primaryContainer
                )
            )
            .clickable {
                viewModel.onIntent(StartClickedIntent)
            },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = state.content.productLabel,
            fontSize = 16.sp,
            fontWeight = FontWeight.Light,
            color = colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = state.content.title,
            fontSize = 50.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
        )
        Text(
            text = state.content.subtitle,
            fontSize = 16.sp,
            fontWeight = FontWeight.Light,
            color = colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = state.content.actionLabel,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
        )
        Spacer(modifier = Modifier.weight(0.1f))
    }
}
