package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.testTag
import coil.compose.AsyncImage
import com.example.data.api.MatchItem
import com.example.data.api.SeriesItem
import com.example.ui.viewmodel.CricViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: CricViewModel,
    onMatchClick: (String) -> Unit,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit,
    onSeriesClick: () -> Unit
) {
    val matches by viewModel.matches.collectAsState()
    val seriesList by viewModel.seriesList.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Live", "Upcoming", "Recent", "All")

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .background(AccentGreen),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.SportsCricket, contentDescription = null, tint = Color.White)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("CricHub", fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    }
                },
                actions = {
                    IconButton(onClick = onSearchClick, modifier = Modifier.testTag("search_button")) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                    IconButton(onClick = onNotificationClick, modifier = Modifier.testTag("notification_button")) {
                        Icon(Icons.Default.Notifications, contentDescription = "Notifications")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tournament Carousel
            item {
                Text("Featured Tournaments", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onBackground)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    val defaultSeries = if (seriesList.isNotEmpty()) seriesList else listOf(
                        SeriesItem("s1", "ICC Champions Trophy", "2025", "2025", 15, 0, 0, 15),
                        SeriesItem("s2", "Indian Premier League", "2027", "2027", 0, 74, 0, 74),
                        SeriesItem("s3", "T20 World Cup", "2026", "2026", 0, 55, 0, 55),
                        SeriesItem("s4", "Border-Gavaskar", "2026", "2027", 0, 0, 5, 5)
                    )
                    items(defaultSeries) { series ->
                        Card(
                            modifier = Modifier
                                .width(160.dp)
                                .clickable { onSeriesClick() },
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = SecondaryDark)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = AccentGreen)
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(series.name, fontWeight = FontWeight.Bold, color = Color.White, fontSize = 14.sp, maxLines = 2)
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(series.startDate ?: "Ongoing", color = SecondaryText, fontSize = 11.sp)
                            }
                        }
                    }
                }
            }

            // Categories Tabs
            item {
                ScrollableTabRow(
                    selectedTabIndex = selectedTab,
                    edgePadding = 0.dp,
                    containerColor = Color.Transparent,
                    indicator = {}
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = selectedTab == index,
                            onClick = { selectedTab = index },
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .background(if (selectedTab == index) PrimaryDark else CardBackground)
                        ) {
                            Text(
                                title,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                                color = if (selectedTab == index) Color.White else PrimaryText,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Live Match Cards Section
            item {
                Text("Live & Featured Matches", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.onBackground)
            }

            val filteredMatches = when (selectedTab) {
                0 -> matches.filter { it.matchStarted == true && it.matchEnded != true }
                1 -> matches.filter { it.matchStarted != true }
                2 -> matches.filter { it.matchEnded == true }
                else -> matches
            }

            val displayMatches = if (filteredMatches.isNotEmpty()) filteredMatches else matches

            items(displayMatches) { match ->
                MatchCard(match = match, onClick = { onMatchClick(match.id) })
            }
        }
    }
}

@Composable
fun MatchCard(match: MatchItem, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(if (match.matchStarted == true) AccentGreen else AccentOrange)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = match.matchType ?: "T20 / ODI",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = SecondaryText
                    )
                }
                Text(
                    text = match.status ?: "Scheduled",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (match.matchStarted == true) AccentGreen else SecondaryText
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Teams & Scores
            val team1 = match.teamInfo?.getOrNull(0)?.name ?: (match.teams?.getOrNull(0) ?: "Team A")
            val team2 = match.teamInfo?.getOrNull(1)?.name ?: (match.teams?.getOrNull(1) ?: "Team B")
            val t1Img = match.teamInfo?.getOrNull(0)?.img
            val t2Img = match.teamInfo?.getOrNull(1)?.img
            val score1 = match.score?.getOrNull(0)
            val score2 = match.score?.getOrNull(1)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    if (t1Img != null) {
                        AsyncImage(model = t1Img, contentDescription = null, modifier = Modifier.size(28.dp).clip(CircleShape))
                    } else {
                        Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(PrimaryDark))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = team1, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1)
                }
                Text(
                    text = if (score1 != null) "${score1.r}/${score1.w} (${score1.o})" else "- / -",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                    if (t2Img != null) {
                        AsyncImage(model = t2Img, contentDescription = null, modifier = Modifier.size(28.dp).clip(CircleShape))
                    } else {
                        Box(modifier = Modifier.size(28.dp).clip(CircleShape).background(PrimaryDark))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = team2, fontWeight = FontWeight.Bold, fontSize = 15.sp, maxLines = 1)
                }
                Text(
                    text = if (score2 != null) "${score2.r}/${score2.w} (${score2.o})" else "- / -",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            Divider(color = Color.LightGray.copy(alpha = 0.3f))
            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = match.venue ?: "International Stadium", fontSize = 12.sp, color = SecondaryText, maxLines = 1, modifier = Modifier.weight(1f))
                Text(text = match.date ?: "", fontSize = 12.sp, color = AccentGreen, fontWeight = FontWeight.SemiBold)
            }
        }
    }
}
