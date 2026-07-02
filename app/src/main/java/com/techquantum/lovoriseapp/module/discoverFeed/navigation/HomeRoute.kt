package com.techquantum.lovoriseapp.module.discoverFeed.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class HomeRoute {
    @Serializable
    data object DiscoverFeed : HomeRoute()
    @Serializable
    data object Search  : HomeRoute()

    @Serializable
    data class StoriesScreen(val storyId: String) : HomeRoute()
}