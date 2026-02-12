package com.example.rickyandmorty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CharacterDto(
    @SerialName(value = "id")
    val id: Int? = null,
    @SerialName(value = "name")
    val name: String? = null,
    @SerialName(value = "status")
    val status: String? = null,
    @SerialName(value = "species")
    val species: String? = null,
    @SerialName(value = "type")
    val type: String? = null,
    @SerialName(value = "gender")
    val gender: String? = null,
    @SerialName(value = "origin")
    val origin: CharacterLocationDto? = null,
    @SerialName(value = "Location")
    val characterLocation: CharacterLocationDto? = null,
    @SerialName(value = "image")
    val image: String? = null,
    @SerialName(value = "episode")
    val episode: List<String>? = null,
    @SerialName(value = "url")
    val url: String? = null,
    @SerialName(value = "created")
    val created: String? = null
)