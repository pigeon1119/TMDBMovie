package com.wyg.tmdbmovies.feature.personal.navitation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import com.wyg.tmdbmovies.feature.personal.ui.PersonalScreen
import kotlinx.serialization.Serializable

@Serializable
data object PersonalRoute

fun NavHostController.navigationPersonal() = navigate(route = PersonalRoute)

fun NavGraphBuilder.personalScreen() {
   composable<PersonalRoute> {
       PersonalScreen()
   }
}