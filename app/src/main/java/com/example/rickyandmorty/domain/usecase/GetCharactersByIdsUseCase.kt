package com.example.rickyandmorty.domain.usecase

import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.repository.CharacterRepository
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult

class GetCharactersByIdsUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(characterIds: List<Int>): DataResult<List<Character>, AppError> =
        repository.getCharactersByIds(characterIds)
}