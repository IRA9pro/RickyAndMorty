package com.example.rickyandmorty.ui.screens.characters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.rickyandmorty.domain.model.CharacterParams
import com.example.rickyandmorty.domain.usecase.GetCharactersPageSourceUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class CharacterListViewModel(
    private val getCharactersPageSourceUseCase: GetCharactersPageSourceUseCase
) : ViewModel() {

//    val scope = CoroutineScope(Dispatchers.Main + Supervisordob())

    val pagingData = getCharactersPageSourceUseCase(CharacterParams(1))
    .cachedIn(viewModelScope)
    .stateIn(scope = viewModelScope, started = SharingStarted.Lazily, initialValue = PagingData. empty())
}