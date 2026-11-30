package com.example.pokedex_generacion5.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex_generacion5.Data.PokemonResume
import kotlinx.coroutines.launch
import com.example.pokedex_generacion5.Models.PokemonCard
import com.example.pokedex_generacion5.Misc.UnovaAccentCyan
import com.example.pokedex_generacion5.Misc.UnovaAccentRed
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Misc.UnovaSurface
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    searchText: String,
    onSearchTextChange: (String) -> Unit,
    onPokemonClick: (String) -> Unit,
    onReturn: () -> Unit,
    onAbout: () -> Unit
){
    var fullCatalog by remember { mutableStateOf<List<PokemonResume>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        containerColor = UnovaBgDark,
        topBar = {
            PokeBar(
                title = "Unova - Generación 5",
                subtitle = "#494 Victini - #649 Genesect",
                onReturn = onReturn,
                onAbout = onAbout
            )
        }
    ){ padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)){
            // Campo de busqueda por nombre
            OutlinedTextField(
                value = searchText,
                onValueChange = onSearchTextChange,
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                placeholder = {
                    Text(text = "Buscar Pokémon por nombre", color = UnovaTextSecondary)
                },
                leadingIcon = {
                    Icon(imageVector = Icons.Rounded.Search, contentDescription = "Buscar", tint = UnovaAccentCyan)
                },
                trailingIcon = {
                    if (searchText.isNotEmpty()) {
                        IconButton(onClick = { onSearchTextChange("") }) {
                            Icon(imageVector = Icons.Rounded.Close, contentDescription = "Limpiar búsqueda", tint = UnovaTextSecondary)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = UnovaAccentCyan,
                    unfocusedBorderColor = Color.White.copy(alpha = 0.14f),
                    focusedContainerColor = UnovaSurface,
                    unfocusedContainerColor = UnovaSurface,
                    focusedTextColor = UnovaTextPrimary,
                    unfocusedTextColor = UnovaTextPrimary
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            when{
                loading -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            CircularProgressIndicator(color = UnovaAccentRed)
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(text = "Cargando Pokemones...", color = UnovaTextSecondary)
                        }
                    }
                }

                errorMessage != null -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)){
                            Text(text = errorMessage ?: "Error desconocido", color = UnovaAccentRed, fontWeight = FontWeight.Medium)
                            Spacer(modifier = Modifier.height(14.dp))
                            
                            Button(onClick = { /* Cargar detalles */ }, colors = ButtonDefaults.buttonColors(containerColor = UnovaAccentRed)){
                                Icon(Icons.Rounded.Refresh, contentDescription = null)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Reintentar")
                            }
                        }
                    }
                }

                listafiltradadedatos.isEmpty() -> {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center){
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "No se encontraron Pokémon", color = UnovaTextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = "Intenta con otro nombre o limpia la búsqueda.", color = UnovaTextSecondary, fontSize = 14.sp)
                        }
                    }
                }

                else -> {
                    LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(top = 4.dp, bottom = 20.dp)){
                        items(items = listafiltradadedatos, key = { it.id }){ pokemon ->
                            PokemonCard(pokemon = pokemon, onClick = { onPokemonClick(pokemon.apiName) })
                        }
                    }
                }
            }
        }
    }
}