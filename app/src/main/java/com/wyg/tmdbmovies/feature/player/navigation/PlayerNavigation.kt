package com.wyg.tmdbmovies.feature.player.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.wyg.tmdbmovies.feature.player.ui.PlayerScreen
import kotlinx.serialization.Serializable


@Serializable
data object PlayerRoute

fun NavHostController.navigationPlayer() = navigate(route = PlayerRoute)

fun NavGraphBuilder.playScreen() {
    composable<PlayerRoute> {
        PlayerScreen()
    }
}