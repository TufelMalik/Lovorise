package com.techquantum.lovoriseapp.module.home.navigation

import kotlinx.serialization.Serializable

@kotlinx.serialization.Serializable
sealed class HomeRoute {
    @Serializable
    data object HomeScreen : HomeRoute()
}