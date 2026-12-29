package org.christophertwo.bifrost

import androidx.compose.ui.window.ComposeViewport
import org.christophertwo.bifrost.di.initKoin

fun main() {
    initKoin()

    ComposeViewport {
        App()
    }
}
