package com.example.rickyandmorty.data.datasource

import com.example.rickyandmorty.data.mapper.toDomain
import com.example.rickyandmorty.data.model.CharacterRequest
import com.example.rickyandmorty.data.model.CharacterResponseDto
import com.example.rickyandmorty.domain.model.CharacterResponse
import com.example.rickyandmorty.network.model.AppError
import com.example.rickyandmorty.network.model.DataResult
import com.example.rickyandmorty.network.model.map
import com.example.rickyandmorty.network.util.safeGet
import io.ktor.client.HttpClient
import kotlinx.coroutines.Dispatchers

class CharacterApiService(
    private val client: HttpClient
) {
    suspend fun getCharacters(request: CharacterRequest): DataResult<CharacterResponse, AppError> =
        client.safeGet<CharacterResponseDto>(url = "character", dispatcher = Dispatchers.IO) {
            url.parameters.apply {
                append(name = "page", value = request.page.toString())
                request.query?.let { append(name = " name ", value = it) }
                request.status?.let { append(name = "status", value = it) }
                request.species?.let { append(name = "species", value = it) }
                request.gender?.let { append(name = "gender", value = it) }
                request.type?.let { append(name = "type", value = it) }
            }
        }.map {
            it.toDomain()
        }
}