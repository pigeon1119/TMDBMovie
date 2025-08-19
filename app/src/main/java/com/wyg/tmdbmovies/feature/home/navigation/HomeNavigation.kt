package com.wyg.tmdbmovies.feature.home.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.NavOptions
import androidx.navigation.compose.composable
import com.wyg.tmdbmovies.feature.home.ui.HomeScreen
import kotlinx.serialization.Serializable


@Serializable
data object HomeRoute

fun NavHostController.navigationHome() = navigate(route = HomeRoute)


fun NavGraphBuilder.homeScreen(onHomeBoxClick:() -> Unit) {
    composable<HomeRoute> {
        HomeScreen(onHomeBoxClick)
    }

}