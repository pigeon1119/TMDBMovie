package com.wyg.tmdbmovies.feature.home.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.wyg.tmdbmovies.feature.home.ui.WatchListMovieScreen
import kotlinx.serialization.Serializable

@Serializable
data object WatchListMovieRoute

fun NavHostController.navigationToWatchListMovie() = navigate(route = WatchListMovieRoute)

fun NavGraphBuilder.watchListMovieScreen() {
    composable<WatchListMovieRoute>() {
        WatchListMovieScreen()
    }
}