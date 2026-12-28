package com.cutq.lk.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.ui.theme.*

@Composable
fun ProfileScreen(
    userName: String = "Krishanthan",
    userPhone: String = "+94 77 000 0001",
    userCity: String = "Negombo",
    totalBookings: Int = 3,
    completedBookings: Int = 2,
    pendingBookings: Int = 1,
    memberSince: String = "July 2026",
    onHomeClick: () -> Unit = {},
    onExploreClick: () -> Unit = {},
    onEditProfileClick: () -> Unit = {},
    onBookingsClick: () -> Unit = {},
    onFavouritesClick: () -> Unit = {},
    onHelpClick: () -> Unit = {},
    onAboutClick: () -> Unit = {},
    onSignOutClick: () -> Unit = {}
) {
    var notificationsEnabled by remember { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // ── GOLD GRADIENT HEADER ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                Color(0xFF1A1A1A),
                                Color(0xFF2a2210),
                                Color(0xFF1A1A1A)
                            )
                        )
                    )
            ) {
                // Scissors watermark
                Box(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(top = 8.dp, end = 8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.ContentCut,
                        contentDescription = null,
                        tint = CutQGold.copy(alpha = 0.06f),
                        modifier = Modifier.size(120.dp)
                    )
                }

                Column(
                    modifier = Modifier.padding(
                        start = 20.dp,
                        end = 20.dp,
                        top = 52.dp,
                        bottom = 0.dp
                    )
                ) {
                    // Name + avatar row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column {
                            Text(
                                text = "CUSTOMER",
                                fontSize = 10.sp,
                                color = CutQGrey,
                                letterSpacing = 1.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = userName,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQWhite
                            )
                            Text(
                                text = userPhone,
                                fontSize = 12.sp,
                                color = CutQGrey
                            )
                            Text(
                                text = "$userCity, Sri Lanka 🇱🇰",
                                fontSize = 12.sp,
                                color = CutQGrey
                            )
                        }

                        // Avatar with edit button
                        Box {
                            Box(
                                modifier = Modifier
                                    .size(68.dp)
                                    .clip(CircleShape)
                                    .background(CutQSurfaceVariant)
                                    .border(2.5.dp, CutQGold, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = CutQGold,
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            // Edit dot — clickable
                            Box(
                                modifier = Modifier
                                    .size(22.dp)
                                    .clip(CircleShape)
                                    .background(CutQGold)
                                    .border(2.dp, CutQBlack, CircleShape)
                                    .align(Alignment.BottomEnd)
                                    .clickable { onEditProfileClick() },
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Edit,
                                    contentDescription = "Edit",
                                    tint = CutQBlack,
                                    modifier = Modifier.size(12.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Gold member card
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        CutQGold,
                                        CutQGoldDark
                                    )
                                ),
                                RoundedCornerShape(
                                    topStart = 14.dp,
                                    topEnd = 14.dp
                                )
                            )
                            .padding(horizontal = 16.dp, vertical = 14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "MEMBER SINCE",
                                    fontSize = 9.sp,
                                    color = CutQBlack.copy(alpha = 0.6f),
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = memberSince,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQBlack
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "TOTAL VISITS",
                                    fontSize = 9.sp,
                                    color = CutQBlack.copy(alpha = 0.6f),
                                    letterSpacing = 1.sp
                                )
                                Text(
                                    text = "$totalBookings visits",
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = CutQBlack
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(CircleShape)
                                    .background(CutQBlack.copy(alpha = 0.15f)),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.ContentCut,
                                    contentDescription = null,
                                    tint = CutQBlack,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // ── STATS STRIP ──
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(CutQSurface)
            ) {
                StatItem(
                    value = totalBookings.toString(),
                    label = "Total",
                    color = CutQGold,
                    modifier = Modifier.weight(1f),
                    showDivider = true
                )
                StatItem(
                    value = completedBookings.toString(),
                    label = "Done",
                    color = Color(0xFF4CAF50),
                    modifier = Modifier.weight(1f),
                    showDivider = true
                )
                StatItem(
                    value = pendingBookings.toString(),
                    label = "Pending",
                    color = CutQGold,
                    modifier = Modifier.weight(1f),
                    showDivider = false
                )
            }

            // ── MENU ITEMS ──
            Column(
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                // ACCOUNT section
                SectionLabel("ACCOUNT")

                ProfileMenuItem(
                    icon = Icons.Default.DateRange,
                    title = "My Bookings",
                    subtitle = "View appointments",
                    badge = "3 NEW",
                    onClick = onBookingsClick
                )

                ProfileMenuItem(
                    icon = Icons.Default.Favorite,
                    title = "Favourite Saloons",
                    subtitle = "2 saved",
                    onClick = onFavouritesClick
                )

                Spacer(modifier = Modifier.height(4.dp))

                // SETTINGS section
                SectionLabel("SETTINGS")

                // Notifications with toggle
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = CutQSurface,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(
                                    CutQGold.copy(alpha = 0.1f),
                                    RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Notifications,
                                contentDescription = null,
                                tint = CutQGold,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Notifications",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = CutQWhite
                            )
                            Text(
                                "Alerts & reminders",
                                fontSize = 11.sp,
                                color = CutQGrey
                            )
                        }
                        Switch(
                            checked = notificationsEnabled,
                            onCheckedChange = { notificationsEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = CutQBlack,
                                checkedTrackColor = CutQGold,
                                uncheckedThumbColor = CutQGrey,
                                uncheckedTrackColor = CutQSurfaceVariant
                            )
                        )
                    }
                }

                ProfileMenuItem(
                    icon = Icons.Default.HeadsetMic,
                    title = "Help & Support",
                    subtitle = "We're here to help",
                    onClick = onHelpClick
                )

                ProfileMenuItem(
                    icon = Icons.Default.Info,
                    title = "About CutQ",
                    subtitle = "Version 1.0.0",
                    onClick = onAboutClick
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Sign Out
                Surface(
                    onClick = onSignOutClick,
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF1a0a0a),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(
                            1.dp,
                            Color(0xFF2a1010),
                            RoundedCornerShape(12.dp)
                        )
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(
                                    Color(0xFFFF4444).copy(alpha = 0.1f),
                                    RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Logout,
                                contentDescription = null,
                                tint = Color(0xFFFF4444),
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                "Sign Out",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Medium,
                                color = Color(0xFFFF4444)
                            )
                            Text(
                                "See you soon!",
                                fontSize = 11.sp,
                                color = CutQGrey
                            )
                        }
                    }
                }
            }
        }

        // ── BOTTOM NAV BAR ──
        com.cutq.lk.ui.screens.home.BottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            selectedTab = "profile",
            onHomeClick = onHomeClick,
            onExploreClick = onExploreClick,
            onBookingsClick = onBookingsClick,
            onProfileClick = { }
        )
    }
}

// Section label
@Composable
fun SectionLabel(text: String) {
    Text(
        text = text,
        fontSize = 10.sp,
        color = CutQGrey,
        letterSpacing = 1.sp,
        modifier = Modifier.padding(
            start = 4.dp,
            bottom = 4.dp
        )
    )
}

// Stats item
@Composable
fun StatItem(
    value: String,
    label: String,
    color: Color,
    modifier: Modifier = Modifier,
    showDivider: Boolean = false
) {
    Row(modifier = modifier) {
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = color
            )
            Text(
                text = label,
                fontSize = 10.sp,
                color = CutQGrey
            )
        }
        if (showDivider) {
            Box(
                modifier = Modifier
                    .width(1.dp)
                    .height(40.dp)
                    .background(CutQSurfaceVariant)
                    .align(Alignment.CenterVertically)
            )
        }
    }
}

// Menu item
@Composable
fun ProfileMenuItem(
    icon: ImageVector,
    title: String,
    subtitle: String,
    badge: String? = null,
    onClick: () -> Unit = {}
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(
                        CutQGold.copy(alpha = 0.1f),
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CutQGold,
                    modifier = Modifier.size(18.dp)
                )
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium,
                    color = CutQWhite
                )
                Text(
                    text = subtitle,
                    fontSize = 11.sp,
                    color = CutQGrey
                )
            }
            if (badge != null) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = CutQSurfaceVariant
                ) {
                    Text(
                        text = badge,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQGold,
                        modifier = Modifier.padding(
                            horizontal = 8.dp, vertical = 3.dp
                        )
                    )
                }
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = CutQGrey,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}