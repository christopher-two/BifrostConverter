@file:OptIn(ExperimentalMaterial3ExpressiveApi::class)

package org.christophertwo.bifrost.ui.theme

import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.materialkolor.PaletteStyle
import com.materialkolor.material3.DynamicMaterialExpressiveTheme

@Composable
fun BifrostTheme(
    content: @Composable () -> Unit
) {
    DynamicMaterialExpressiveTheme(
        seedColor = Color(0xFF5A1559),
        isDark = true,
        style = PaletteStyle.Expressive,
        motionScheme = MotionScheme.expressive(),
        shapes = Shapes(),
        content = content
    )
}
