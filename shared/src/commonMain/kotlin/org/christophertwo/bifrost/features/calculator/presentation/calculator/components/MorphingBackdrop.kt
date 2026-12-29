@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun MorphingBackdrop(
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val transition = rememberInfiniteTransition(label = "morphing_backdrop")
    val primaryProgress = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 16_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "primary_morph"
    )
    val secondaryProgress = transition.animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 18_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "secondary_morph"
    )

    Box(modifier = modifier) {
        MorphingShape(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .size(280.dp)
                .offset(x = 76.dp, y = (-72).dp),
            start = MaterialShapes.Cookie9Sided,
            end = MaterialShapes.SoftBurst,
            color = colorScheme.primary.copy(alpha = 0.16f),
            progress = { primaryProgress.value }
        )
        MorphingShape(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .size(240.dp)
                .offset(x = (-68).dp, y = 96.dp),
            start = MaterialShapes.Cookie6Sided,
            end = MaterialShapes.Clover4Leaf,
            color = colorScheme.tertiary.copy(alpha = 0.12f),
            progress = { secondaryProgress.value }
        )
    }
}
