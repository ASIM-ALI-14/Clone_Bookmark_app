package com.example.clone_bookmark_app.ui.components


import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp


@Composable
fun WaveBar(
    modifier: Modifier = Modifier,
    color: Brush,
    strokeWidth: Dp,
    numHumps: Int = 6,
    amplitudeFraction: Float = 0.5f,
    durationMillis: Int = 700
) {
    val infiniteTransition = rememberInfiniteTransition(label = "waveTransition")

    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wavePhase"
    )

    Canvas(modifier = modifier) {

        val width = size.width
        val height = size.height
        val yCenter = height / 2
        val amplitude = height * amplitudeFraction

        val segmentWidth = width / numHumps
        val fullWaveWidth = segmentWidth * 2
        val pixelOffset = wavePhase * fullWaveWidth

        val path = Path().apply {
            moveTo(-fullWaveWidth, yCenter)

            val totalHumps = numHumps + 2
            for (i in 0 until totalHumps) {
                val startX = i * segmentWidth - fullWaveWidth
                val endX = (i + 1) * segmentWidth - fullWaveWidth
                val controlX = startX + segmentWidth / 2
                val controlY =
                    if (i % 2 == 0) yCenter - amplitude else yCenter + amplitude

                quadraticBezierTo(controlX, controlY, endX, yCenter)
            }
        }

        translate(left = pixelOffset) {
            drawPath(
                path = path,
                brush = color,
                style = Stroke(
                    width = strokeWidth.toPx(),
                    cap = StrokeCap.Round
                )
            )
        }
    }
}
