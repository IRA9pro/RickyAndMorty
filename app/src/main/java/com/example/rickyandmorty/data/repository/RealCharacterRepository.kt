package com.example.rickyandmorty.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.rickyandmorty.data.datasource.CharacterPageSource
import com.example.rickyandmorty.data.mapper.toDomain
import com.example.rickyandmorty.data.model.CharacterDto
import com.example.rickyandmorty.data.model.CharacterResponseDto
import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.model.CharacterParams
import com.example.rickyandmorty.domain.model.CharacterResponse
import com.example.rickyandmorty.domain.model.Info
import com.example.rickyandmorty.domain.repository.CharacterRepository
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import com.example.rickyandmorty.network.model.map
import com.example.rickyandmorty.network.util.safeGet
import io.ktor.client.HttpClient
import io.ktor.utils.io.ioDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn

class RealCharacterRepository(
    private val client: HttpClient
) : CharacterRepository {
    override fun getCharactersPageSource(params: CharacterParams): Flow<PagingData<Character>> =
        Pager(
            config = PagingConfig(pageSize = 20, prefetchDistance = 20, false),
            pagingSourceFactory = {
                CharacterPageSource(requestParams = params) { params -> getCharacters(params)}
            }
        ).flow.flowOn(Dispatchers.IO)

    override suspend fun getCharacters(params: CharacterParams): DataResult<CharacterResponse, AppError> =
        client.safeGet<CharacterResponseDto>(url = "character", dispatcher = Dispatchers.IO) {
            url.parameters.apply {
                append(name = "page", value = params.page.toString())
                params.query?.let { append(name = "name", value = it) }
                params.status?.let { append(name = "status", value = it) }
                params.species?.let { append(name = "species", value = it) }
                params.gender?.let { append(name = "gender", value = it) }
                params.type?.let { append(name = "type", value = it) }
            }
        }.map { it.toDomain() }

    override suspend fun getCharacterById(characterId: Int): DataResult<Character, AppError> =
        client.safeGet<CharacterDto>(url = "character/${characterId}", dispatcher = Dispatchers.IO)
            .map { it.toDomain() }

    override suspend fun getCharactersByIds(characterIds: List<Int>): DataResult<List<Character>, AppError> =
        client.safeGet<List<CharacterDto>>(url = "character/${
        characterIds.joinToString(separator = ",", prefix = "[", postfix = "]")
    }", dispatcher = ioDispatcher()).map { result -> result.map { it.toDomain() } }

    override suspend fun getCharactersTotalInfo(): DataResult<Info, AppError> =
        client.safeGet<CharacterResponseDto>(url = "character?page=1", dispatcher = Dispatchers.IO)
            .map { it. info ?. toDomain()
                ?: throw Exception("Не удалось получить информацию о персонажах") }

}