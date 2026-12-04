package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.viewmodel.CricViewModel
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SeriesScreen(viewModel: CricViewModel) {
    val seriesList by viewModel.seriesList.collectAsState()
    val pointsTable by viewModel.pointsTable.collectAsState()
    var showPointsTable by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tournaments & Series", fontWeight = FontWeight.Bold) },
                actions = {
                    TextButton(onClick = { showPointsTable = !showPointsTable }) {
                        Text(if (showPointsTable) "Series" else "Points Table", color = AccentGreen, fontWeight = FontWeight.Bold)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            if (showPointsTable) {
                Text("Points Table - ICC Champions Trophy", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Team", fontWeight = FontWeight.Bold, modifier = Modifier.weight(2f))
                            Text("P", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.5f))
                            Text("W", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.5f))
                            Text("L", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.5f))
                            Text("Pts", fontWeight = FontWeight.Bold, modifier = Modifier.weight(0.5f))
                            Text("NRR", fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(8.dp))
                        pointsTable.forEach { team ->
                            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(team.teamname ?: "", fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(2f), maxLines = 1)
                                Text("${team.matches ?: 0}", modifier = Modifier.weight(0.5f))
                                Text("${team.won ?: 0}", modifier = Modifier.weight(0.5f))
                                Text("${team.lost ?: 0}", modifier = Modifier.weight(0.5f))
                                Text("${team.pts ?: 0}", fontWeight = FontWeight.Bold, color = AccentGreen, modifier = Modifier.weight(0.5f))
                                Text("${team.nrr ?: 0.0}", modifier = Modifier.weight(1f))
                            }
                        }
                    }
                }
            } else {
                Text("All Series & Tournaments", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Spacer(modifier = Modifier.height(12.dp))
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(seriesList) { series ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .background(PrimaryDark, RoundedCornerShape(12.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(Icons.Default.EmojiEvents, contentDescription = null, tint = AccentGreen)
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(series.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text("From ${series.startDate ?: "TBD"} to ${series.endDate ?: "TBD"}", fontSize = 12.sp, color = SecondaryText)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
