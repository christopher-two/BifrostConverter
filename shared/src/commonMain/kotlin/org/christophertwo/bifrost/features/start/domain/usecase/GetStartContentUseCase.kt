package org.christophertwo.bifrost.features.start.domain.usecase

import org.christophertwo.bifrost.features.start.domain.model.StartContent
import org.christophertwo.bifrost.features.start.domain.repository.StartRepository

class GetStartContentUseCase(
    private val repository: StartRepository
) {
    operator fun invoke(): StartContent = repository.getContent()
}
