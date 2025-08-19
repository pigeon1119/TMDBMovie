package com.wyg.tmdbmovies.feature.home.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.wyg.tmdbmovies.feature.home.navigation.navigationToWatchListMovie

@Composable
fun HomeScreen(
    onHomeBoxClick:() -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            Modifier.clickable(
                onClick = onHomeBoxClick
            )
        ) {
            Text(
                text = "home",
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp
            )
        }


    }
}