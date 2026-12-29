package org.christophertwo.bifrost.features.start.data.repository

import org.christophertwo.bifrost.features.start.domain.model.StartContent
import org.christophertwo.bifrost.features.start.domain.repository.StartRepository

class StartRepositoryImpl : StartRepository {
    override fun getContent(): StartContent = StartContent()
}
