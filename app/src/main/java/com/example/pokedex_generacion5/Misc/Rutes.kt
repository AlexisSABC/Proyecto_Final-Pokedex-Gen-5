package com.example.pokedex_generacion5.Misc

sealed class Rutes(val rute: String) {
    object Start : Rutes("start")
    object Catalog : Rutes("catalog")
    object About : Rutes("about")
    object Detail : Rutes("detail/{pokemonName}"){
        fun createRute(name: String): String {
            return "detail/$name"
        }
    }
}