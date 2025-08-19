package com.wyg.tmdbmovies.core.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.wyg.tmdbmovies.feature.home.navigation.navigationToWatchListMovie
import com.wyg.tmdbmovies.feature.home.navigation.watchListMovieScreen

@Composable
fun MovieNavHost(
    navHostController: NavHostController,
    modifier: Modifier
) {
   NavHost(
       navController = navHostController,
       startDestination = MainRoute
   ) {
       mainScreen(
           onHomeBoxClick =  navHostController::navigationToWatchListMovie
       )
       watchListMovieScreen()
   }

}


