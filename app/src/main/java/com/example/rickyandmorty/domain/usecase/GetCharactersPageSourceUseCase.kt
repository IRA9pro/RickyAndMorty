package com.example.rickyandmorty.domain.usecase

import androidx.paging.PagingData
import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.model.CharacterParams
import com.example.rickyandmorty.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow

class GetCharactersPageSourceUseCase(
    private val repository: CharacterRepository
) {
    operator fun invoke(params: CharacterParams): Flow<PagingData<Character>> =
        repository.getCharactersPageSource(params)
}