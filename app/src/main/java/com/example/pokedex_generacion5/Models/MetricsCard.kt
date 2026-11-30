package com.example.pokedex_generacion5.Models

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex_generacion5.Misc.UnovaSurfaceElevated
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@Composable
fun MetricsCard(icon: ImageVector, title: String, value: String, color: Color, modifier: Modifier = Modifier){
    Row(
        modifier = modifier.clip(RoundedCornerShape(14.dp)).background(UnovaSurfaceElevated).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(imageVector = icon, contentDescription = null, tint = color, modifier = Modifier.size(22.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Text(text = title, color = UnovaTextSecondary, fontSize = 12.sp)
            Text(text = value, color = UnovaTextPrimary, fontSize = 16.sp, fontWeight = FontWeight.Bold)
        }
    }
}