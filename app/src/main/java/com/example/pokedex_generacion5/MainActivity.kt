package com.example.pokedex_generacion5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pokedex_generacion5.Misc.PokedexUnovaTheme
import com.example.pokedex_generacion5.Misc.Rutes
import com.example.pokedex_generacion5.Screens.AboutScreen
import com.example.pokedex_generacion5.Screens.CatalogScreen
import com.example.pokedex_generacion5.Screens.DetailScreen
import com.example.pokedex_generacion5.Screens.StartScreen
import com.example.pokedex_generacion5.ViewModel.PokemonViewModel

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
fun PokedexNavegation(
    pokemonViewModel: PokemonViewModel = viewModel()
){
    val navController = rememberNavController()
    val catalogState by pokemonViewModel.catalogState.collectAsState()
    val detailState by pokemonViewModel.detailState.collectAsState()
    val searchText by pokemonViewModel.searchText.collectAsState()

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

        // Catálogo de Pokémon
        composable(Rutes.Catalog.rute){
            CatalogScreen(
                catalogState = catalogState,
                searchText = searchText,
                onSearchTextChange = { pokemonViewModel.onSearchTextChange(it) },
                onRetry = { pokemonViewModel.loadCatalog() },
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

        // Detalles del Pokémon
        composable(
            route = Rutes.Detail.rute,
            arguments = listOf(navArgument("pokemonName") { type = NavType.StringType })
        ){ backStackEntry ->
            val nombre = backStackEntry.arguments?.getString("pokemonName") ?: "victini"

            LaunchedEffect(nombre) {
                pokemonViewModel.loadPokemonDetail(nombre)
            }

            DetailScreen(
                detailState = detailState,
                onRetry = { pokemonViewModel.loadPokemonDetail(nombre) },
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