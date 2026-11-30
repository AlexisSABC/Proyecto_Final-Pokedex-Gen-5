package com.example.pokedex_generacion5.Animated

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.pokedex_generacion5.Misc.UnovaTextSecondary

@Composable
fun AnimatedPokemonImages(imageURL: String?, actualTag: String, colorAcent: Color, pokeName: String){
    val floating = rememberInfiniteTransition(label = "flotacionSprite")
    val yOffset by floating.animateFloat(
        initialValue = -6f,
        targetValue = 6f,
        animationSpec = infiniteRepeatable(animation = tween(1800, easing = FastOutSlowInEasing), repeatMode = RepeatMode.Reverse),
        label = "offsetY"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally){
        Box(modifier = Modifier.size(220.dp), contentAlignment = Alignment.Center){
            // Aura luminosa del tipo principal
            Box(
                modifier = Modifier
                    .size(185.dp)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(colors = listOf(colorAcent.copy(alpha = 0.42f), Color.Transparent)))
            )
            RotatoryPokeBall(sizeBall = 210.dp, color = Color.White.copy(alpha = 0.12f))

            AnimatedContent(
                targetState = imageURL,
                transitionSpec = {
                    (fadeIn(tween(320)) + scaleIn(initialScale = 0.85f, animationSpec = tween(320)))
                        .togetherWith(fadeOut(tween(240)) + scaleOut(targetScale = 1.08f, animationSpec = tween(240)))
                },
                label = "transicionSprite"
            ){ url ->
                if(!url.isNullOrBlank()){
                    AsyncImage(
                        model = url,
                        contentDescription = "$pokeName ($actualTag)",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(185.dp).offset(y = yOffset.dp))
                }else{
                    Text(text = "Sin imagen disponible", color = UnovaTextSecondary, fontSize = 13.sp)
                }
            }
        }

        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = actualTag,
            color = Color.White.copy(alpha = 0.9f),
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(Color.Black.copy(alpha = 0.35f))
                .padding(horizontal = 14.dp, vertical = 4.dp)
        )
    }
}