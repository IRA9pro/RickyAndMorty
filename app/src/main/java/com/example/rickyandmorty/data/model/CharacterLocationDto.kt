package com.example.rickyandmorty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterLocationDto(
    @SerialName(value = "name")
    val name: String? = null,
    @SerialName(value = "url")
    val url: String? = null
)