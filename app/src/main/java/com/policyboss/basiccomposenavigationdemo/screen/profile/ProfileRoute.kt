package com.policyboss.basiccomposenavigationdemo.screen.profile

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable

@Composable
fun ProfileRoute(
    innerPadding: PaddingValues,
    onDetailClick: (itemId: Int, title: String) -> Unit,
    onBackClick: () -> Unit
) {
    ProfileScreen(
        innerPadding = innerPadding,
        onDetailClick = onDetailClick,
        onBackClick = onBackClick
    )
}
