package com.example.pokedex_generacion5.Data

data class PokemonResume(
    val id: Int,
    val apiName: String,
    val shownName: String,
    val thumnailImageURL: String
)

data class SecuencyFrame(
    val tagType: String,
    val url: String
)

data class BaseStatistics(
    val apiKey: String,
    val tagType: String,
    val value: Int
)

data class TypeEffectiveness(
    val type: String,
    val multiplier: Double
)

data class EffectivenessResume(
    val weakness: List<TypeEffectiveness>, // x2, x4
    val resistances: List<TypeEffectiveness>, // x0.5, x0.25
    val immunities: List<TypeEffectiveness>, // x0
    val strengths: List<String> // supereficaz al atacar
)

data class PokemonFullDetails(
    val id: Int,
    val apiName: String,
    val shownName: String,
    val heightMts: Double,
    val weightKgs: Double,
    val types: List<String>,
    val statistics: List<BaseStatistics>,
    val variants: Map<Variants, String?>,
    val imageSecuency: List<SecuencyFrame>,
    val effectiveness: EffectivenessResume
)