package com.example.pokedex_generacion5.Animated

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex_generacion5.Misc.colorByType
import com.example.pokedex_generacion5.Misc.TranslateType

@Composable
fun PokemonTypeChip(type: String, multiplier: String? = null){
    val color = colorByType(type)
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(color.copy(alpha = 0.22f))
            .border(1.dp, color.copy(alpha = 0.8f), RoundedCornerShape(50))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ){
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Text(text = TranslateType(type), color = Color.White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)

        if(multiplier != null){
            Text(text = multiplier, color = color, fontSize = 12.sp, fontWeight = FontWeight.ExtraBold)
        }
    }
}