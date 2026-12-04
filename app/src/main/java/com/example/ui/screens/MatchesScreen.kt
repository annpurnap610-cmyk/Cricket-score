package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.ui.viewmodel.CricViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MatchesScreen(viewModel: CricViewModel, onMatchClick: (String) -> Unit) {
    val matches by viewModel.matches.collectAsState()
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("All", "Live", "Upcoming", "Recent")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cricket Matches", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
        ) {
            ScrollableTabRow(selectedTabIndex = selectedTab, edgePadding = 16.dp, containerColor = Color.Transparent) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title, fontWeight = FontWeight.SemiBold) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            val filtered = when (selectedTab) {
                1 -> matches.filter { it.matchStarted == true && it.matchEnded != true }
                2 -> matches.filter { it.matchStarted != true }
                3 -> matches.filter { it.matchEnded == true }
                else -> matches
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(if (filtered.isNotEmpty()) filtered else matches) { match ->
                    MatchCard(match = match, onClick = { onMatchClick(match.id) })
                }
            }
        }
    }
}
