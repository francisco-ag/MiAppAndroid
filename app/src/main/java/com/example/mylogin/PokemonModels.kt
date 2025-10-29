package com.example.mylogin


//data class PokemonResponse(
//    val count: Int,
//    val next: String?,
//    val previous: String?,
//    val results: List<Pokemon>
//)
data class PokemonResponse(
    val name: String,
    val sprites: Sprite
)

//data class Pokemon(
//    val name: String,
//    val url: String
//)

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