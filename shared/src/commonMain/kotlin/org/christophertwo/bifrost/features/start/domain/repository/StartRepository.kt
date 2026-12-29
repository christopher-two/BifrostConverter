package org.christophertwo.bifrost.features.start.domain.repository

import org.christophertwo.bifrost.features.start.domain.model.StartContent

interface StartRepository {
    fun getContent(): StartContent
}
