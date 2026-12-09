package com.policyboss.basiccomposenavigationdemo.screen.profile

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
fun ProfileScreen(
    innerPadding: PaddingValues,
    onDetailClick: (itemId: Int, title: String) -> Unit,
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
            text = "Profile Screen",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = { onDetailClick(101, "My Profile Details") }) {
            Text("Go to Detail")
        }

        Button(onClick = onBackClick) {
            Text("Back")
        }
    }
}

@Preview(name = "ProfileScreen - Light", showBackground = true, showSystemUi = true)
@Preview(
    name = "ProfileScreen - Dark",
    showBackground = true,
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ProfileScreenPreview() {
    BasicComposeNavigationDemoTheme {
        Surface {
            ProfileScreen(
                innerPadding = PaddingValues(),
                onDetailClick = { _, _ -> },
                onBackClick = {}
            )
        }
    }
}
