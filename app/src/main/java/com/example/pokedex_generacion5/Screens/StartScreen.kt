package com.example.pokedex_generacion5.Screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CatchingPokemon
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex_generacion5.Animated.*
import com.example.pokedex_generacion5.Misc.UnovaAccentCyan
import com.example.pokedex_generacion5.Misc.UnovaAccentRed
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StartScreen(onExplore: () -> Unit, onAbout: () -> Unit){
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    Scaffold(
        containerColor = Color.Transparent,
        topBar = {
            PokeBar(title = "Pokédex - Unova", showLogo = true, containerColor = Color.Transparent, onAbout = onAbout)
        }
    ){ padding ->
        Box(modifier = Modifier.fillMaxSize().background(UnovaBgDark).padding(padding)){
            RotatoryPokeBall(modifier = Modifier.align(Alignment.TopEnd), sizeBall = 300.dp, color = UnovaAccentRed.copy(alpha = 0.08f))
            RotatoryPokeBall(modifier = Modifier.align(Alignment.BottomStart), sizeBall = 240.dp, color = UnovaAccentCyan.copy(alpha = 0.07f))

            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(tween(700)) + slideInVertically(tween(700)) { it / 6 },
                modifier = Modifier.fillMaxSize().padding(horizontal = 24.dp)
            ){
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally){
                    // Emblema visual con pokemones
                    Row(horizontalArrangement = Arrangement.spacedBy((-14).dp), verticalAlignment = Alignment.CenterVertically){
                        AsyncImage(
                            model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/643.png",
                            contentDescription = "Reshiram",
                            modifier = Modifier.size(92.dp)
                        )
                        AsyncImage(
                            model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/494.png",
                            contentDescription = "Victini",
                            modifier = Modifier.size(116.dp)
                        )
                        AsyncImage(
                            model = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork/644.png",
                            contentDescription = "Zekrom",
                            modifier = Modifier.size(92.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Text(
                        text = "Generación 5 - Región Unova",
                        color = UnovaAccentCyan,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.6.sp,
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(UnovaAccentCyan.copy(alpha = 0.14f))
                            .border(1.dp, UnovaAccentCyan.copy(alpha = 0.4f), RoundedCornerShape(50))
                            .padding(horizontal = 14.dp, vertical = 6.dp)
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(text = "Pokédex Unova", color = UnovaTextPrimary, fontSize = 36.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Explora los 156 Pokémon de la quinta generación (#494 Victini - #649 Genesect), consulta sus estadísticas base, secuencias animadas de sprites, variantes y efectividad de combate (impulsado por PokéAPI).",
                        color = UnovaTextSecondary,
                        fontSize = 15.sp,
                        lineHeight = 22.sp,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(34.dp))

                    Button(
                        onClick = onExplore,
                        shape = RoundedCornerShape(18.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = UnovaAccentRed),
                        modifier = Modifier.fillMaxWidth().height(58.dp)
                    ){
                        Icon(imageVector = Icons.Rounded.CatchingPokemon, contentDescription = null, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(text = "Explorar Pokédex", fontSize = 17.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}