package com.wyg.tmdbmovies.core.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.wyg.tmdbmovies.feature.home.navigation.HomeRoute
import com.wyg.tmdbmovies.feature.home.navigation.homeScreen
import com.wyg.tmdbmovies.feature.home.ui.HomeScreen
import com.wyg.tmdbmovies.feature.personal.navitation.personalScreen
import com.wyg.tmdbmovies.feature.player.navigation.playScreen


@Composable
fun MainNavHost(
    navHostController: NavHostController,
    modifier: Modifier,
    onBoxClick:() -> Unit
) {
   NavHost(
       navController = navHostController,
       startDestination = HomeRoute
   ) {
       homeScreen(onBoxClick)
       playScreen()
       personalScreen()

   }

}