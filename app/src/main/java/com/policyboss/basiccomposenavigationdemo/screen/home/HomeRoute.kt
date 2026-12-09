package com.policyboss.basiccomposenavigationdemo.screen.home

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable

@Composable
fun HomeRoute(
    innerPadding: PaddingValues,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    HomeScreen(
        innerPadding = innerPadding,
        onProfileClick = onProfileClick,
        onSettingsClick = onSettingsClick
    )
}
