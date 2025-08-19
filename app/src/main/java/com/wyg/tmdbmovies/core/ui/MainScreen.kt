package com.wyg.tmdbmovies.core.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.wyg.tmdbmovies.core.ui.components.BottomNavigationBar
import com.wyg.tmdbmovies.feature.home.navigation.navigationHome
import com.wyg.tmdbmovies.feature.personal.navitation.navigationPersonal
import com.wyg.tmdbmovies.feature.player.navigation.navigationPlayer

@Composable
fun MainScreen(onHomeBoxClick: () -> Unit) {

    val bottomNavController = rememberNavController()
    var currentPager by remember { mutableIntStateOf(0) }
    Scaffold(
        bottomBar = { BottomNavigationBar(
            currentPager = currentPager,
            onBottomItemClick = { index ->
                currentPager = index
        }) }
    ) { innerPadding ->
        MainNavHost(
            navHostController = bottomNavController,
            modifier = Modifier.padding(innerPadding),
            onBoxClick = onHomeBoxClick

        )
        LaunchedEffect(currentPager) {
            when(currentPager) {
                0 -> bottomNavController.navigationHome()
                1 -> bottomNavController.navigationPlayer()
                2 -> bottomNavController.navigationPersonal()
            }
        }

    }

}