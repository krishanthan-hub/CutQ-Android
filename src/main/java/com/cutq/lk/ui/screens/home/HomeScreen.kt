package com.cutq.lk.ui.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.R
import com.cutq.lk.data.model.SaloonData
import com.cutq.lk.ui.theme.*

@Composable
fun HomeScreen(
    userName: String = "Krishanthan",
    onSaloonClick: (String) -> Unit = {},
    onSeeAllFeatured: () -> Unit = {},
    onSeeAllNearby: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    onBookingsClick: () -> Unit = {},
    onExploreClick: () -> Unit = {}
) {
    val categories = listOf("All", "Near Me", "Top Rated", "Open Now")
    var selectedCategory by remember { mutableStateOf("All") }
    var searchQuery by remember { mutableStateOf("") }
    var isClaimed by remember { mutableStateOf(false) }

    val filteredSaloons = remember(searchQuery, selectedCategory) {
        SaloonData.saloons.filter { saloon ->
            val matchesSearch = searchQuery.isEmpty() ||
                    saloon.name.contains(searchQuery, ignoreCase = true) ||
                    saloon.city.contains(searchQuery, ignoreCase = true)
            val matchesCategory = when (selectedCategory) {
                "Near Me" -> saloon.distance.replace(" km", "")
                    .toDoubleOrNull()?.let { it <= 2.0 } ?: false
                "Top Rated" -> saloon.rating >= 4.5
                "Open Now" -> saloon.isOpen
                else -> true
            }
            matchesSearch && matchesCategory
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
        ) {
            Spacer(modifier = Modifier.height(36.dp))

            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Good morning,",
                        fontSize = 11.sp,
                        color = CutQGrey
                    )
                    Text(
                        text = "$userName ✂️",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                }

                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(CutQSurface),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Person,
                        contentDescription = "Profile",
                        tint = CutQGold,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Search Bar
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = {
                    Text(
                        "Search saloons, barbers...",
                        color = CutQGrey,
                        fontSize = 12.sp
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = CutQGrey,
                        modifier = Modifier.size(16.dp)
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = CutQGold,
                    unfocusedBorderColor = CutQGoldDark,
                    focusedTextColor = CutQWhite,
                    unfocusedTextColor = CutQWhite,
                    cursorColor = CutQGold,
                    focusedContainerColor = CutQSurface,
                    unfocusedContainerColor = CutQSurface
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .height(46.dp)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Category Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { category ->
                    val isSelected = selectedCategory == category
                    Surface(
                        onClick = { selectedCategory = category },
                        shape = RoundedCornerShape(20.dp),
                        color = if (isSelected) CutQGold else CutQSurface,
                        modifier = Modifier.height(30.dp)
                    ) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier.padding(horizontal = 14.dp)
                        ) {
                            Text(
                                text = category,
                                fontSize = 11.sp,
                                fontWeight = if (isSelected)
                                    FontWeight.Bold else FontWeight.Normal,
                                color = if (isSelected) CutQBlack else CutQGrey
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ── PROMOTION BANNER ──
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = CutQSurface,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min)
                ) {
                    // Left accent line
                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .fillMaxHeight()
                            .background(
                                if (isClaimed) CutQGrey
                                else Color(0xFF4CAF50),
                                RoundedCornerShape(
                                    topStart = 12.dp,
                                    bottomStart = 12.dp
                                )
                            )
                    )

                    // Content
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(
                                horizontal = 14.dp,
                                vertical = 12.dp
                            ),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (isClaimed)
                                    "OFFER CLAIMED" else "LIMITED OFFER",
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isClaimed)
                                    CutQGrey else Color(0xFF4CAF50),
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Free booking for first 50 customers",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isClaimed)
                                    CutQGrey else CutQWhite
                            )
                            Text(
                                text = if (isClaimed)
                                    "Your free booking is reserved"
                                else "Valid until slots are filled",
                                fontSize = 10.sp,
                                color = CutQGrey
                            )
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Claim button
                        Surface(
                            onClick = { if (!isClaimed) isClaimed = true },
                            shape = RoundedCornerShape(8.dp),
                            color = if (isClaimed)
                                CutQSurfaceVariant
                            else Color(0xFF4CAF50)
                        ) {
                            Row(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 8.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                if (isClaimed) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = CutQGrey,
                                        modifier = Modifier.size(12.dp)
                                    )
                                }
                                Text(
                                    text = if (isClaimed) "Claimed" else "Claim",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isClaimed)
                                        CutQGrey else CutQBlack
                                )
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Featured Section Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Featured saloons",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
                TextButton(
                    onClick = onSeeAllFeatured,
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Text("See all", color = CutQGold, fontSize = 11.sp)
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            // Featured Cards
            if (filteredSaloons.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "No saloons found",
                        color = CutQGrey,
                        fontSize = 14.sp
                    )
                }
            } else {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    filteredSaloons.forEach { saloon ->
                        FeaturedSaloonCard(
                            saloonId = saloon.id,
                            name = saloon.name,
                            location = "${saloon.address} · ${saloon.distance}",
                            rating = saloon.rating.toString(),
                            price = "From ${saloon.priceFrom}",
                            isOpen = saloon.isOpen,
                            onClick = { onSaloonClick(saloon.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }

        // Bottom Navigation Bar
        BottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            selectedTab = "home",
            onHomeClick = { },
            onExploreClick = onExploreClick,
            onBookingsClick = onBookingsClick,
            onProfileClick = onProfileClick
        )
    }
}

@Composable
fun FeaturedSaloonCard(
    saloonId: String,
    name: String,
    location: String,
    rating: String,
    price: String,
    isOpen: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = CutQSurface),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(CutQBlack),
                contentAlignment = Alignment.Center
            ) {
                androidx.compose.foundation.Image(
                    painter = androidx.compose.ui.res.painterResource(
                        id = when (saloonId) {
                            "saloon_mirror" -> R.drawable.saloon_mirror_banner
                            "paul_saloon" -> R.drawable.paul_saloon_banner
                            else -> R.drawable.cutq_logo
                        }
                    ),
                    contentDescription = name,
                    contentScale = when (saloonId) {
                        "saloon_mirror" ->
                            androidx.compose.ui.layout.ContentScale.FillWidth
                        else ->
                            androidx.compose.ui.layout.ContentScale.Fit
                    },
                    modifier = Modifier.fillMaxSize()
                )

                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.15f))
                )

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = CutQGold,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(8.dp)
                ) {
                    Text(
                        text = "⭐ $rating",
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack,
                        modifier = Modifier.padding(
                            horizontal = 6.dp, vertical = 3.dp
                        )
                    )
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = name,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = null,
                            tint = CutQGrey,
                            modifier = Modifier.size(11.dp)
                        )
                        Spacer(modifier = Modifier.width(2.dp))
                        Text(
                            text = location,
                            fontSize = 10.sp,
                            color = CutQGrey
                        )
                    }
                    Text(
                        text = price,
                        fontSize = 12.sp,
                        color = CutQGold,
                        fontWeight = FontWeight.Medium
                    )
                }

                Button(
                    onClick = onClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CutQGold
                    ),
                    contentPadding = PaddingValues(
                        horizontal = 12.dp, vertical = 4.dp
                    ),
                    modifier = Modifier.height(32.dp)
                ) {
                    Text(
                        text = "Book Now",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQBlack
                    )
                }
            }
        }
    }
}

// Bottom Navigation Bar
@Composable
fun BottomNavBar(
    modifier: Modifier = Modifier,
    onHomeClick: () -> Unit = {},
    onExploreClick: () -> Unit = {},
    onBookingsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {},
    selectedTab: String = "home"
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(40.dp),
            color = CutQSurface,
            shadowElevation = 12.dp,
            border = BorderStroke(1.dp, CutQSurfaceVariant)
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 12.dp, vertical = 8.dp
                ),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    icon = Icons.Default.Home,
                    label = "Home",
                    isSelected = selectedTab == "home",
                    onClick = onHomeClick
                )
                BottomNavItem(
                    icon = Icons.Default.Search,
                    label = "Explore",
                    isSelected = selectedTab == "explore",
                    onClick = onExploreClick
                )
                BottomNavItem(
                    icon = Icons.Default.DateRange,
                    label = "Bookings",
                    isSelected = selectedTab == "bookings",
                    onClick = onBookingsClick
                )
                BottomNavItem(
                    icon = Icons.Default.Person,
                    label = "Profile",
                    isSelected = selectedTab == "profile",
                    onClick = onProfileClick
                )
            }
        }
    }
}

@Composable
fun BottomNavItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit = {}
) {
    if (isSelected) {
        Surface(
            onClick = onClick,
            shape = RoundedCornerShape(30.dp),
            color = CutQGold
        ) {
            Row(
                modifier = Modifier.padding(
                    horizontal = 16.dp, vertical = 10.dp
                ),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = CutQBlack,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = label,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQBlack
                )
            }
        }
    } else {
        Box(
            modifier = Modifier
                .padding(horizontal = 20.dp, vertical = 10.dp)
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = CutQGrey,
                modifier = Modifier.size(20.dp)
            )
        }
    }
}