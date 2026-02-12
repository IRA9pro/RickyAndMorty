package com.example.rickyandmorty.domain.repository

import androidx.paging.PagingData
import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.model.Info
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getCharacters(character: Character): Flow<PagingData<Character>>

    suspend fun getCharacterById(characterId: Int): DataResult<Character, AppError>

    suspend fun getCharactersTotalInfo(): DataResult<Info, AppError>
}