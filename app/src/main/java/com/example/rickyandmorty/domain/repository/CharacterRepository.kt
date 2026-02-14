package com.example.rickyandmorty.domain.repository

import androidx.paging.PagingData
import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.model.CharacterParams
import com.example.rickyandmorty.domain.model.CharacterResponse
import com.example.rickyandmorty.domain.model.Info
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    fun getCharactersPageSource(params: CharacterParams): Flow<PagingData<Character>>

    suspend fun getCharacters(params: CharacterParams): DataResult<CharacterResponse, AppError>

    suspend fun getCharacterById(characterId: Int): DataResult<Character, AppError>

    suspend fun getCharactersByIds(characterIds: List<Int>): DataResult<List<Character>, AppError>

    suspend fun getCharactersTotalInfo(): DataResult<Info, AppError>
}