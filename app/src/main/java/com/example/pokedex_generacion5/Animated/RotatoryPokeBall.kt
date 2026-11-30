package com.example.pokedex_generacion5.Animated

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.unit.Dp
import androidx.compose.animation.core.Animatable
import androidx.compose.runtime.LaunchedEffect
import kotlinx.coroutines.delay
import kotlin.random.Random
import androidx.compose.runtime.remember
import kotlin.time.Duration.Companion.milliseconds
import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import com.example.pokedex_generacion5.R

@Composable
fun RotatoryPokeBall(modifier: Modifier = Modifier, sizeBall: Dp = 220.dp, color: Color = Color.White.copy(alpha = 0.08f)){
    val transition = rememberInfiniteTransition(label = "pokeball")

    // Rotacion de la Pokebola
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(animation = tween(16000, easing = LinearEasing)),
        label = "pokeballAngle"
    )

    // Aparicion y desaparicion del halo
    val haloAlpha = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        while (true) {
            delay(Random.nextLong(10L, 1001L).milliseconds)

            haloAlpha.animateTo(
                targetValue = 0.3f,
                animationSpec = tween(durationMillis = 1000, easing = LinearEasing)
            )

            delay(400L.milliseconds)

            haloAlpha.animateTo(
                targetValue = 0f,
                animationSpec = tween(durationMillis = 400, easing = LinearEasing)
            )
        }
    }

    // Rotacion del halo
    val haloRotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(animation = tween(1200, easing = LinearEasing)),
        label = "haloRotation"
    )

    // Rotacion del destello
    val highlightRotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1440f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearEasing)
        ),
        label = "highlightRotation"
    )

    Box(modifier = modifier.size(sizeBall * 1.24f), contentAlignment = Alignment.Center){
        // Halo luminoso
        val haloModifier = Modifier.size(sizeBall).rotate(haloRotation)

        Canvas(modifier = haloModifier) {
            val radius = size.minDimension / 2f

            val gradient = Brush.linearGradient(
                colors = listOf(
                    Color.White,
                    Color(0xFFA5B4FC),
                    Color(0xFFA5B4FC)
                ),
                start = Offset(center.x, center.y - radius),
                end = Offset(center.x, center.y + radius)
            )

            // Resplandor exterior
            drawCircle(
                brush = gradient,
                radius = radius,
                style = Stroke(width = 9.dp.toPx()),
                alpha = haloAlpha.value * 0.25f,
                blendMode = BlendMode.Screen
            )

            // Anillo principal
            drawCircle(
                brush = gradient,
                radius = radius,
                style = Stroke(width = 3.dp.toPx()),
                alpha = haloAlpha.value
            )

            // Anillo interior
            drawCircle(
                color = Color(0xFFA5B4FC),
                radius = radius * 0.98f,
                style = Stroke(width = 1.dp.toPx()),
                alpha = haloAlpha.value * 0.5f
            )
        }

        // Destello blanco rotatorio
        Canvas(modifier = Modifier.size(sizeBall).rotate(highlightRotation)){
            val radius = size.minDimension / 2f

            drawArc(
                color = Color.White,
                startAngle = -45f,
                sweepAngle = 18f,
                useCenter = false,
                topLeft = Offset(center.x - radius, center.y - radius),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round),
                alpha = haloAlpha.value * 0.9f
            )
        }

        // Pokebola desde drawable con filtro de color
        Image(
            painter = painterResource(R.drawable.pokeball),
            contentDescription = "Pokébola",
            modifier = Modifier.size(sizeBall).rotate(angle),
            contentScale = ContentScale.Fit,
            colorFilter = ColorFilter.tint(color)
        )
    }
}