@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package org.christophertwo.bifrost.features.calculator.presentation.calculator.components

import androidx.compose.foundation.Canvas
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialShapes
import androidx.compose.material3.toPath
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.graphics.shapes.Morph
import androidx.graphics.shapes.RoundedPolygon

@Composable
fun MorphingShape(
    modifier: Modifier = Modifier,
    start: RoundedPolygon = MaterialShapes.Cookie9Sided,
    end: RoundedPolygon = MaterialShapes.SoftBurst,
    color: Color,
    progress: () -> Float
) {
    val morph = remember(start, end) { Morph(start, end) }
    val path = remember { Path() }

    Canvas(modifier = modifier) {
        val shapePath = morph.toPath(
            progress = progress().coerceIn(0f, 1f),
            path = path
        )
        withTransform({
            scale(scaleX = size.width, scaleY = size.height, pivot = Offset.Zero)
        }) {
            drawPath(path = shapePath, color = color)
        }
    }
}
