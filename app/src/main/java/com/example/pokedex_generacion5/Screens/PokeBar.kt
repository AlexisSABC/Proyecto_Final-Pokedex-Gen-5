package com.example.pokedex_generacion5.Screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CatchingPokemon
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokedex_generacion5.Misc.UnovaAccentCyan
import com.example.pokedex_generacion5.Misc.UnovaAccentRed
import com.example.pokedex_generacion5.Misc.UnovaBgDark
import com.example.pokedex_generacion5.Misc.UnovaTextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokeBar(
    title: String,
    subtitle: String? = null,
    showLogo: Boolean = false,
    containerColor: Color = UnovaBgDark,
    onReturn: (() -> Unit)? = null,
    onAbout: (() -> Unit)? = null
){
    TopAppBar(
        title = {
            when{
                showLogo -> {
                    Row(verticalAlignment = Alignment.CenterVertically){
                        Icon(imageVector = Icons.Rounded.CatchingPokemon, contentDescription = null, tint = UnovaAccentRed)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = title, fontWeight = FontWeight.ExtraBold, color = UnovaTextPrimary)
                    }
                }
                (subtitle != null) -> {
                    Column {
                        Text(text = title, color = UnovaTextPrimary, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(text = subtitle, color = UnovaAccentCyan, fontSize = 12.sp)
                    }
                }
                else -> {
                    Text(text = title, color = UnovaTextPrimary, fontWeight = FontWeight.Bold)
                }
            }
        },
        navigationIcon = {
            if(onReturn != null){
                IconButton(onClick = onReturn){
                    Icon(imageVector = Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "Regresar", tint = UnovaTextPrimary)
                }
            }
        },
        actions = {
            if(onAbout != null){
                TextButton(onClick = onAbout){
                    Icon(imageVector = Icons.Rounded.Info, contentDescription = "Acerca de", tint = UnovaAccentCyan, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Acerca de", color = UnovaAccentCyan, fontWeight = FontWeight.SemiBold)
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = containerColor)
    )
}