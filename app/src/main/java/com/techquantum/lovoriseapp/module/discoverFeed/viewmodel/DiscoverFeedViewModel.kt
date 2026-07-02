package com.techquantum.lovoriseapp.module.discoverFeed.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import com.techquantum.lovoriseapp.model.data.StoryItem
import com.techquantum.lovoriseapp.module.discoverFeed.states.FeedItem

class DiscoverFeedViewModel : ViewModel() {

    // Mock stories data
    val stories = listOf(
        StoryItem("1", "My Story", "M", true, isMyStory = true),
        StoryItem("2", "Samantha", "S", true),
        StoryItem("3", "Alex_T", "A", true),
        StoryItem("4", "Sofia_R", "S", false),
        StoryItem("5", "David_K", "D", false)
    )

    // Mock feed items data
    val feedItems = listOf(
        FeedItem.ContentCard(
            id = "post_1",
            userName = "Monika",
            age = 26,
            location = "Mumbai, India",
            postTitle = "Monika / Post 1",
            imageCount = 2,
            currentImageIndex = 1,
            isLvrPlus = true,
            likeCount = 340,
            commentCount = 9,
            bookmarkCount = 52,
            shareCount = 24,
            gradientStart = Color(0xFF4158D0),
            gradientEnd = Color(0xFFC850C0)
        ),
        FeedItem.ProfileRecommendation(
            id = "reco_1",
            userName = "Tufel Malik",
            age = 24,
            location = "New Delhi, India",
            bio = "Exploring architectural moments. Love photography, geometric styling, and deep coffee chats.",
            tags = listOf("Design", "Travel", "Coffee")
        ),
        FeedItem.ContentCard(
            id = "post_2",
            userName = "Aisha Gupta",
            age = 24,
            location = "Bangalore, India",
            postTitle = "Chasing sunsets and beautiful horizons.",
            imageCount = 1,
            currentImageIndex = 1,
            isLvrPlus = false,
            likeCount = 1220,
            commentCount = 45,
            bookmarkCount = 189,
            shareCount = 92,
            gradientStart = Color(0xFF00DBDE),
            gradientEnd = Color(0xFFFC00FF)
        )
    )
}

