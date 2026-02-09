package com.example.clone_bookmark_app.ui.screens.onboarding.components


import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.clone_bookmark_app.ui.screens.onboarding.model.CardData

@Composable
fun OnboardingCard(
    stepData: CardData,
    cardIndex: Int,
    currentStep: Int,
) {
    val stepsBehind = (currentStep - cardIndex).coerceAtLeast(0)
    val isBehind = stepsBehind > 0

    val maxVisibleBehind = 3
    if (cardIndex < currentStep - maxVisibleBehind) {
        Spacer(modifier = Modifier.height(0.dp))
        return
    }

    val isFront = cardIndex == currentStep

    val animationDuration = 400
    val baseOffset = 40.dp


    val targetScale = when {
        isFront -> 1f
        stepsBehind == 1 -> 0.87f
        else -> 0.72f
    }
    val isAhead = cardIndex > currentStep

    val targetYOffset = when {
        isAhead -> baseOffset + 100.dp
        isFront -> baseOffset
        stepsBehind == 1 -> -baseOffset + 33.dp
        stepsBehind == 2 -> -baseOffset - 10.dp
        stepsBehind == 3 -> 10.dp
        else -> baseOffset + 300.dp
    }


    val targetBlur = if (isBehind) 20.dp else 0.dp
    val targetAlpha = when {
        isAhead -> 0f
        stepsBehind <= maxVisibleBehind -> 1f
        else -> 0f
    }

    val animScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(animationDuration),
        label = "scale"
    )

    val animY by animateDpAsState(
        targetValue = targetYOffset,
        animationSpec = tween(animationDuration),
        label = "yOffset"
    )

    val animBlur by animateDpAsState(
        targetValue = targetBlur,
        animationSpec = tween(animationDuration),
        label = "blur"
    )

    val animAlpha by animateFloatAsState(
        targetValue = targetAlpha,
        animationSpec = tween(animationDuration),
        label = "alpha"
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(330.dp)
            .graphicsLayer {
                scaleX = animScale
                scaleY = animScale
                translationY = animY.toPx()
                alpha = animAlpha
            }

            .clip(RoundedCornerShape(16.dp))
            .blur(animBlur),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
        ) {
            Box {
                Column(modifier = Modifier.padding(7.dp)) {
                    Image(
                        painter = painterResource(stepData.image),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(modifier = Modifier.padding(start = 5.dp)) {
                        Text(
                            text = stepData.preTitle,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Medium,

                            )
                        Text(
                            text = stepData.title,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = stepData.description,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.W300,
                            lineHeight = 17.sp
                        )
                    }
                }
                // Overlay for behind cards
                if (isBehind) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(
                                Color.White.copy(alpha = 0.45f)
                            )
                    )
                }
            }
        }
    }
}


