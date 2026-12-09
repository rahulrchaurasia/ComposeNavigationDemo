package com.policyboss.basiccomposenavigationdemo.screen.setting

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
fun SettingsScreen(
    innerPadding: PaddingValues,
    onBackClick: () -> Unit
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
            text = "Settings Screen",
            style = MaterialTheme.typography.headlineMedium
        )

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}

@Preview(name = "SettingsScreen - Light", showBackground = true, showSystemUi = true)
@Preview(
    name = "SettingsScreen - Dark",
    showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun SettingsScreenPreview() {
    BasicComposeNavigationDemoTheme {
        Surface {
            SettingsScreen(
                innerPadding = PaddingValues(),
                onBackClick = {}
            )
        }
    }
}
