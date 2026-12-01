package com.example.pokedex_generacion5.Repository

import com.example.pokedex_generacion5.Data.BaseStatistics
import com.example.pokedex_generacion5.Data.EffectivenessResume
import com.example.pokedex_generacion5.Data.PokemonFullDetails
import com.example.pokedex_generacion5.Data.PokemonResume
import com.example.pokedex_generacion5.Data.SecuencyFrame
import com.example.pokedex_generacion5.Data.TypeEffectiveness
import com.example.pokedex_generacion5.Data.Variants
import com.example.pokedex_generacion5.Network.PokeApiDamageRelations
import com.example.pokedex_generacion5.Network.PokeApiService
import com.example.pokedex_generacion5.Network.RetrofitClient

class PokemonRepository(
    private val apiService: PokeApiService = RetrofitClient.apiService
) {
    private var cachedCatalog: List<PokemonResume>? = null
    private val typeCache = mutableMapOf<String, PokeApiDamageRelations>()

    suspend fun getGen5Catalog(): List<PokemonResume> {
        cachedCatalog?.let { return it }

        val response = apiService.getGen5PokemonList()
        val list = response.results.mapIndexed { index, item ->
            val id = extractIdFromUrl(item.url) ?: (index + 494)
            val nameFormatted = capitalizeName(item.name)
            val spriteUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
            PokemonResume(
                id = id,
                apiName = item.name,
                shownName = nameFormatted,
                thumnailImageURL = spriteUrl
            )
        }
        cachedCatalog = list
        return list
    }

    suspend fun getPokemonDetail(nameOrId: String): PokemonFullDetails {
        val detail = apiService.getPokemonDetail(nameOrId.lowercase().trim())
        val pokemonTypes = detail.types.sortedBy { it.slot }.map { it.type.name }

        // Cargar las relaciones de daño de cada tipo (usando caché)
        val relationsMap = mutableMapOf<String, PokeApiDamageRelations>()
        for (type in pokemonTypes) {
            relationsMap[type] = getTypeRelationsCached(type)
        }

        val effectiveness = calculateEffectiveness(pokemonTypes, relationsMap)

        val statsList = detail.stats.map { statSlot ->
            val tag = mapStatName(statSlot.stat.name)
            BaseStatistics(
                apiKey = statSlot.stat.name,
                tagType = tag,
                value = statSlot.baseStat
            )
        }

        val variantsMap = mapOf(
            Variants.PREDETERMINADA to detail.sprites.frontDefault,
            Variants.HEMBRA to detail.sprites.frontFemale,
            Variants.SHINY to detail.sprites.frontShiny,
            Variants.HEMBRA_SHINY to detail.sprites.frontShinyFemale
        )

        val imageSecuency = listOfNotNull(
            detail.sprites.frontDefault?.let { SecuencyFrame(Variants.PREDETERMINADA.tagType, it) },
            detail.sprites.frontFemale?.let { SecuencyFrame(Variants.HEMBRA.tagType, it) },
            detail.sprites.frontShiny?.let { SecuencyFrame(Variants.SHINY.tagType, it) },
            detail.sprites.frontShinyFemale?.let { SecuencyFrame(Variants.HEMBRA_SHINY.tagType, it) }
        )

        return PokemonFullDetails(
            id = detail.id,
            apiName = detail.name,
            shownName = capitalizeName(detail.name),
            heightMts = detail.height / 10.0,
            weightKgs = detail.weight / 10.0,
            types = pokemonTypes,
            statistics = statsList,
            variants = variantsMap,
            imageSecuency = imageSecuency,
            effectiveness = effectiveness
        )
    }

    suspend fun getTypeRelationsCached(typeName: String): PokeApiDamageRelations {
        val key = typeName.lowercase()
        typeCache[key]?.let { return it }

        val typeDetail = apiService.getTypeDetail(key)
        typeCache[key] = typeDetail.damageRelations
        return typeDetail.damageRelations
    }

    /**
     * Función pura y testeable para calcular la efectividad de tipos.
     */
    fun calculateEffectiveness(
        pokemonTypes: List<String>,
        relationsMap: Map<String, PokeApiDamageRelations>
    ): EffectivenessResume {
        val allTypes = listOf(
            "normal", "fire", "water", "electric", "grass", "ice",
            "fighting", "poison", "ground", "flying", "psychic", "bug",
            "rock", "ghost", "dragon", "dark", "steel", "fairy"
        )

        val weaknesses = mutableListOf<TypeEffectiveness>()
        val resistances = mutableListOf<TypeEffectiveness>()
        val immunities = mutableListOf<TypeEffectiveness>()

        for (attacker in allTypes) {
            var factor = 1.0
            for (pType in pokemonTypes) {
                val rel = relationsMap[pType.lowercase()] ?: continue
                when {
                    rel.noDamageFrom.any { it.name.equals(attacker, ignoreCase = true) } -> {
                        factor *= 0.0
                    }
                    rel.doubleDamageFrom.any { it.name.equals(attacker, ignoreCase = true) } -> {
                        factor *= 2.0
                    }
                    rel.halfDamageFrom.any { it.name.equals(attacker, ignoreCase = true) } -> {
                        factor *= 0.5
                    }
                }
            }

            when {
                factor == 0.0 -> immunities.add(TypeEffectiveness(attacker, 0.0))
                factor > 1.0 -> weaknesses.add(TypeEffectiveness(attacker, factor))
                factor < 1.0 -> resistances.add(TypeEffectiveness(attacker, factor))
            }
        }

        val strengths = pokemonTypes.flatMap { pType ->
            relationsMap[pType.lowercase()]?.doubleDamageTo?.map { it.name }.orEmpty()
        }.distinct()

        return EffectivenessResume(
            weakness = weaknesses,
            resistances = resistances,
            immunities = immunities,
            strengths = strengths
        )
    }

    private fun extractIdFromUrl(url: String): Int? {
        val cleanUrl = url.trimEnd('/')
        return cleanUrl.substringAfterLast('/').toIntOrNull()
    }

    private fun capitalizeName(name: String): String {
        return name.split("-").joinToString("-") { word ->
            word.replaceFirstChar { if (it.isLowerCase()) it.titlecase() else it.toString() }
        }
    }

    private fun mapStatName(statName: String): String = when (statName.lowercase()) {
        "hp" -> "PS"
        "attack" -> "Ataque"
        "defense" -> "Defensa"
        "special-attack" -> "At. Esp."
        "special-defense" -> "Def. Esp."
        "speed" -> "Velocidad"
        else -> statName.replaceFirstChar { it.uppercase() }
    }
}