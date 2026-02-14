package com.example.rickyandmorty.data.mapper

import com.example.rickyandmorty.data.model.CharacterDto
import com.example.rickyandmorty.data.model.CharacterLocationDto
import com.example.rickyandmorty.data.model.CharacterResponseDto
import com.example.rickyandmorty.data.model.InfoDto
import com.example.rickyandmorty.domain.model.Character
import com.example.rickyandmorty.domain.model.CharacterLocation
import com.example.rickyandmorty.domain.model.CharacterResponse
import com.example.rickyandmorty.domain.model.Info

fun CharacterResponseDto.toDomain() =
    CharacterResponse(
        info = this.info?.toDomain() ?: Info(count = -1, pages = -1, next = "", prev = ""),
        results = this.results?.map { it.toDomain() } ?: emptyList()
    )

fun CharacterDto.toDomain() =
    Character(
        id = this.id ?: 0,
        name = this.name.orEmpty(),
        status = this.status.orEmpty(),
        species = this.species.orEmpty(),
        type = this.type.orEmpty(),
        gender = this.gender.orEmpty(),
        origin = this.origin?.toDomain() ?: CharacterLocation(name = "", url = ""),
        characterLocation = this.characterLocation?.toDomain() ?: CharacterLocation(
            name = "",
            url = ""
        ),
        image = this.image.orEmpty(),
        episode = this.episode.orEmpty(),
        url = this.url.orEmpty(),
        created = this.created.orEmpty()
    )

fun CharacterLocationDto.toDomain() =
    CharacterLocation(
        name = name.orEmpty(),
        url = url.orEmpty()
    )

fun InfoDto.toDomain() =
    Info(
        count = this.count ?: 0,
        pages = this.pages ?: 0,
        next = this.next ?: "",
        prev = this.prev ?: ""
    )