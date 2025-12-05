package com.example.mylogin

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Path

interface PokeApiService {
    @GET("pokemon/{name}")
    fun getPokemon(@Path("name") name : String): Call<PokemonResponse>

    @GET("pokemon")
    fun getPokemonList(@Query("limit") limit: Int=20) : Call<PokemonListResponse>
}