package com.example.rickyandmorty.domain.di

import com.example.rickyandmorty.domain.usecase.GetCharacterByIdUseCase
import com.example.rickyandmorty.domain.usecase.GetCharactersByIdsUseCase
import com.example.rickyandmorty.domain.usecase.GetCharactersPageSourceUseCase
import com.example.rickyandmorty.domain.usecase.GetCharactersTotalInfoUseCase
import com.example.rickyandmorty.domain.usecase.GetCharactersUseCase
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.module

val domainModule = module {
    factoryOf(constructor = ::GetCharactersUseCase)
    factoryOf(constructor = ::GetCharacterByIdUseCase)
    factoryOf(constructor = ::GetCharactersByIdsUseCase)
    factoryOf(constructor = ::GetCharactersPageSourceUseCase)
    factoryOf(constructor = ::GetCharactersTotalInfoUseCase)
}