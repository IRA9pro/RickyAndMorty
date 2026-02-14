package com.example.rickyandmorty.domain.usecase

import com.example.rickyandmorty.domain.model.CharacterParams
import com.example.rickyandmorty.domain.model.CharacterResponse
import com.example.rickyandmorty.domain.repository.CharacterRepository
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult

class GetCharactersUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(params: CharacterParams): DataResult<CharacterResponse, AppError> =
        repository.getCharacters(params)
}