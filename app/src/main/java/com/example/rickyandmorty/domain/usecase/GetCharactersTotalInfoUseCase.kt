package com.example.rickyandmorty.domain.usecase

import com.example.rickyandmorty.domain.model.Info
import com.example.rickyandmorty.domain.repository.CharacterRepository
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult

class GetCharactersTotalInfoUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(): DataResult<Info, AppError> =
        repository.getCharactersTotalInfo()
}