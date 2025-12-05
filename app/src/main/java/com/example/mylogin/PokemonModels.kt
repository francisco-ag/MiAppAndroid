package com.example.mylogin

data class PokemonResponse(
    val name: String,
    val sprites: Sprite
)

data class Sprite(
    val front_default: String
)

data class PokemonListResponse(
    val results: List<PokemonItem>
)

data class PokemonItem(
    val name: String,
    val url: String
)