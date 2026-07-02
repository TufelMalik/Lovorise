package com.techquantum.lovoriseapp.model.data

data class StoryItem(
    val id: String,
    val userName: String,
    val initial: String,
    val hasUnseen: Boolean,
    val isMyStory: Boolean = false
)