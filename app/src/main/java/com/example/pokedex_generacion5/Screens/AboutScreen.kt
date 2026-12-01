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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Models.AboutBlockModel
import com.example.pokedex_generacion5.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreen(onReturn: () -> Unit){
    Scaffold(
        containerColor = UnovaBgDark,
        topBar = {
            PokeBar(title = stringResource(R.string.about_title), onReturn = onReturn)
        }
    ){ padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ){
            AboutBlockModel(
                title = stringResource(R.string.app_name),
                description = "Aplicación Android desarrollada en Kotlin y Jetpack Compose para explorar los 156 Pokémon de la 5ta generación (#494 Victini al #649 Genesect), permite buscar por nombre, visualizar variantes y secuencias de imágenes, y calcular efectividad por tipo."
            )
            AboutBlockModel(
                title = "Integrantes",
                description = stringResource(R.string.creator_names)
            )
            AboutBlockModel(
                title = "Información académica",
                description = "${stringResource(R.string.institution_info)}\nAsignatura: ${stringResource(R.string.subject_name)}\nGrupo: ${stringResource(R.string.academic_group)}\nVersión: ${stringResource(R.string.app_version)}"
            )
            AboutBlockModel(
                title = "Créditos generales",
                description = stringResource(R.string.data_credits)
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}