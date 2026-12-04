package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.viewmodel.CricViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchDetailScreen(
    matchId: String,
    viewModel: CricViewModel,
    onBackClick: () -> Unit
) {
    val scorecardResponse by viewModel.currentScorecard.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Summary", "Scorecard", "Commentary", "Squads", "Stats", "Table")

    LaunchedEffect(matchId) {
        viewModel.loadMatchScorecard(matchId)
    }

    val matchInfo = scorecardResponse?.matchInfo
    val innings = scorecardResponse?.scorecard ?: emptyList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(matchInfo?.name ?: "Live Match Center", color = Color.White, fontSize = 16.sp) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                },
                actions = {
                    IconButton(onClick = {
                        matchInfo?.let {
                            viewModel.toggleFavorite(matchId, "match", it.name, it.status, null)
                        }
                    }) {
                        Icon(Icons.Default.Star, contentDescription = "Favorite", tint = AccentOrange)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = PrimaryDark)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(PrimaryDark)
        ) {
            // Dark Navy Scoreboard Header
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(SecondaryDark)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = matchInfo?.status ?: "Live - In Progress",
                    color = AccentGreen,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
                Spacer(modifier = Modifier.height(12.dp))

                val team1 = matchInfo?.teamInfo?.getOrNull(0)?.name ?: (matchInfo?.teams?.getOrNull(0) ?: "Team A")
                val team2 = matchInfo?.teamInfo?.getOrNull(1)?.name ?: (matchInfo?.teams?.getOrNull(1) ?: "Team B")
                val score1 = matchInfo?.score?.getOrNull(0)
                val score2 = matchInfo?.score?.getOrNull(1)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(team1, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(
                        if (score1 != null) "${score1.r}/${score1.w} (${score1.o} ov)" else "Yet to bat",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(team2, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text(
                        if (score2 != null) "${score2.r}/${score2.w} (${score2.o} ov)" else "Yet to bat",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                Divider(color = Color.White.copy(alpha = 0.2f))
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Venue: ${matchInfo?.venue ?: "Stadium"}",
                    color = SecondaryText,
                    fontSize = 12.sp
                )
            }

            // Tabs for Match Center
            ScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 0.dp,
                containerColor = PrimaryDark,
                contentColor = Color.White,
                indicator = {}
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                title,
                                color = if (selectedTab == index) AccentGreen else Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                }
            }

            // Content below scoreboard
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                when (selectedTab) {
                    0 -> SummaryTab(matchInfo)
                    1 -> ScorecardTab(innings)
                    2 -> CommentaryTab()
                    3 -> SquadsTab(matchInfo)
                    4 -> StatsTab()
                    5 -> PointsTableTab()
                }
            }
        }
    }
}

@Composable
fun SummaryTab(matchInfo: com.example.data.api.MatchInfoData?) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Match Info", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Match Type: ${matchInfo?.matchType ?: "International"}")
                    Text("Toss: ${matchInfo?.tossWinner ?: "India"} won the toss and elected to ${matchInfo?.tossChoice ?: "bat"}")
                    Text("Venue: ${matchInfo?.venue ?: "Stadium"}")
                }
            }
        }
    }
}

@Composable
fun ScorecardTab(innings: List<com.example.data.api.InningScorecard>) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        if (innings.isEmpty()) {
            item {
                Text("Scorecard details will appear once innings commence.", color = SecondaryText)
            }
        }
        innings.forEach { inning ->
            item {
                Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(inning.inning ?: "Inning", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AccentGreen)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("Batting", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        inning.batting?.forEach { batsman ->
                            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(batsman.batsman?.name ?: "Batter", fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
                                Text("R: ${batsman.runs ?: 0}", modifier = Modifier.weight(1f))
                                Text("B: ${batsman.balls ?: 0}", modifier = Modifier.weight(1f))
                                Text("4s/6s: ${batsman.fours ?: 0}/${batsman.sixes ?: 0}", modifier = Modifier.weight(1.2f))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CommentaryTab() {
    val sampleCommentary = listOf(
        "19.4 - Jasprit Bumrah to Starc, FOUR! Driven magnificently through the covers.",
        "19.3 - Jasprit Bumrah to Starc, 2 runs, clipped off the pads towards deep square leg.",
        "19.2 - Jasprit Bumrah to Cummins, OUT! Bowled him! Pace perfection from Bumrah.",
        "19.1 - Jasprit Bumrah to Cummins, dot ball, defended solidly back to the bowler.",
        "18.6 - Mohammed Siraj to Starc, SIX! Hooked over fine leg into the stands!"
    )
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(sampleCommentary) { comm ->
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(AccentGreen))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(comm, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
    }
}

@Composable
fun SquadsTab(matchInfo: com.example.data.api.MatchInfoData?) {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Playing XI - ${matchInfo?.teams?.getOrNull(0) ?: "Team 1"}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Rohit Sharma (C)\n• Virat Kohli\n• Shubman Gill\n• Rishabh Pant (WK)\n• Ravindra Jadeja\n• Jasprit Bumrah", fontSize = 13.sp, color = SecondaryText)
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Playing XI - ${matchInfo?.teams?.getOrNull(1) ?: "Team 2"}", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("• Pat Cummins (C)\n• David Warner\n• Steve Smith\n• Marnus Labuschagne\n• Travis Head\n• Mitchell Starc", fontSize = 13.sp, color = SecondaryText)
                }
            }
        }
    }
}

@Composable
fun StatsTab() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Match Statistics", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Partnership: 84 runs (Virat Kohli & Shubman Gill)")
                    Text("Extras: 13 (Wides: 6, Byes: 4)")
                    Text("Fall of Wickets: 1-42 (Rohit Sharma)")
                }
            }
        }
    }
}

@Composable
fun PointsTableTab() {
    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Tournament Standings", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("1. India - 16 Pts (NRR: +1.245)")
                    Text("2. Australia - 14 Pts (NRR: +0.982)")
                    Text("3. South Africa - 12 Pts (NRR: +0.412)")
                }
            }
        }
    }
}
