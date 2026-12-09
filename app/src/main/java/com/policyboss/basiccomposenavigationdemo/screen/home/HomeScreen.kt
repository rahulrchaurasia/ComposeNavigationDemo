package com.policyboss.basiccomposenavigationdemo.screen.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.policyboss.basiccomposenavigationdemo.ui.theme.BasicComposeNavigationDemoTheme
import android.content.res.Configuration
import androidx.compose.material3.Surface
import androidx.compose.foundation.layout.PaddingValues

@Composable
fun HomeScreen(
    innerPadding: PaddingValues,
    onProfileClick: () -> Unit,
    onSettingsClick: () -> Unit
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
            text = "Home Screen",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = onProfileClick) {
            Text("Go to Profile")
        }

        Button(onClick = onSettingsClick) {
            Text("Go to Settings")
        }
    }
}

@Preview(name = "HomeScreen - Light", showBackground = true, showSystemUi = true)
@Preview(
    name = "HomeScreen - Dark",
    showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun HomeScreenPreview() {
    BasicComposeNavigationDemoTheme {
        Surface {
            HomeScreen(
                innerPadding = PaddingValues(),
                onProfileClick = {},
                onSettingsClick = {}
            )
        }
    }
}
