package org.christophertwo.bifrost.features.start.presentation.start.state

import org.christophertwo.bifrost.features.start.domain.model.StartContent

data class StartUiState(
    val content: StartContent = StartContent()
)
