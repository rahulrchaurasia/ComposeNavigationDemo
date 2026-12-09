package com.policyboss.basiccomposenavigationdemo.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.policyboss.basiccomposenavigationdemo.screen.detail.DetailRoute
import com.policyboss.basiccomposenavigationdemo.screen.home.HomeRoute
import com.policyboss.basiccomposenavigationdemo.screen.profile.ProfileRoute
import com.policyboss.basiccomposenavigationdemo.screen.setting.SettingsRoute

/*
NavController is only inside AppNavHost.

We don't pass it to HomeScreen, ProfileScreen, SettingsScreen or DetailScreen.

This is a cleaner separation of responsibilities.

innerPadding comes from MainActivity's Scaffold and is passed to every screen,
so each screen decides how to respect the app bar / bottom bar / system bar area
(e.g. Modifier.padding(innerPadding) or LazyColumn(contentPadding = innerPadding)).

Flow:
  Home -> Profile -> Detail
  Back from Detail (button OR system back gesture) -> Home (Profile is skipped)
 */
@Composable
fun AppNavHost(
    innerPadding: PaddingValues,          // from MainActivity's Scaffold (top/bottom bars + system bars)
    modifier: Modifier = Modifier
) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Home,
        modifier = modifier
    ) {

        composable<Home> {

            HomeRoute(
                innerPadding = innerPadding,
                onProfileClick = {
                    navController.navigate(Profile)
                },
                onSettingsClick = {
                    navController.navigate(Settings)
                }
            )
        }

        composable<Profile> {

            ProfileRoute(
                innerPadding = innerPadding,
                onDetailClick = { itemId, title ->
                    navController.navigate(Detail(itemId = itemId, title = title)) {
                        // Remove Profile from the back stack while opening Detail.
                        // Back stack becomes [Home, Detail], so BOTH the Back button
                        // and the system back gesture on Detail land on Home.
                        popUpTo<Home> { inclusive = false }
                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<Settings> {

            SettingsRoute(
                innerPadding = innerPadding,
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable<Detail> { backStackEntry ->

            // Read the type-safe arguments
            val detail = backStackEntry.toRoute<Detail>()

            DetailRoute(
                innerPadding = innerPadding,
                itemId = detail.itemId,
                title = detail.title,
                onBackToHomeClick = {
                    // Go straight back to Home (Home stays, everything above it is removed)
                    navController.popBackStack<Home>(inclusive = false)
                }
            )
        }
    }
}
