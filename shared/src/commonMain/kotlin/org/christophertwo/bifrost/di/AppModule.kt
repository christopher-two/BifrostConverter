package org.christophertwo.bifrost.di

import org.christophertwo.bifrost.features.calculator.data.repository.CalculatorRepositoryImpl
import org.christophertwo.bifrost.features.calculator.domain.repository.CalculatorRepository
import org.christophertwo.bifrost.features.calculator.domain.usecase.BackspaceUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.CalculateUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ChangeNumeralSystemUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.ClearCalculatorUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.EvaluateOperationUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.GetCalculatorSessionUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputDigitUseCase
import org.christophertwo.bifrost.features.calculator.domain.usecase.InputOperationUseCase
import org.christophertwo.bifrost.features.calculator.presentation.calculator.CalculatorViewModel
import org.christophertwo.bifrost.features.start.data.repository.StartRepositoryImpl
import org.christophertwo.bifrost.features.start.domain.repository.StartRepository
import org.christophertwo.bifrost.features.start.domain.usecase.GetStartContentUseCase
import org.christophertwo.bifrost.features.start.presentation.start.StartViewModel
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule: Module = module {
    single<CalculatorRepository> { CalculatorRepositoryImpl() }
    factory { EvaluateOperationUseCase() }
    factory { GetCalculatorSessionUseCase(get()) }
    factory { ChangeNumeralSystemUseCase(get()) }
    factory { InputDigitUseCase(get()) }
    factory { InputOperationUseCase(get(), get()) }
    factory { CalculateUseCase(get(), get()) }
    factory { BackspaceUseCase(get()) }
    factory { ClearCalculatorUseCase(get()) }
    viewModelOf(::CalculatorViewModel)

    single<StartRepository> { StartRepositoryImpl() }
    factory { GetStartContentUseCase(get()) }
    viewModelOf(::StartViewModel)
}
