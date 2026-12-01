package com.example.pokedex_generacion5.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Height
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Scale
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex_generacion5.Animated.AnimatedPokemonImages
import com.example.pokedex_generacion5.Animated.AnimatedStatisticsBar
import com.example.pokedex_generacion5.Animated.PokemonTypeChip
import com.example.pokedex_generacion5.Animated.SpritesSecuency
import com.example.pokedex_generacion5.Data.PokemonFullDetails
import com.example.pokedex_generacion5.Data.Variants
import com.example.pokedex_generacion5.Misc.UnovaAccentRed
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Misc.UnovaSurface
import com.example.pokedex_generacion5.Misc.UnovaSurfaceElevated
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary
import com.example.pokedex_generacion5.Misc.colorByType
import com.example.pokedex_generacion5.Models.EffectivenessCard
import com.example.pokedex_generacion5.Models.MetricsCard
import com.example.pokedex_generacion5.Models.SectionCard
import com.example.pokedex_generacion5.R
import com.example.pokedex_generacion5.Repository.UiState
import kotlin.time.Duration.Companion.milliseconds
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DetailScreen(
    detailState: UiState<PokemonFullDetails>,
    onRetry: () -> Unit,
    onReturn: () -> Unit,
    onAbout: () -> Unit
){
    var imageActivateURL by remember { mutableStateOf<String?>(null) }
    var activeImageTag by remember { mutableStateOf(Variants.PREDETERMINADA.tagType) }
    var showVariantSelector by remember { mutableStateOf(false) }

    var playingSecuence by remember { mutableStateOf(false) }
    var secuencyIndex by remember { mutableIntStateOf(0) }

    val pokemon = (detailState as? UiState.Success)?.data
    val mainColor = pokemon?.types?.firstOrNull()?.let { colorByType(it) } ?: UnovaAccentRed

    // Inicializar la imagen cuando se cargue el Pokémon
    LaunchedEffect(pokemon) {
        if (pokemon != null) {
            imageActivateURL = pokemon.variants[Variants.PREDETERMINADA]
                ?: pokemon.imageSecuency.firstOrNull()?.url
            activeImageTag = Variants.PREDETERMINADA.tagType
        }
    }

    // Reproducción automática de la secuencia de sprites
    LaunchedEffect(playingSecuence, pokemon) {
        val frames = pokemon?.imageSecuency.orEmpty()
        if (playingSecuence && frames.isNotEmpty()) {
            while (playingSecuence) {
                val frame = frames[secuencyIndex % frames.size]
                imageActivateURL = frame.url
                activeImageTag = frame.tagType
                delay(1400L.milliseconds)
                secuencyIndex = (secuencyIndex + 1) % frames.size
            }
        }
    }

    Scaffold(
        containerColor = UnovaBgDark,
        topBar = {
            PokeBar(
                title = pokemon?.let { "${it.shownName}  #${it.id}" } ?: "Detalle Pokémon",
                containerColor = mainColor.copy(alpha = 0.25f),
                onReturn = onReturn,
                onAbout = onAbout
            )
        }
    ){ padding ->
        when (detailState) {
            is UiState.Loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center){
                    CircularProgressIndicator(color = mainColor)
                }
            }

            is UiState.Error -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center){
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(24.dp)){
                        Text(text = detailState.message, color = UnovaAccentRed, fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.height(14.dp))
                        Button(onClick = onRetry, colors = ButtonDefaults.buttonColors(containerColor = UnovaAccentRed)) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(stringResource(R.string.retry))
                        }
                    }
                }
            }

            is UiState.Success -> {
                val currentPokemon = detailState.data
                Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())){
                    // Cabecera visual con degradado del tipo, imagen animada y botón "Ver variantes"
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.verticalGradient(colors = listOf(mainColor.copy(alpha = 0.35f), UnovaBgDark)))
                            .padding(horizontal = 20.dp, vertical = 16.dp),
                        contentAlignment = Alignment.Center
                    ){
                        Column(horizontalAlignment = Alignment.CenterHorizontally){
                            AnimatedPokemonImages(
                                imageURL = imageActivateURL,
                                actualTag = activeImageTag,
                                colorAcent = mainColor,
                                pokeName = currentPokemon.shownName
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // Tipos del Pokémon
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                                currentPokemon.types.forEach { type ->
                                    PokemonTypeChip(type = type)
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Botón Ver variantes
                            Button(
                                onClick = { showVariantSelector = true },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = mainColor)
                            ){
                                Icon(imageVector = Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = stringResource(R.string.see_variants), fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }

                    // Contenido principal de la ficha de datos
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)){
                        // Secuencia interactiva de imágenes de PokéAPI
                        if (currentPokemon.imageSecuency.isNotEmpty()) {
                            SpritesSecuency(
                                secuency = currentPokemon.imageSecuency,
                                activeURL = imageActivateURL,
                                playing = playingSecuence,
                                colorAcent = mainColor,
                                onTogglePlay = { playingSecuence = !playingSecuence },
                                onSelectedFrame = { index ->
                                    playingSecuence = false
                                    secuencyIndex = index
                                    val frame = currentPokemon.imageSecuency[index]
                                    imageActivateURL = frame.url
                                    activeImageTag = frame.tagType
                                }
                            )
                        }

                        // Sección de Datos generales
                        SectionCard(title = "Datos generales"){
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)){
                                MetricsCard(
                                    icon = Icons.Rounded.Height,
                                    title = "Altura",
                                    value = "${"%.1f".format(currentPokemon.heightMts)} m",
                                    color = mainColor,
                                    modifier = Modifier.weight(1f)
                                )
                                MetricsCard(
                                    icon = Icons.Rounded.Scale,
                                    title = "Peso",
                                    value = "${"%.1f".format(currentPokemon.weightKgs)} kg",
                                    color = mainColor,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Número de Pokédex Nacional: #${currentPokemon.id}",
                                color = UnovaTextSecondary,
                                fontSize = 13.sp
                            )
                        }

                        // Sección de Estadísticas base
                        val totalStats = currentPokemon.statistics.sumOf { it.value }
                        SectionCard(title = "Estadísticas base (Total: $totalStats)") {
                            currentPokemon.statistics.forEach { stat ->
                                AnimatedStatisticsBar(
                                    tagType = stat.tagType,
                                    value = stat.value,
                                    barColor = mainColor
                                )
                            }
                        }

                        // Sección de Efectividad por tipo (Debilidades)
                        SectionCard(title = "Efectividad por tipo - Debilidades"){
                            EffectivenessCard(
                                title = "Daño x2 / x4",
                                emptyText = "Sin debilidades",
                                titleColor = Color(0xFFF87171),
                                existContent = currentPokemon.effectiveness.weakness.isNotEmpty()
                            ){
                                currentPokemon.effectiveness.weakness.forEach { item ->
                                    PokemonTypeChip(
                                        type = item.type,
                                        multiplier = if (item.multiplier % 1.0 == 0.0) "x${item.multiplier.toInt()}" else "x${item.multiplier}"
                                    )
                                }
                            }
                        }

                        // Sección de Efectividad por tipo (Resistencias)
                        SectionCard(title = "Efectividad por tipo - Resistencias"){
                            EffectivenessCard(
                                title = "Daño x0.5 / x0.25",
                                emptyText = "Sin resistencias",
                                titleColor = Color(0xFF4ADE80),
                                existContent = currentPokemon.effectiveness.resistances.isNotEmpty()
                            ){
                                currentPokemon.effectiveness.resistances.forEach { item ->
                                    PokemonTypeChip(
                                        type = item.type,
                                        multiplier = if (item.multiplier % 1.0 == 0.0) "x${item.multiplier.toInt()}" else "x${item.multiplier}"
                                    )
                                }
                            }
                        }

                        // Sección de Efectividad por tipo (Inmunidades)
                        SectionCard(title = "Efectividad por tipo - Inmunidades"){
                            EffectivenessCard(
                                title = "Inmune a (x0)",
                                emptyText = "Ninguna inmunidad",
                                titleColor = Color(0xFF38BDF8),
                                existContent = currentPokemon.effectiveness.immunities.isNotEmpty()
                            ){
                                currentPokemon.effectiveness.immunities.forEach { item ->
                                    PokemonTypeChip(type = item.type, multiplier = "x0")
                                }
                            }
                        }

                        // Sección de Efectividad por tipo (Fortalezas)
                        SectionCard(title = "Efectividad por tipo - Fortalezas"){
                            EffectivenessCard(
                                title = "Supereficaz contra",
                                emptyText = "Ninguna fortaleza directa por tipo",
                                titleColor = Color(0xFFFACC15),
                                existContent = currentPokemon.effectiveness.strengths.isNotEmpty()
                            ){
                                currentPokemon.effectiveness.strengths.forEach { tipoFuerte ->
                                    PokemonTypeChip(type = tipoFuerte)
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                // BottomSheet para el selector "Ver variantes"
                if (showVariantSelector) {
                    ModalBottomSheet(
                        onDismissRequest = { showVariantSelector = false },
                        containerColor = UnovaSurface
                    ){
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ){
                            Text(
                                text = stringResource(R.string.select_variant, currentPokemon.shownName),
                                color = UnovaTextPrimary,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(text = stringResource(R.string.choose_sprite), color = UnovaTextSecondary, fontSize = 13.sp)
                            Spacer(modifier = Modifier.height(4.dp))

                            Variants.entries.forEach { variant ->
                                val variantURL = currentPokemon.variants[variant]
                                val available = !variantURL.isNullOrBlank()
                                val active = variantURL != null && variantURL == imageActivateURL

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .background(
                                            when {
                                                active -> mainColor.copy(alpha = 0.22f)
                                                available -> UnovaSurfaceElevated
                                                else -> UnovaSurfaceElevated.copy(alpha = 0.45f)
                                            }
                                        )
                                        .border(
                                            width = if (active) 1.5.dp else 1.dp,
                                            color = if (active) mainColor else Color.White.copy(alpha = 0.06f),
                                            shape = RoundedCornerShape(14.dp)
                                        )
                                        .clickable(enabled = available) {
                                            playingSecuence = false
                                            imageActivateURL = variantURL
                                            activeImageTag = variant.tagType
                                            showVariantSelector = false
                                        }
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ){
                                    if (available) {
                                        AsyncImage(model = variantURL, contentDescription = variant.tagType, modifier = Modifier.size(54.dp))
                                    } else {
                                        Box(modifier = Modifier.size(54.dp), contentAlignment = Alignment.Center){
                                            Text("N/A", color = UnovaTextSecondary, fontSize = 12.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Column {
                                        Text(
                                            text = variant.tagType,
                                            color = if (available) UnovaTextPrimary else UnovaTextSecondary,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp
                                        )
                                        Text(
                                            text = if (available) stringResource(R.string.available_pokeapi) else stringResource(R.string.unavailable_pokeapi),
                                            color = UnovaTextSecondary,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(18.dp))
                        }
                    }
                }
            }
        }
    }
}