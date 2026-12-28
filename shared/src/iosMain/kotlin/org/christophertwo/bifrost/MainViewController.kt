package org.christophertwo.bifrost

import androidx.compose.ui.window.ComposeUIViewController
import org.christophertwo.bifrost.di.initKoin

fun MainViewController() = ComposeUIViewController { App() }.also { initKoin() }
