package com.example.pokedex_generacion5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex_generacion5.Misc.PokedexUnovaTheme
import com.example.pokedex_generacion5.Misc.Rutes
import com.example.pokedex_generacion5.Screens.*

class MainActivity : ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent{
            PokedexUnovaTheme {
                PokedexNavegation()
            }
        }
    }
}

@Composable
fun PokedexNavegation(){
    val navController = rememberNavController()
    var searchText by rememberSaveable { mutableStateOf("") }

    NavHost(navController = navController, startDestination = Rutes.Start.rute){
        // Pantalla de inicio
        composable(Rutes.Start.rute){
            StartScreen(
                onExplore = {
                    navController.navigate(Rutes.Catalog.rute)
                },
                onAbout = {
                    navController.navigate(Rutes.About.rute)
                }
            )
        }

        // Catalogo de Pokemon
        composable(Rutes.Catalog.rute){
            CatalogScreen(
                searchText = searchText,
                onSearchTextChange = {
                    searchText = it
                },
                onPokemonClick = { apiName ->
                    navController.navigate(Rutes.Detail.createRute(apiName))
                },
                onReturn = {
                    navController.popBackStack()
                },
                onAbout = {
                    navController.navigate(Rutes.About.rute)
                }
            )
        }

        // Detalles del Pokemon
        composable(
            route = Rutes.Detail.rute,
            arguments = listOf(navArgument("pokemonName") { type = NavType.StringType })
        ){
            backStackEntry -> val nombre = backStackEntry.arguments?.getString("pokemonName") ?: "victini"

            DetailScreen(
                pokemonApiName = nombre,
                onReturn = {
                    navController.popBackStack()
                },
                onAbout = {
                    navController.navigate(Rutes.About.rute)
                }
            )
        }

        // Acerca de
        composable(Rutes.About.rute) {
            AboutScreen(
                onReturn = { navController.popBackStack() }
            )
        }
    }
}