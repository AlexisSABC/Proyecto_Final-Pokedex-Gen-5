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
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex_generacion5.Data.PokemonFullDetails
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import com.example.pokedex_generacion5.Animated.*
import com.example.pokedex_generacion5.Data.Variants
import com.example.pokedex_generacion5.Models.MetricsCard
import com.example.pokedex_generacion5.Models.SectionCard
import com.example.pokedex_generacion5.Models.EffectivenessCard
import com.example.pokedex_generacion5.Misc.UnovaAccentRed
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Misc.UnovaSurface
import com.example.pokedex_generacion5.Misc.UnovaSurfaceElevated
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary
import com.example.pokedex_generacion5.Misc.colorByType
import kotlin.time.Duration.Companion.milliseconds

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun DetailScreen(pokemonApiName: String, onReturn: () -> Unit, onAbout: () -> Unit){
    var detail by remember { mutableStateOf<PokemonFullDetails?>(null) }
    var loading by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    // Estado de imagen active, al abrir siempre inicia con front_default (Predeterminada)
    var imageActivateURL by remember { mutableStateOf<String?>(null) }
    var activeImageTag by remember { mutableStateOf(Variants.PREDETERMINADA.tagType) }
    var showVariantSelector by remember { mutableStateOf(false) }

    // Estado para la secuency animada de imágenes de PokéAPI
    var playingSecuence by remember { mutableStateOf(false) }
    var secuencyIndex by remember { mutableIntStateOf(0) }

    val mainColor = detail?.types?.firstOrNull()?.let { colorByType(it) } ?: UnovaAccentRed

    // Reproduccion automatica de la secuencia de sprites de PokeAPI
    LaunchedEffect(playingSecuence, detail){
        val frames = detail?.imageSecuency.orEmpty()
        if(playingSecuence && frames.isNotEmpty()){
            while(playingSecuence){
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
                title = detail?.let { "${it.shownName}  #${it.id}" } ?: "Detalle Pokémon",
                containerColor = mainColor.copy(alpha = 0.25f),
                onReturn = onReturn,
                onAbout = onAbout
            )
        }
    ){ padding ->
        when {
            loading -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center){
                    CircularProgressIndicator(color = mainColor)
                }
            }

            (errorMessage != null) -> {
                Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center){
                    Column(horizontalAlignment = Alignment.CenterHorizontally){
                        Text(text = errorMessage ?: "Error", color = UnovaAccentRed)
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(onClick = { /* Cargar detalles */ }) {
                            Icon(Icons.Rounded.Refresh, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Reintentar")
                        }
                    }
                }
            }

            (detail != null) -> {
                val pokemon = detail!!
                Column(modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState())){
                    // Cabecera visual con degradado del tipo, imagen animada y boton "Ver variantes"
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
                                pokeName = pokemon.shownName
                            )

                            Spacer(modifier = Modifier.height(14.dp))

                            // Tipos del Pokemon
                            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
                                pokemon.types.forEach { type ->
                                    PokemonTypeChip(type = type)
                                }
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Boton Ver variantes
                            Button(
                                onClick = { showVariantSelector = true },
                                shape = RoundedCornerShape(14.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = mainColor)
                            ){
                                Icon(imageVector = Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(text = "Ver variantes", fontWeight = FontWeight.Bold, color = Color.White)
                            }
                        }
                    }

                    // Contenido principal de la ficha de datos
                    Column(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)){
                        // Secuencia interactiva de imagenes de PokéAPI
                        if(pokemon.imageSecuency.isNotEmpty()){
                            SpritesSecuency(
                                secuency = pokemon.imageSecuency,
                                activeURL = imageActivateURL,
                                playing = playingSecuence,
                                colorAcent = mainColor,
                                onTogglePlay = { playingSecuence = !playingSecuence },
                                onSelectedFrame = { index ->
                                    playingSecuence = false
                                    secuencyIndex = index
                                    val frame = pokemon.imageSecuency[index]
                                    imageActivateURL = frame.url
                                    activeImageTag = frame.tagType
                                }
                            )
                        }

                        // Seccion de Datos generales
                        SectionCard(title = "Datos generales"){
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)){
                                MetricsCard(
                                    icon = Icons.Rounded.Height,
                                    title = "Altura",
                                    value = "${"%.1f".format(pokemon.heightMts)} m",
                                    color = mainColor,
                                    modifier = Modifier.weight(1f)
                                )
                                MetricsCard(
                                    icon = Icons.Rounded.Scale,
                                    title = "Peso",
                                    value = "${"%.1f".format(pokemon.weightKgs)} kg",
                                    color = mainColor,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = "Número de Pokédex Nacional: #${pokemon.id}",
                                color = UnovaTextSecondary,
                                fontSize = 13.sp
                            )
                        }

                        // Seccion de Estadisticas base
                        val totalStats = pokemon.statistics.sumOf { it.value }
                        SectionCard(title = "Estadísticas base (Total: $totalStats)") {
                            pokemon.statistics.forEach { stat ->
                                AnimatedStatisticsBar(
                                    tagType = stat.tagType,
                                    value = stat.value,
                                    barColor = mainColor
                                )
                            }
                        }

                        // Seccion de Efectividad por tipo (Debilidades)
                        SectionCard(title = "Efectividad por tipo - Debilidades"){
                            EffectivenessCard(
                                title = "Daño x2 / x4",
                                emptyText = "Sin debilidades",
                                titleColor = Color(0xFFF87171),
                                existContent = pokemon.effectiveness.weakness.isNotEmpty()
                            ){
                                pokemon.effectiveness.weakness.forEach{ item ->
                                    PokemonTypeChip(type = item.type, multiplier = /* Multiplicador de pokemon */)
                                }
                            }
                        }

                        // Seccion de Efectividad por tipo (Resistencias)
                        SectionCard(title = "Efectividad por tipo - Resistencias"){
                            EffectivenessCard(
                                title = "Daño x0.5 / x0.25",
                                emptyText = "Sin resistencias",
                                titleColor = Color(0xFF4ADE80),
                                existContent = pokemon.effectiveness.resistances.isNotEmpty()
                            ){
                                pokemon.effectiveness.resistances.forEach { item ->
                                    PokemonTypeChip(type = item.type, multiplier = /* Multiplicador de pokemon */)
                                }
                            }

                        }

                        // Seccion de Efectividad por tipo (Inmunidades)
                        SectionCard(title = "Efectividad por tipo - Inmunidades"){
                            EffectivenessCard(
                                title = "x0",
                                emptyText = "Ninguna inmunidad",
                                titleColor = Color(0xFF38BDF8),
                                existContent = pokemon.effectiveness.immunities.isNotEmpty()
                            ){
                                pokemon.effectiveness.immunities.forEach { item ->
                                    PokemonTypeChip(type = item.type, multiplier = "x0")
                                }
                            }
                        }

                        // Seccion de Efectividad por tipo (Fortalezas)
                        SectionCard(title = "Efectividad por tipo - Fortalezas"){
                            EffectivenessCard(
                                title = "Supereficaz contra",
                                emptyText = "Sin ventajas directas por tipo",
                                titleColor = Color(0xFFFACC15),
                                existContent = pokemon.effectiveness.strengths.isNotEmpty()
                            ){
                                pokemon.effectiveness.strengths.forEach { tipoFuerte -> PokemonTypeChip(type = tipoFuerte) }
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))
                    }
                }

                // BottomSheet para el selector "Ver variantes"
                if(showVariantSelector){
                    ModalBottomSheet(onDismissRequest = { showVariantSelector = false }, containerColor = UnovaSurface){
                        Column(
                            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ){
                            Text(text = "Seleccionar variante de ${pokemon.shownName}", color = UnovaTextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Elige cualquier sprite disponible", color = UnovaTextSecondary, fontSize = 13.sp)
                            Spacer(modifier = Modifier.height(4.dp))

                            Variants.entries.forEach { variant ->
                                val variantURL = pokemon.variants[variant]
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
                                    if(available){
                                        AsyncImage(model = variantURL, contentDescription = variant.tagType, modifier = Modifier.size(54.dp))
                                    }else{
                                        Box(modifier = Modifier.size(54.dp), contentAlignment = Alignment.Center){
                                            Text("N/A", color = UnovaTextSecondary, fontSize = 12.sp)
                                        }
                                    }
                                    Spacer(modifier = Modifier.width(14.dp))
                                    Column{
                                        Text(
                                            text = variant.tagType,
                                            color = if (available) UnovaTextPrimary else UnovaTextSecondary,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp
                                        )
                                        Text(
                                            text = if (available) "Disponible en PokéAPI" else "Sin diferencia visual en PokéAPI",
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