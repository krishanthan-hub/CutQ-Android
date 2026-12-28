package com.cutq.lk.ui.screens.explore

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.cutq.lk.data.model.SaloonData
import com.cutq.lk.ui.theme.*

@Composable
fun ExploreScreen(
    onSaloonClick: (String) -> Unit = {},
    onHomeClick: () -> Unit = {},
    onBookingsClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    var searchQuery by remember { mutableStateOf("") }
    var recentSearches by remember {
        mutableStateOf(
            listOf("Hair Cut", "Saloon Mirror", "Beard Trimming")
        )
    }

    val popularServices = listOf(
        "Hair Cut",
        "Shaving",
        "Beard Trim",
        "Massage",
        "Facial",
        "Hair Color"
    )

    val cities = listOf(
        Pair("Colombo", "2 saloons"),
        Pair("Negombo", "1 saloon"),
        Pair("Dehiwala", "1 saloon"),
        Pair("Kandy", "Coming soon")
    )

    // Filter saloons based on search query
    val searchResults = remember(searchQuery) {
        if (searchQuery.isEmpty()) emptyList()
        else SaloonData.saloons.filter { saloon ->
            saloon.name.contains(searchQuery, ignoreCase = true) ||
                    saloon.city.contains(searchQuery, ignoreCase = true) ||
                    saloon.services.any { service ->
                        service.name.contains(searchQuery, ignoreCase = true)
                    }
        }
    }

    val focusRequester = remember { FocusRequester() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(CutQBlack)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(bottom = 80.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(52.dp))

                // Title
                Text(
                    text = "Explore",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite,
                    modifier = Modifier.padding(
                        horizontal = 16.dp,
                        vertical = 8.dp
                    )
                )

                // Search bar
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = {
                        Text(
                            "Search saloons, services...",
                            color = CutQGrey,
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = CutQGold,
                            modifier = Modifier.size(20.dp)
                        )
                    },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Clear",
                                    tint = CutQGrey,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(
                        imeAction = ImeAction.Search
                    ),
                    keyboardActions = KeyboardActions(
                        onSearch = {
                            if (searchQuery.isNotEmpty() &&
                                !recentSearches.contains(searchQuery)
                            ) {
                                recentSearches = listOf(searchQuery) +
                                        recentSearches.take(4)
                            }
                        }
                    ),
                    shape = RoundedCornerShape(14.dp),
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
                        .focusRequester(focusRequester)
                )

                Spacer(modifier = Modifier.height(20.dp))
            }

            // Show results when searching
            if (searchQuery.isNotEmpty()) {
                item {
                    Text(
                        text = if (searchResults.isEmpty())
                            "No results found"
                        else "RESULTS FOR \"${searchQuery.uppercase()}\"",
                        fontSize = 11.sp,
                        color = CutQGrey,
                        letterSpacing = 0.5.sp,
                        modifier = Modifier.padding(
                            horizontal = 16.dp,
                            vertical = 4.dp
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (searchResults.isEmpty()) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text("🔍", fontSize = 40.sp)
                                Text(
                                    "No saloons found for \"$searchQuery\"",
                                    fontSize = 14.sp,
                                    color = CutQGrey
                                )
                            }
                        }
                    }
                } else {
                    items(searchResults.size) { index ->
                        val saloon = searchResults[index]
                        SearchResultCard(
                            saloonId = saloon.id,
                            saloonName = saloon.name,
                            city = saloon.city,
                            distance = saloon.distance,
                            rating = saloon.rating.toString(),
                            isOpen = saloon.isOpen,
                            matchedService = saloon.services.firstOrNull {
                                it.name.contains(searchQuery, ignoreCase = true)
                            }?.let { "${it.name} · LKR ${it.price}" }
                                ?: "From ${saloon.priceFrom}",
                            onClick = {
                                if (searchQuery.isNotEmpty() &&
                                    !recentSearches.contains(searchQuery)
                                ) {
                                    recentSearches = listOf(searchQuery) +
                                            recentSearches.take(4)
                                }
                                onSaloonClick(saloon.id)
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            } else {
                // Recent searches
                if (recentSearches.isNotEmpty()) {
                    item {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Recent Searches",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                color = CutQWhite
                            )
                            Text(
                                "Clear all",
                                fontSize = 11.sp,
                                color = CutQGold,
                                modifier = Modifier.clickable {
                                    recentSearches = emptyList()
                                }
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                    }

                    items(recentSearches.size) { index ->
                        val search = recentSearches[index]
                        Surface(
                            onClick = { searchQuery = search },
                            shape = RoundedCornerShape(10.dp),
                            color = CutQSurface,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.padding(
                                    horizontal = 12.dp,
                                    vertical = 10.dp
                                ),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Icon(
                                    Icons.Default.History,
                                    contentDescription = null,
                                    tint = CutQGrey,
                                    modifier = Modifier.size(16.dp)
                                )
                                Text(
                                    text = search,
                                    fontSize = 13.sp,
                                    color = CutQWhite,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    Icons.Default.Close,
                                    contentDescription = "Remove",
                                    tint = CutQGrey,
                                    modifier = Modifier
                                        .size(14.dp)
                                        .clickable {
                                            recentSearches = recentSearches
                                                .filter { it != search }
                                        }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }

                    item { Spacer(modifier = Modifier.height(12.dp)) }
                }

                // Popular Services
                item {
                    Text(
                        "Popular Services",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        popularServices.forEach { service ->
                            Surface(
                                onClick = {
                                    searchQuery = service
                                        .replace("✂️ ", "")
                                        .replace("🪒 ", "")
                                        .replace("🧔 ", "")
                                        .replace("💆 ", "")
                                        .replace("✨ ", "")
                                        .replace("🎨 ", "")
                                },
                                shape = RoundedCornerShape(20.dp),
                                color = CutQSurface,
                                modifier = Modifier
                                    .height(34.dp)
                                    .border(
                                        1.dp,
                                        CutQGoldDark,
                                        RoundedCornerShape(20.dp)
                                    )
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(
                                        horizontal = 14.dp
                                    )
                                ) {
                                    Text(
                                        text = service,
                                        fontSize = 12.sp,
                                        color = CutQGold
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }

                // Browse by City
                item {
                    Text(
                        "Browse by City",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = CutQWhite,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        cities.chunked(2).forEach { rowCities ->
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowCities.forEach { (city, count) ->
                                    Surface(
                                        onClick = { searchQuery = city },
                                        shape = RoundedCornerShape(12.dp),
                                        color = CutQSurface,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(12.dp),
                                            verticalAlignment =
                                                Alignment.CenterVertically,
                                            horizontalArrangement =
                                                Arrangement.spacedBy(8.dp)
                                        ) {
                                            Icon(
                                                Icons.Default.LocationOn,
                                                contentDescription = null,
                                                tint = CutQGold,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Column {
                                                Text(
                                                    text = city,
                                                    fontSize = 12.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = CutQWhite
                                                )
                                                Text(
                                                    text = count,
                                                    fontSize = 10.sp,
                                                    color = CutQGrey
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }


            }
        }

        // Bottom nav bar
        com.cutq.lk.ui.screens.home.BottomNavBar(
            modifier = Modifier.align(Alignment.BottomCenter),
            selectedTab = "explore",
            onHomeClick = onHomeClick,
            onExploreClick = { },
            onBookingsClick = onBookingsClick,
            onProfileClick = onProfileClick
        )
    }
}

@Composable
fun SearchResultCard(
    saloonId: String,
    saloonName: String,
    city: String,
    distance: String,
    rating: String,
    isOpen: Boolean,
    matchedService: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = CutQSurface,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .border(
                width = 3.dp,
                color = CutQGold,
                shape = RoundedCornerShape(
                    topStart = 12.dp,
                    bottomStart = 12.dp
                )
            )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Icon box
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        CutQSurfaceVariant,
                        RoundedCornerShape(10.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.ContentCut,
                    contentDescription = null,
                    tint = CutQGold,
                    modifier = Modifier.size(22.dp)
                )
            }

            // Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = saloonName,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQWhite
                )
                Text(
                    text = matchedService,
                    fontSize = 11.sp,
                    color = CutQGrey
                )
                Text(
                    text = "📍 $city · $distance",
                    fontSize = 10.sp,
                    color = CutQGrey
                )
            }

            // Right side
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = if (isOpen) "Open" else "Closed",
                    fontSize = 10.sp,
                    color = if (isOpen)
                        Color(0xFF4CAF50) else Color(0xFFFF4444)
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "⭐ $rating",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = CutQGold
                )
            }
        }
    }
}