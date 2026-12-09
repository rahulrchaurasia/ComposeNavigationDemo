package com.policyboss.basiccomposenavigationdemo.screen.detail

import android.content.res.Configuration
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.policyboss.basiccomposenavigationdemo.ui.theme.BasicComposeNavigationDemoTheme

@Composable
fun DetailScreen(
    innerPadding: PaddingValues,
    itemId: Int,
    title: String,
    onBackToHomeClick: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(innerPadding)   // safe area: keeps content clear of app bar / bottom bar
            .padding(24.dp),         // the screen's own spacing
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Detail Screen",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(text = "Title: $title")
        Text(text = "Item id: $itemId")

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onBackToHomeClick) {
            Text("Back to Home")
        }
    }
}

@Preview(name = "DetailScreen - Light", showBackground = true, showSystemUi = true)
@Preview(
    name = "DetailScreen - Dark",
    showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun DetailScreenPreview() {
    BasicComposeNavigationDemoTheme {
        Surface {
            DetailScreen(
                innerPadding = PaddingValues(),
                itemId = 101,
                title = "My Profile Details",
                onBackToHomeClick = {}
            )
        }
    }
}
