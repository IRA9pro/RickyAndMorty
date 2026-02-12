package com.example.rickyandmorty.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InfoDto(
    @SerialName( value = "count")
    val count: Int? = null,
    @SerialName( value = "pages")
    val pages: Int? = null,
    @SerialName( value = "next")
    val next: String? = null,
    @SerialName( value = "prev")
    val prev: String? = null
)