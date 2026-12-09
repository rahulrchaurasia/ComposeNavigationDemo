package com.policyboss.basiccomposenavigationdemo.navigation

import kotlinx.serialization.Serializable

// Each screen is a @Serializable type; Navigation Compose turns it into a route.

@Serializable
data object Home

@Serializable
data object Profile

@Serializable
data object Settings

// Detail needs arguments, so it is a data class
@Serializable
data class Detail(val itemId: Int, val title: String)
