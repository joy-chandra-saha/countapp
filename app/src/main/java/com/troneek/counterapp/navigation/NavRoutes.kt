package com.troneek.counterapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface NavRoutes {
 @Serializable
 data object Home : NavRoutes
}