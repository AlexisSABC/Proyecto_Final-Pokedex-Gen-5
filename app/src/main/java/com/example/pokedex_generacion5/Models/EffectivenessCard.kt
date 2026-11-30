package com.example.pokedex_generacion5.Models

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EffectivenessCard(title: String, emptyText: String, titleColor: Color, existContent: Boolean, chips: @Composable () -> Unit){
    Text(text = title, color = titleColor, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(6.dp))

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)){
        chips()
    }

    // Mostrar texto vacio
    if(!existContent){
        Text(text = emptyText, color = UnovaTextSecondary, fontSize = 12.sp)
    }
}