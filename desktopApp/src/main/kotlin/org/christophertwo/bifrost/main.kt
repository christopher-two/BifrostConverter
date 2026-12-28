package org.christophertwo.bifrost

import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import org.christophertwo.bifrost.di.initKoin
import org.christophertwo.bifrost.resources.Res
import org.christophertwo.bifrost.resources.icono
import org.jetbrains.compose.resources.painterResource

fun main() {
    initKoin()

    application {
        Window(
            onCloseRequest = ::exitApplication,
            title = "Bifröst Converter",
            resizable = false,
            icon = painterResource(Res.drawable.icono),
            state = rememberWindowState(
                width = 600.dp,
                height = 800.dp
            )
        ) {
            App()
        }
    }
}
