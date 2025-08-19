package com.wyg.tmdbmovies.core.ui.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.wyg.tmdbmovies.core.ui.MainScreen
import kotlinx.serialization.Serializable


@Serializable
data object MainRoute

fun NavHostController.navigationMain() = navigate(route = MainRoute)


fun NavGraphBuilder.mainScreen(onHomeBoxClick: () -> Unit) {
    composable<MainRoute> {
        MainScreen(onHomeBoxClick)
    }
}