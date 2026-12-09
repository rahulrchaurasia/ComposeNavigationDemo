package com.policyboss.basiccomposenavigationdemo.screen.setting

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable

@Composable
fun SettingsRoute(
    innerPadding: PaddingValues,
    onBackClick: () -> Unit
) {
    SettingsScreen(
        innerPadding = innerPadding,
        onBackClick = onBackClick
    )
}
