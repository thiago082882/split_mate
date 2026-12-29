package com.splitmate.navigation

import androidx.core.util.Consumer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.DisposableEffect
import androidx.activity.ComponentActivity
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.navigation.NavDeepLink
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import androidx.navigation.navDeepLink
import com.splitmate.presentation.detail.DetailScreen
import com.splitmate.presentation.history.HistoryScreen
import com.splitmate.presentation.home.HomeScreen
import com.splitmate.presentation.notifications.NotificationsScreen
import com.splitmate.presentation.onboarding.OnboardingScreen
import com.splitmate.presentation.scanner.ScannerScreen
import com.splitmate.presentation.splash.SplashScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    // Com o app já aberto o link chega em onNewIntent; na abertura, o NavHost já trata o intent.
    val activity = LocalContext.current as? ComponentActivity
    DisposableEffect(activity, navController) {
        val listener = Consumer<Intent> { intent ->
            val link = intent.data
            if (link != null && navController.graph.hasDeepLink(link)) {
                navController.navigate(link)
            }
        }
        activity?.addOnNewIntentListener(listener)
        onDispose { activity?.removeOnNewIntentListener(listener) }
    }

    NavHost(
        navController    = navController,
        startDestination = Screen.Splash.route
    ) {

        composable(Screen.Splash.route) {
            SplashScreen(navController = navController)
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController = navController)
        }

        composable(Screen.Home.route) {
            HomeScreen(navController = navController)
        }

        composable(Screen.Scanner.route) {
            ScannerScreen(navController = navController)
        }

        composable(Screen.History.route) {
            HistoryScreen(navController = navController)
        }
        composable(
            route      = Screen.Notifications.route,
            deepLinks  = listOf(
                navDeepLink { uriPattern = Screen.NOTIFICATIONS_DEEP_LINK }
            )
        ) {
            NotificationsScreen(navController = navController)
        }
        composable(
            route     = Screen.Detail.route,
            arguments = listOf(
                navArgument(Screen.Detail.ARG_EXPENSE_ID) {
                    type = NavType.LongType
                }
            ),
            deepLinks = listOf(
                navDeepLink { uriPattern = Screen.Detail.DEEP_LINK_PATTERN }
            )
        ) {
            DetailScreen(navController = navController)
        }
    }
}
