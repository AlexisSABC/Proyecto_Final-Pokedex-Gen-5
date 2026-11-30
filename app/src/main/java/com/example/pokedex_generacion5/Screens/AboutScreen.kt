package com.example.pokedex_generacion5.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pokedex_generacion5.Models.AboutBlockModel
import com.example.pokedex_generacion5.Misc.UnovaBgDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(onReturn: () -> Unit){
    Scaffold(
        containerColor = UnovaBgDark,
        topBar = {
            PokeBar(title = "Acerca de", onReturn = onReturn)
        }
    ){ padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ){
            AboutBlockModel(
                title = "Pokédex Unova (Generación V)",
                description = "Aplicación Android desarrollada en Kotlin y Jetpack Compose para explorar los 156 Pokémon de la región de Unova (#494 Victini al #649 Genesect), permite buscar por nombre, visualizar variantes y secuencias de imágenes, y calcular efectividad por tipo."
            )
            AboutBlockModel(
                title = "Integrantes",
                description = "-) Oscar Leyva Herrera \n-) Alexis Samaniego Aguilar"
            )
            AboutBlockModel(
                title = "Información académica",
                description = "Universidad Autónoma de Baja California \nFacultad de Ingeniería \nAsignatura: Programación de dispositivos móviles\nVersión de la aplicación: 1.0.0"
            )
            AboutBlockModel(
                title = "Créditos generales",
                description = "Datos y sprites proporcionados por PokéAPI (https://pokeapi.co/).\nReferencia del catálogo de Generación 5 basada en Pokédex Universal (Unova).\nPokémon y todos sus nombres e imágenes son marcas registradas de Nintendo, Game Freak y The Pokémon Company. Uso estrictamente con fines académico."
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}