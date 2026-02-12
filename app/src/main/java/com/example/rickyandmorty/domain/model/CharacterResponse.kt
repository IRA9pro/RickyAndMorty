package com.example.rickyandmorty.domain.model

data class CharacterResponse(
    val info: Info,
    val results: List<Character>
)