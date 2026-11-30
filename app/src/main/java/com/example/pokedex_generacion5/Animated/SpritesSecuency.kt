package com.example.pokedex_generacion5.Animated

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.pokedex_generacion5.Data.SecuencyFrame
import com.example.pokedex_generacion5.Misc.UnovaSurface
import com.example.pokedex_generacion5.Misc.UnovaSurfaceElevated
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@Composable
fun SpritesSecuency(secuency: List<SecuencyFrame>, activeURL: String?, playing: Boolean, colorAcent: Color, onTogglePlay: () -> Unit, onSelectedFrame: (Int) -> Unit){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(UnovaSurface)
            .border(1.dp, Color.White.copy(alpha = 0.08f), RoundedCornerShape(18.dp))
            .padding(14.dp)
    ){
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween){
            Column {
                Text(text = "Sprites", color = UnovaTextPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                Text(text = "${secuency.size} vistas disponibles", color = UnovaTextSecondary, fontSize = 12.sp)
            }
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(colorAcent.copy(alpha = 0.25f))
                    .border(1.dp, colorAcent, RoundedCornerShape(50))
                    .clickable { onTogglePlay() }
                    .padding(horizontal = 12.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ){
                Icon(
                    imageVector = if (playing) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                    contentDescription = if (playing) "Stop" else "Play",
                    tint = Color.White,
                    modifier = Modifier.size(18.dp))

                Spacer(modifier = Modifier.width(4.dp))
                Text(text = if (playing) "Pausar" else "Mostrar", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp), contentPadding = PaddingValues(horizontal = 2.dp)){
            itemsIndexed(secuency) { index, frame ->
                val selected = frame.url == activeURL
                Column(
                    modifier = Modifier
                        .clip(RoundedCornerShape(14.dp))
                        .background(if (selected) colorAcent.copy(alpha = 0.22f) else UnovaSurfaceElevated)
                        .border(
                            width = if (selected) 1.5.dp else 1.dp,
                            color = if (selected) colorAcent else Color.White.copy(alpha = 0.06f),
                            shape = RoundedCornerShape(14.dp)
                        )
                        .clickable { onSelectedFrame(index) }
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    AsyncImage(
                        model = frame.url,
                        contentDescription = frame.tagType,
                        modifier = Modifier.size(56.dp),
                        contentScale = ContentScale.Fit)

                    Text(
                        text = frame.tagType,
                        color = if (selected) Color.White else UnovaTextSecondary,
                        fontSize = 10.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
                }
            }
        }
    }
}