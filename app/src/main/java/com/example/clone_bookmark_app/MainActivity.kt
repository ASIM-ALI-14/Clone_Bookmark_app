package com.example.clone_bookmark_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.rememberNavController
import com.example.clone_bookmark_app.data.repositry.OnboardingRepo
import com.example.clone_bookmark_app.ui.navigation.AppNavigation
import com.example.clone_bookmark_app.ui.screens.onboarding.OnboardingScreen
import com.example.clone_bookmark_app.ui.screens.onboarding.OnboardingViewModel
import com.example.clone_bookmark_app.ui.theme.Clone_Bookmark_appTheme

class MainActivity : ComponentActivity() {
    private val onboardingRepo by lazy { OnboardingRepo(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Clone_Bookmark_appTheme {
                val navController = rememberNavController()

                AppNavigation(
                    navController = navController,
                    startDestination =
                        if (onboardingRepo.isOnboardingComplete())
                            "main"
                        else
                            "onboarding"
                )            }
        }
    }
}

