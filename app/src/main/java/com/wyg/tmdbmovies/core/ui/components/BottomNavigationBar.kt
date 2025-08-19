package com.wyg.tmdbmovies.core.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable


@Composable
fun BottomNavigationBar(
    currentPager: Int,
    onBottomItemClick:(Int) -> Unit
) {
    val bottomItems = listOf("home","player", "my")

    NavigationBar {
        bottomItems.forEachIndexed { index, item ->
            NavigationBarItem(
                selected = index == currentPager,
                onClick = {
                    onBottomItemClick(index)
                },
                icon = {
                    Icon(
                        imageVector = Icons.Default.Home,
                        contentDescription = null
                    )
                },
                label = {
                    Text(
                        text = item
                    )
                }

            )
        }
    }
}