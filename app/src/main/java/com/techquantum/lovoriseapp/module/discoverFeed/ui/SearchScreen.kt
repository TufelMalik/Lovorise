package com.techquantum.lovoriseapp.module.discoverFeed.ui

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview

// Premium UI Color Palette consistent with Lovorise Design System
private val BrandPrimary = Color(0xFFFF3B5C)      // Vibrant Crimson/Coral
private val BrandSecondary = Color(0xFF16161F)    // Dark Premium Surface Gray
private val BackgroundDark = Color(0xFF0B0B0F)    // Deep Obsidian Black
private val TextMuted = Color(0xFF8E8E93)         // Soft gray supporting text
private val ActiveGreen = Color(0xFF00E676)       // Active online status indicator

data class SuggestedUser(
    val id: String,
    val name: String,
    val age: Int,
    val distanceKm: Int,
    val location: String,
    val bio: String,
    val avatarUrl: String, // Kept for reference, represented using styled monogram in preview
    val tags: List<String>,
    val gender: String, // "Male", "Female", "Other"
    val isOnline: Boolean = false
)

val mockSuggestedUsers = listOf(
    SuggestedUser(
        id = "user_1",
        name = "Aisha Gupta",
        age = 24,
        distanceKm = 5,
        location = "New Delhi, India",
        bio = "Love wandering around ancient architecture, drinking matcha, and capturing light.",
        avatarUrl = "",
        tags = listOf("Design", "Travel", "Coffee"),
        gender = "Female",
        isOnline = true
    ),
    SuggestedUser(
        id = "user_2",
        name = "Kunal Verma",
        age = 27,
        distanceKm = 12,
        location = "Noida, India",
        bio = "Weekend cyclist, amateur chef, and design engineer. Let's explore new food spots!",
        avatarUrl = "",
        tags = listOf("Cycling", "Cooking", "Engineering"),
        gender = "Male",
        isOnline = false
    ),
    SuggestedUser(
        id = "user_3",
        name = "Sasha Malhotra",
        age = 25,
        distanceKm = 3,
        location = "New Delhi, India",
        bio = "Yoga teacher and self-care advocate. Always down for sunset walks and fresh conversations.",
        avatarUrl = "",
        tags = listOf("Yoga", "Fitness", "Nature"),
        gender = "Female",
        isOnline = true
    ),
    SuggestedUser(
        id = "user_4",
        name = "Rohan Das",
        age = 29,
        distanceKm = 25,
        location = "Gurugram, India",
        bio = "Tech builder by day, jazz vinyl collector by night. Let's trade favorite music recommendations.",
        avatarUrl = "",
        tags = listOf("Tech", "Music", "Jazz"),
        gender = "Male",
        isOnline = true
    ),
    SuggestedUser(
        id = "user_5",
        name = "Priya Sharma",
        age = 22,
        distanceKm = 8,
        location = "New Delhi, India",
        bio = "Literature graduate. Obsessed with magic realism, heavy rain, and independent cinemas.",
        avatarUrl = "",
        tags = listOf("Books", "Movies", "Writing"),
        gender = "Female",
        isOnline = false
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Search input state
    var searchQuery by remember { mutableStateOf("") }

    // Toggle for the premium expandable local filter drawer
    var showFilters by remember { mutableStateOf(false) }

    // Mutable list of recent searches for dynamic deletion and addition
    var recentSearches by remember {
        mutableStateOf(listOf("Monika", "New Delhi", "Designers", "Cafe Connection"))
    }

    // Filter parameters
    var selectedDistanceLimit by remember { mutableStateOf(30f) } // Max distance in Km
    var selectedAgeRange by remember { mutableStateOf(18f..35f) } // Age range
    var selectedGenderFilter by remember { mutableStateOf("All") } // "All", "Female", "Male"

    val keyboardController = LocalSoftwareKeyboardController.current

    // Reactive computation of filtered users based on inputs and sliders
    val filteredUsers = remember(searchQuery, selectedDistanceLimit, selectedAgeRange, selectedGenderFilter) {
        mockSuggestedUsers.filter { user ->
            // Match text query against name, bio, location, or tags
            val matchesQuery = searchQuery.isEmpty() ||
                    user.name.contains(searchQuery, ignoreCase = true) ||
                    user.bio.contains(searchQuery, ignoreCase = true) ||
                    user.location.contains(searchQuery, ignoreCase = true) ||
                    user.tags.any { it.contains(searchQuery, ignoreCase = true) }

            // Match sliders and categories
            val matchesDistance = user.distanceKm <= selectedDistanceLimit
            val matchesAge = user.age >= selectedAgeRange.start.toInt() && user.age <= selectedAgeRange.endInclusive.toInt()
            val matchesGender = selectedGenderFilter == "All" || user.gender == selectedGenderFilter

            matchesQuery && matchesDistance && matchesAge && matchesGender
        }
    }

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .background(BackgroundDark)
                    .statusBarsPadding()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Fluent Back Navigation trigger
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .size(40.dp)
                            .background(BrandSecondary, CircleShape)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back to Feed",
                            tint = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Optimized Search Input Field
                    TextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp),
                        placeholder = {
                            Text("Search by name, tags, or bio...", color = TextMuted, fontSize = 14.sp)
                        },
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = BrandSecondary,
                            unfocusedContainerColor = BrandSecondary,
                            disabledContainerColor = BrandSecondary,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        ),
                        shape = RoundedCornerShape(24.dp),
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = "Search Icon",
                                tint = TextMuted
                            )
                        },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(
                                        imageVector = Icons.Default.Clear,
                                        contentDescription = "Clear Input",
                                        tint = Color.White
                                    )
                                }
                            }
                        },
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                        keyboardActions = KeyboardActions(onSearch = {
                            if (searchQuery.isNotBlank() && !recentSearches.contains(searchQuery.trim())) {
                                recentSearches = listOf(searchQuery.trim()) + recentSearches
                            }
                            keyboardController?.hide()
                        })
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    // Premium Filter Toggle Button
                    IconButton(
                        onClick = { showFilters = !showFilters },
                        modifier = Modifier
                            .size(50.dp)
                            .background(
                                color = if (showFilters) BrandPrimary else BrandSecondary,
                                shape = RoundedCornerShape(16.dp)
                            )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Tune,
                            contentDescription = "Tuning Filters",
                            tint = Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                AnimatedVisibility(
                    visible = showFilters,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(BrandSecondary)
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Text(
                            text = "Local Search Filtering",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        // 1. Distance Slider
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Maximum Distance", color = TextMuted, fontSize = 12.sp)
                                Text("${selectedDistanceLimit.toInt()} Km", color = BrandPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                            Slider(
                                value = selectedDistanceLimit,
                                onValueChange = { selectedDistanceLimit = it },
                                valueRange = 1f..100f,
                                colors = SliderDefaults.colors(
                                    thumbColor = BrandPrimary,
                                    activeTrackColor = BrandPrimary,
                                    inactiveTrackColor = Color.Gray.copy(alpha = 0.3f)
                                )
                            )
                        }

                        // 2. Age Range Slider
                        Column {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Age Range Target", color = TextMuted, fontSize = 12.sp)
                                Text(
                                    text = "${selectedAgeRange.start.toInt()} - ${selectedAgeRange.endInclusive.toInt()} yrs",
                                    color = BrandPrimary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            RangeSlider(
                                value = selectedAgeRange,
                                onValueChange = { selectedAgeRange = it },
                                valueRange = 18f..60f,
                                colors = SliderDefaults.colors(
                                    thumbColor = BrandPrimary,
                                    activeTrackColor = BrandPrimary,
                                    inactiveTrackColor = Color.Gray.copy(alpha = 0.3f)
                                )
                            )
                        }

                        // 3. Gender Segmented Selector
                        Column {
                            Text("Gender Interest", color = TextMuted, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(8.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf("All", "Female", "Male").forEach { gender ->
                                    val isSelected = selectedGenderFilter == gender
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(if (isSelected) BrandPrimary else Color.Black.copy(alpha = 0.3f))
                                            .clickable { selectedGenderFilter = gender }
                                            .padding(vertical = 10.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = gender,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (isSelected) Color.White else TextMuted
                                        )
                                    }
                                }
                            }
                        }

                        // Reset CTA Button
                        TextButton(
                            onClick = {
                                selectedDistanceLimit = 30f
                                selectedAgeRange = 18f..35f
                                selectedGenderFilter = "All"
                            },
                            modifier = Modifier.align(Alignment.End)
                        ) {
                            Text("Reset Filters", color = Color.White.copy(alpha = 0.6f), fontSize = 13.sp)
                        }
                    }
                }
            }
        },
        containerColor = BackgroundDark
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            // Recent Searches Segment (only show if searches exist)
            if (recentSearches.isNotEmpty() && searchQuery.isEmpty()) {
                item {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Recent Searches",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "Clear All",
                                fontSize = 12.sp,
                                color = BrandPrimary,
                                modifier = Modifier.clickable { recentSearches = emptyList() }
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            items(recentSearches) { search ->
                                Row(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(16.dp))
                                        .background(BrandSecondary)
                                        .clickable { searchQuery = search }
                                        .padding(horizontal = 14.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.History,
                                        contentDescription = null,
                                        tint = TextMuted,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Text(
                                        text = search,
                                        color = Color.White,
                                        fontSize = 12.sp
                                    )
                                    Icon(
                                        imageVector = Icons.Default.Close,
                                        contentDescription = "Remove Search",
                                        tint = TextMuted,
                                        modifier = Modifier
                                            .size(12.dp)
                                            .clickable { recentSearches = recentSearches.filter { it != search } }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Suggestions Feed Title segment
            item {
                Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text(
                        text = if (searchQuery.isNotEmpty()) "Search Results (${filteredUsers.size})" else "Suggested Users Near You",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White
                    )
                }
            }

            // User Cards dynamic rendering
            if (filteredUsers.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(48.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                imageVector = Icons.Default.Group,
                                contentDescription = "No Users",
                                tint = TextMuted,
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = "No matched profiles found",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Try broadening your filters or typing different keywords.",
                                fontSize = 12.sp,
                                color = TextMuted,
                                modifier = Modifier.padding(horizontal = 16.dp)
                            )
                        }
                    }
                }
            } else {
                items(filteredUsers) { user ->
                    SuggestedUserRow(
                        user = user,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun SuggestedUserRow(
    user: SuggestedUser,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = BrandSecondary)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Profile Monogram placeholder representing user avatar visually
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(
                                Brush.radialGradient(
                                    colors = listOf(Color(0xFF4158D0), Color(0xFFC850C0))
                                )
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = user.name.take(1),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )

                        // Online green dot badge overlay
                        if (user.isOnline) {
                            Box(
                                modifier = Modifier
                                    .size(12.dp)
                                    .background(ActiveGreen, CircleShape)
                                    .align(Alignment.BottomEnd)
                                    .padding(2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = user.name,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${user.age} yrs",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = BrandPrimary
                            )
                        }

                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = "Distance marker",
                                tint = BrandPrimary,
                                modifier = Modifier.size(12.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "${user.distanceKm} Km away • ${user.location}",
                                fontSize = 11.sp,
                                color = TextMuted
                            )
                        }
                    }
                }

                // Match Badge Pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(BrandPrimary.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Match",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = BrandPrimary
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Bio
            Text(
                text = user.bio,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                color = Color.White.copy(alpha = 0.85f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Tags List Layout
            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                user.tags.take(3).forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .background(Color.White.copy(alpha = 0.05f))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "#$tag",
                            fontSize = 10.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // CTA action rows aligning perfectly with the Lovorise connection mechanics
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = BrandPrimary),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.PersonAdd,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Connect", fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(38.dp)
                        .background(Color.White.copy(alpha = 0.06f), RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.ChatBubbleOutline,
                        contentDescription = "Quick Message Request",
                        tint = Color.White,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Search Screen Flow - Dark Modern")
@Composable
fun SearchScreenPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundDark
    ) {
        SearchScreen(onBackClick = {})
    }
}