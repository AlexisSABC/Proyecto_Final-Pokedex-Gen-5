package com.example.pokedex_generacion5.Network

import com.google.gson.annotations.SerializedName

data class PokeApiListResponse(
    @SerializedName("count") val count: Int,
    @SerializedName("results") val results: List<PokeApiNamedResource>
)

data class PokeApiNamedResource(
    @SerializedName("name") val name: String,
    @SerializedName("url") val url: String
)

data class PokeApiDetailResponse(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("height") val height: Int,
    @SerializedName("weight") val weight: Int,
    @SerializedName("types") val types: List<PokeApiTypeSlot>,
    @SerializedName("stats") val stats: List<PokeApiStatSlot>,
    @SerializedName("sprites") val sprites: PokeApiSprites
)

data class PokeApiTypeSlot(
    @SerializedName("slot") val slot: Int,
    @SerializedName("type") val type: PokeApiNamedResource
)

data class PokeApiStatSlot(
    @SerializedName("base_stat") val baseStat: Int,
    @SerializedName("stat") val stat: PokeApiNamedResource
)

data class PokeApiSprites(
    @SerializedName("front_default") val frontDefault: String?,
    @SerializedName("front_female") val frontFemale: String?,
    @SerializedName("front_shiny") val frontShiny: String?,
    @SerializedName("front_shiny_female") val frontShinyFemale: String?
)

data class PokeApiTypeDetailResponse(
    @SerializedName("name") val name: String,
    @SerializedName("damage_relations") val damageRelations: PokeApiDamageRelations
)

data class PokeApiDamageRelations(
    @SerializedName("double_damage_from") val doubleDamageFrom: List<PokeApiNamedResource>,
    @SerializedName("half_damage_from") val halfDamageFrom: List<PokeApiNamedResource>,
    @SerializedName("no_damage_from") val noDamageFrom: List<PokeApiNamedResource>,
    @SerializedName("double_damage_to") val doubleDamageTo: List<PokeApiNamedResource>
)