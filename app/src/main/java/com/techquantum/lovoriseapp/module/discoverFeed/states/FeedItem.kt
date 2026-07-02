package com.techquantum.lovoriseapp.module.discoverFeed.states

sealed interface FeedItem {
    data class ContentCard(
        val id: String,
        val userName: String,
        val age: Int,
        val location: String,
        val postTitle: String,
        val imageCount: Int,
        val currentImageIndex: Int,
        val isLvrPlus: Boolean,
        val likeCount: Int,
        val commentCount: Int,
        val bookmarkCount: Int,
        val shareCount: Int,
        val gradientStart: androidx.compose.ui.graphics.Color,
        val gradientEnd: androidx.compose.ui.graphics.Color
    ) : FeedItem

    data class ProfileRecommendation(
        val id: String,
        val userName: String,
        val age: Int,
        val location: String,
        val bio: String,
        val tags: List<String>
    ) : FeedItem
}