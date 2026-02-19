package com.example.rickyandmorty.ui.di

import com.example.rickyandmorty.ui.screens.characters.CharacterListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val uiModule = module {
    viewModelOf(::CharacterListViewModel)
}