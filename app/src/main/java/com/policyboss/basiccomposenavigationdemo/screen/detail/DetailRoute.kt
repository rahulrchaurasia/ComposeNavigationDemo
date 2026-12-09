package com.policyboss.basiccomposenavigationdemo.screen.detail

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable

@Composable
fun DetailRoute(
    innerPadding: PaddingValues,
    itemId: Int,
    title: String,
    onBackToHomeClick: () -> Unit
) {
    DetailScreen(
        innerPadding = innerPadding,
        itemId = itemId,
        title = title,
        onBackToHomeClick = onBackToHomeClick
    )
}
