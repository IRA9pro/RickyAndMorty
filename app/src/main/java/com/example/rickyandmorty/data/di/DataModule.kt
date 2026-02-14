package com.example.rickyandmorty.data.di

import com.example.rickyandmorty.data.repository.RealCharacterRepository
import com.example.rickyandmorty.domain.repository.CharacterRepository
import org.koin.dsl.module

val dataModule = module {
    single<CharacterRepository> { RealCharacterRepository(client = get()) }
}