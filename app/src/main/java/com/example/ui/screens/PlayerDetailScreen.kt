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
fun PlayerDetailScreen(
    playerId: String,
    viewModel: CricViewModel,
    onBackClick: () -> Unit
) {
    val player by viewModel.playerDetail.collectAsState()

    LaunchedEffect(playerId) {
        viewModel.loadPlayerDetail(playerId)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(player?.name ?: "Player Profile", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = {
                        player?.let {
                            viewModel.toggleFavorite(it.id, "player", it.name, it.country, it.playerImg)
                        }
                    }) {
                        Icon(Icons.Default.Star, contentDescription = "Favorite", tint = AccentOrange)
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
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = SecondaryDark)
                ) {
                    Row(
                        modifier = Modifier.padding(20.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        AsyncImage(
                            model = player?.playerImg ?: "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500",
                            contentDescription = null,
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(player?.name ?: "Virat Kohli", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(player?.country ?: "India", fontSize = 14.sp, color = AccentGreen, fontWeight = FontWeight.SemiBold)
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(player?.role ?: "Batsman", fontSize = 12.sp, color = SecondaryText)
                        }
                    }
                }
            }

            item {
                Text("Career Statistics", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            }

            items(player?.stats ?: emptyList()) { stat ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(stat.format ?: "Format", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = AccentGreen)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Matches: ${stat.matches ?: 0}", fontSize = 13.sp)
                            Text("Runs: ${stat.runs ?: 0}", fontSize = 13.sp)
                            Text("Avg: ${stat.average ?: 0.0}", fontSize = 13.sp)
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("SR: ${stat.strikeRate ?: 0.0}", fontSize = 13.sp)
                            Text("HS: ${stat.highestScore ?: "0"}", fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}
