package com.example.pokedex_generacion5.Network

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

object PokeApiConstants {
    const val BASE_URL = "https://pokeapi.co/api/v2/"
    const val GEN5_LIMIT = 156
    const val GEN5_OFFSET = 493
}

interface PokeApiService {
    @GET("pokemon")
    suspend fun getGen5PokemonList(
        @Query("limit") limit: Int = PokeApiConstants.GEN5_LIMIT,
        @Query("offset") offset: Int = PokeApiConstants.GEN5_OFFSET
    ): PokeApiListResponse

    @GET("pokemon/{nameOrId}")
    suspend fun getPokemonDetail(
        @Path("nameOrId") nameOrId: String
    ): PokeApiDetailResponse

    @GET("type/{name}")
    suspend fun getTypeDetail(
        @Path("name") name: String
    ): PokeApiTypeDetailResponse
}