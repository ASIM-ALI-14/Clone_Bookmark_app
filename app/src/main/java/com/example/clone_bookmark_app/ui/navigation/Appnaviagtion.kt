package com.example.clone_bookmark_app.ui.navigation


import androidx.compose.animation.*
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.example.clone_bookmark_app.ui.screens.main.mian
import com.example.clone_bookmark_app.ui.screens.onboarding.OnboardingScreen
import com.example.clone_bookmark_app.ui.screens.onboarding.OnboardingViewModel
import com.google.accompanist.navigation.animation.AnimatedNavHost


object Routes {
    const val ONBOARDING = "onboarding"
    const val MAIN = "main"
    const val SETTINGS = "settings"
    const val THEME_MODE = "theme_mode"
    const val DISPLAY_FONT = "display_font"
    const val LANGUAGES = "languages"
    const val TAG = "Tag"
    const val BROWSER = "browser"

}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AppNavigation(
    navController: NavHostController,
    startDestination: String,
//    collectionVM: CollectionViewModel
){
    val duration = 600
    val forwardDuration = 450
    val forwardEnter: AnimatedContentTransitionScope<*>.() -> EnterTransition = {
        fadeIn(
            tween(forwardDuration, easing = FastOutSlowInEasing)
        ) + scaleIn(
            initialScale = 0.52f,
            animationSpec = tween(forwardDuration, easing = LinearOutSlowInEasing)
        )
    }
    val forwardExit: AnimatedContentTransitionScope<*>.() -> ExitTransition = {
        fadeOut(
            tween(forwardDuration / 2, easing = LinearOutSlowInEasing)
        )
    }
    val backwardEnter: AnimatedContentTransitionScope<*>.() -> EnterTransition = {
        scaleIn(
            initialScale = 1.2f,
            animationSpec = tween(duration, easing = FastOutSlowInEasing)
        ) + fadeIn(
            tween(duration, easing = LinearOutSlowInEasing)
        )
    }

    val backwardExit: AnimatedContentTransitionScope<*>.() -> ExitTransition = {
        fadeOut(
            tween(duration, easing = LinearOutSlowInEasing)
        )
    }

   AnimatedNavHost(
        navController = navController,
        startDestination = startDestination,

        // ⭐ apply once for ALL screens
        enterTransition = forwardEnter,
        exitTransition = forwardExit,
        popEnterTransition = backwardEnter,
        popExitTransition = backwardExit
    ) {


        composable(Routes.ONBOARDING) {
            val viewModel: OnboardingViewModel = viewModel()
            OnboardingScreen(viewModel) {
                navController.navigate(Routes.MAIN) {
                    popUpTo(Routes.ONBOARDING) { inclusive = true }
                }
            }
        }
       composable (Routes.MAIN){
           mian()
       }

//        composable(
//            route = Routes.SUBSCRIPTION + "?skip={skip}",
//            arguments = listOf(navArgument("skip") { defaultValue = "true" })
//        ) { backStackEntry ->
//
//            val skip =
//                backStackEntry.arguments?.getString("skip")?.toBoolean() ?: true
//
//            SubscriptionScreen(
//                onSkipClick = {
//                    navController.navigate(Routes.MAIN) {
//                        popUpTo(Routes.SUBSCRIPTION) { inclusive = true }
//                    }
//                },
//                showSkipButton = skip,
//                navController = navController
//            )
//        }

//        composable(Routes.MAIN) {
//            MainScreen(
//                navController = navController,
//                collectionVM = collectionVM
//            )
//        }
//
//
//        composable(Routes.THEME_MODE) {
//            ThemeModeScreen(navController)
//        }
//
//        composable(Routes.DISPLAY_FONT) {
//            DisplayFontScreen(navController)
//        }
//
//        composable(Routes.LANGUAGES) {
//            LanguagesScreen(navController)
//        }
    }
}

