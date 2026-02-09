package com.example.clone_bookmark_app.ui.screens.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.clone_bookmark_app.ui.components.WaveBar
import com.example.clone_bookmark_app.ui.screens.onboarding.components.OnboardingCard
import com.example.clone_bookmark_app.ui.utils.Padding.HorizontalPadding


@Composable
fun OnboardingScreen(
    viewModel: OnboardingViewModel,
    onGetStartedClick: () -> Unit
) {

    val currentStep by viewModel.currentStep.collectAsStateWithLifecycle()
    val steps = viewModel.steps


    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .systemBarsPadding()
            .padding(horizontal = HorizontalPadding)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer( modifier = Modifier.height(12.dp))
            Text(
                text = "Welcome!",
                style = MaterialTheme.typography.displayMedium,
                color = Color.White
            )
            WaveBar(
                Modifier
                    .width(150.dp)
                    .height(9.dp)
                    .padding(start = 1.dp)
                    .clip(RoundedCornerShape(100))
                    .background(Color.Transparent, shape = RoundedCornerShape(100)),
                SolidColor(MaterialTheme.colorScheme.primary),
                2.8.dp,
                10
            )
            Spacer( modifier = Modifier.height(72.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = HorizontalPadding)
            ) {
                steps.forEachIndexed { index, stepData ->
                    OnboardingCard(
                        stepData = stepData,
                        cardIndex = index,
                        currentStep = currentStep,
                    )
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            // --- Bottom controls (Previous + Next) ---
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Previous Button
                if (currentStep > 0) {
                    Button(
                        onClick = { viewModel.previousStep() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .border(1.dp, Color.Gray, shape = RoundedCornerShape(50)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.Transparent,
                            contentColor = MaterialTheme.colorScheme.primary
                        ),
                        shape = RoundedCornerShape(30.dp)
                    ) {
                        Text(
                            "Previous",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                }

                // Next / Get Started Button
                Button(
                    onClick = { viewModel.nextStep(onFinished = onGetStartedClick) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.onPrimary,
                        contentColor = MaterialTheme.colorScheme.onBackground
                    ),
                    shape = RoundedCornerShape(30.dp)
                ) {
                    Text(
                        text = if (currentStep < viewModel.totalSteps - 1) "Next" else "Get Started",
                        style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}


