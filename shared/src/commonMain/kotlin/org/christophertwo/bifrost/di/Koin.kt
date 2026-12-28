package org.christophertwo.bifrost.di

import org.koin.core.context.startKoin
import org.koin.core.logger.Level
import org.koin.mp.KoinPlatformTools

fun initKoin() {
    if (KoinPlatformTools.defaultContext().getOrNull() != null) return

    startKoin {
        printLogger(Level.DEBUG)
        modules(ViewmodelModule)
    }
}
