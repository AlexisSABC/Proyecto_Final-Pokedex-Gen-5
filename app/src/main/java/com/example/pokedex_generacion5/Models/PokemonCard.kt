package com.example.pokedex_generacion5.Models

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex_generacion5.Data.PokemonResume
import com.example.pokedex_generacion5.Misc.UnovaAccentCyan
import com.example.pokedex_generacion5.Misc.UnovaSurface
import com.example.pokedex_generacion5.Misc.UnovaSurfaceElevated
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@Composable
fun PokemonCard(pokemon: PokemonResume, onClick: () -> Unit){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(UnovaSurface)
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(18.dp))
            .clickable { onClick() }
            .padding(horizontal = 14.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Box(
            modifier = Modifier.size(66.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.06f)),
            contentAlignment = Alignment.Center
        ){
            AsyncImage(
                model = pokemon.thumnailImageURL,
                contentDescription = pokemon.shownName,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(58.dp)
            )
        }

        Spacer(modifier = Modifier.width(14.dp))

        Column(modifier = Modifier.weight(1f)){
            Text(
                text = "#${pokemon.id.toString().padStart(3, '0')}",
                color = UnovaAccentCyan,
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = pokemon.shownName,
                color = UnovaTextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "Generación 5 • Unova",
                color = UnovaTextSecondary,
                fontSize = 12.sp
            )
        }

        Icon(imageVector = Icons.AutoMirrored.Rounded.KeyboardArrowRight, contentDescription = "Ver detail", tint = UnovaTextSecondary)
    }
}