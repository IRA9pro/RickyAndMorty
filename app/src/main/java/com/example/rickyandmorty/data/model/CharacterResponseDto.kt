package com.example.rickyandmorty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterResponseDto(
    @SerialName( value = "info") val info: InfoDto? = null,
    @SerialName( value = "results") val results: List<CharacterDto>? = null

)