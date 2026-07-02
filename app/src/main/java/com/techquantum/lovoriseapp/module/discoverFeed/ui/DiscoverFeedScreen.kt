package com.techquantum.lovoriseapp.module.discoverFeed.ui

import androidx.compose.animation.*
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.techquantum.lovoriseapp.model.data.StoryItem
import com.techquantum.lovoriseapp.module.discoverFeed.states.FeedItem
import com.techquantum.lovoriseapp.module.discoverFeed.viewmodel.DiscoverFeedViewModel
import com.techquantum.lovoriseapp.theme.ThemeColors.BackgroundDarkPremium
import com.techquantum.lovoriseapp.theme.ThemeColors.Primary
import com.techquantum.lovoriseapp.theme.ThemeColors.Secondary
import com.techquantum.lovoriseapp.theme.ThemeColors.StoryBlueBorder
import com.techquantum.lovoriseapp.theme.ThemeColors.TextMuted
import com.techquantum.lovoriseapp.theme.ThemeColors
import com.techquantum.lovoriseapp.theme.ThemeColors.Primary
import com.techquantum.lovoriseapp.theme.ThemeColors.Secondary

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DiscoverFeedScreen(
    onSearchClick: () -> Unit,
    onStoryClick: (String) -> Unit,
    viewModel: DiscoverFeedViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    // True: Full-screen TikTok style (Story row completely omitted for zero-clutter)
    // False: Modular Card scrolling view (Story row is present at the top)
    var isImmersiveMode by remember { mutableStateOf(true) }
    var selectedTab by remember { mutableStateOf("For You") }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ThemeColors.DarkBackground)
    ) {
        if (isImmersiveMode) {
            /*
               IMMERSIVE FULL SCREEN MODE:
               Feed items scale to full screen, and the story UI is completely excluded.
            */
            val pagerState = rememberPagerState(pageCount = { viewModel.feedItems.size })

            VerticalPager(
                state = pagerState,
                modifier = Modifier.fillMaxSize()
            ) { page ->
                val item = viewModel.feedItems[page]
                Box(modifier = Modifier.fillMaxSize()) {
                    when (item) {
                        is FeedItem.ContentCard -> {
                            ImmersiveFeedCard(card = item)
                        }
                        is FeedItem.ProfileRecommendation -> {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(ThemeColors.BackgroundDarkPremium)
                                    .padding(horizontal = 16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                ProfileCard(profile = item)
                            }
                        }
                    }
                }
            }

            /* Floating Translucent Header placed cleanly at the top of full screen */
            DiscoverHeader(
                selectedTab = selectedTab,
                onTabSelected = { selectedTab = it },
                onSearchClick = onSearchClick,
                isImmersive = true,
                onModeToggle = { isImmersiveMode = !isImmersiveMode },
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color.Black.copy(alpha = 0.7f),
                                Color.Transparent
                            )
                        )
                    )
            )
        } else {
            /*
               CLASSIC MODULE CARD MODE:
               Stories row is elegantly preserved at the very top of the scrolling list.
            */
            Column(modifier = Modifier.fillMaxSize()) {
                DiscoverHeader(
                    selectedTab = selectedTab,
                    onTabSelected = { selectedTab = it },
                    onSearchClick = onSearchClick,
                    isImmersive = false,
                    onModeToggle = { isImmersiveMode = !isImmersiveMode }
                )

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 24.dp)
                ) {
                    // Only render stories in Classic Scroll Mode as requested
                    item {
                        HorizontalStoriesRow(
                            stories = viewModel.stories,
                            onStoryClick = onStoryClick,
                            modifier = Modifier.padding(vertical = 12.dp)
                        )
                    }

                    items(viewModel.feedItems) { item ->
                        Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                            when (item) {
                                is FeedItem.ContentCard -> {
                                    ClassicFeedCard(card = item)
                                }
                                is FeedItem.ProfileRecommendation -> {
                                    ProfileCard(profile = item)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}


@Composable
fun DiscoverHeader(
    selectedTab: String,
    onTabSelected: (String) -> Unit,
    onSearchClick: () -> Unit,
    isImmersive: Boolean,
    onModeToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // High fidelity custom active tab state switcher
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(24.dp))
                .background(Color.Black.copy(alpha = 0.3f))
                .padding(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            listOf("For You", "Connection").forEach { tab ->
                val isActive = selectedTab == tab
                val targetBgColor by animateColorAsState(
                    targetValue = if (isActive) Primary else Color.Transparent,
                    label = "tabBackground"
                )
                val targetTextColor by animateColorAsState(
                    targetValue = if (isActive) Color.White else TextMuted,
                    label = "tabText"
                )

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(targetBgColor)
                        .clickable { onTabSelected(tab) }
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = tab,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = targetTextColor
                    )
                }
            }
        }

        // Action icons including the required Search flow entrypoint
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            // Mode Switch Toggle (Immersive Pager vs Classic Cards)
            IconButton(
                onClick = onModeToggle,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Black.copy(alpha = 0.4f), CircleShape)
            ) {
                Icon(
                    imageVector = if (isImmersive) Icons.Default.GridView else Icons.Default.Fullscreen,
                    contentDescription = "Toggle Feed Mode",
                    tint = Color.White
                )
            }

            // Search Trigger
            IconButton(
                onClick = onSearchClick,
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Black.copy(alpha = 0.4f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Profiles",
                    tint = Color.White
                )
            }

            // Notification indicator
            IconButton(
                onClick = { },
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Black.copy(alpha = 0.4f), CircleShape)
            ) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = "Notifications",
                    tint = Color.White
                )
            }
        }
    }
}


@Composable
fun HorizontalStoriesRow(
    stories: List<StoryItem>,
    onStoryClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        items(stories) { story ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { onStoryClick(story.id) }
                    .width(72.dp)
            ) {
                Box(
                    modifier = Modifier.size(68.dp),
                    contentAlignment = Alignment.Center
                ) {
                    // Profile active circle highlight ring
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .border(
                                width = 2.dp,
                                color = when {
                                    story.isMyStory -> Color.Transparent
                                    story.hasUnseen -> Primary
                                    else -> Color.Gray.copy(alpha = 0.4f)
                                },
                                shape = CircleShape
                            )
                    )

                    // Avatar placeholder
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(Secondary),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = story.initial,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color.White
                        )

                        // Add story icon overlay if my story
                        if (story.isMyStory) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .background(StoryBlueBorder, CircleShape)
                                    .border(1.5.dp, ThemeColors.BackgroundDarkPremium, CircleShape)
                                    .align(Alignment.BottomEnd),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "Add Story",
                                    tint = Color.White,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = story.userName,
                    fontSize = 11.sp,
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}


@Composable
fun ImmersiveFeedCard(
    card: FeedItem.ContentCard,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
    ) {
        // High fidelity modern mesh gradient representing the post content visually
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(card.gradientStart, card.gradientEnd)
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = card.postTitle,
                fontSize = 32.sp,
                fontWeight = FontWeight.Black,
                color = Color.White.copy(alpha = 0.15f)
            )
        }

        // Overlay element container (Pills + Pagination)
        Box(
            modifier = Modifier
                .statusBarsPadding()
                .padding(top = 80.dp, start = 16.dp, end = 16.dp)
                .fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (card.isLvrPlus) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Primary)
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "LVR+",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                if (card.imageCount > 1) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Black.copy(alpha = 0.5f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "${card.currentImageIndex}/${card.imageCount}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }
        }

        // Action interaction sidebar aligned to the right edge
        ActionSidebar(
            card = card,
            modifier = Modifier
                .align(Alignment.CenterEnd)
                .padding(end = 16.dp, top = 300.dp)
        )

        // Metadata block styled beautifully at the bottom left
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .navigationBarsPadding()
                .padding(start = 16.dp, bottom = 48.dp, end = 80.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = card.userName,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .background(Color(0xFF00E676), CircleShape)
                )
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Primary,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${card.age} Yrs • ${card.location}",
                    fontSize = 13.sp,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
    }
}


@Composable
fun ClassicFeedCard(
    card: FeedItem.ContentCard,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(420.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Secondary)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            // Visual mesh representation
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(card.gradientStart, card.gradientEnd)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = card.postTitle,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.2f)
                )
            }

            // Top overlay bar inside the classic card frame
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (card.isLvrPlus) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Primary)
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "LVR+",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.width(1.dp))
                    }

                    if (card.imageCount > 1) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(Color.Black.copy(alpha = 0.6f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "${card.currentImageIndex}/${card.imageCount}",
                                fontSize = 10.sp,
                                color = Color.White
                            )
                        }
                    }
                }

                // Interactive sidebar
                ActionSidebar(
                    card = card,
                    modifier = Modifier.align(Alignment.CenterEnd)
                )

                // Bottom details
                Column(modifier = Modifier.align(Alignment.BottomStart)) {
                    Text(
                        text = card.userName,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = "${card.age} Yrs • ${card.location}",
                        fontSize = 12.sp,
                        color = TextMuted
                    )
                }
            }
        }
    }
}


@Composable
fun ActionSidebar(
    card: FeedItem.ContentCard,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.width(56.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Quick connection add button trigger
        Box(
            modifier = Modifier
                .size(38.dp)
                .background(Primary, CircleShape)
                .clickable { },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Connect",
                tint = Color.White,
                modifier = Modifier.size(18.dp)
            )
        }

        // Engagement controls
        SidebarActionItem(
            icon = Icons.Default.FavoriteBorder,
            countLabel = card.likeCount.toString(),
            onClick = { }
        )

        SidebarActionItem(
            icon = Icons.Default.MailOutline,
            countLabel = card.commentCount.toString(),
            onClick = { }
        )

        SidebarActionItem(
            icon = Icons.Default.BookmarkBorder,
            countLabel = card.bookmarkCount.toString(),
            onClick = { }
        )

        SidebarActionItem(
            icon = Icons.Default.Share,
            countLabel = card.shareCount.toString(),
            onClick = { }
        )
    }
}

@Composable
fun SidebarActionItem(
    icon: ImageVector,
    countLabel: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.clickable { onClick() },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(42.dp)
                .background(Color.Black.copy(alpha = 0.5f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = countLabel,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}


@Composable
fun ProfileCard(
    profile: FeedItem.ProfileRecommendation,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Secondary)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(CircleShape)
                            .background(Color(0xFF2D2D2D)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = profile.userName.take(1),
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Column {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = profile.userName,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = profile.age.toString(),
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = Primary
                            )
                        }
                        Text(
                            text = profile.location,
                            fontSize = 12.sp,
                            color = TextMuted
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Primary.copy(alpha = 0.15f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = "Match Suggestion",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = Primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = profile.bio,
                fontSize = 13.sp,
                lineHeight = 18.sp,
                color = Color.White.copy(alpha = 0.9f)
            )

            Spacer(modifier = Modifier.height(14.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                profile.tags.forEach { tag ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.White.copy(alpha = 0.06f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "#$tag",
                            fontSize = 11.sp,
                            color = TextMuted
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = { },
                    colors = ButtonDefaults.buttonColors(containerColor = Primary),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Icon(
                        imageVector = Icons.Default.PersonAdd,
                        contentDescription = "Connect",
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(text = "Connect", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.ChatBubbleOutline,
                        contentDescription = "Message",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }

                IconButton(
                    onClick = { },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color.White.copy(alpha = 0.08f), RoundedCornerShape(16.dp))
                ) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share",
                        tint = Color.White,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}


@Preview(showBackground = true, name = "Discover Feed - Premium Dark Mode")
@Composable
fun DiscoverFeedScreenPreview() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = BackgroundDarkPremium
    ) {
        DiscoverFeedScreen(
            onSearchClick = { },
            onStoryClick = { }
        )
    }
}