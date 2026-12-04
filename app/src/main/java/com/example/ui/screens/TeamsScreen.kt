package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.ui.viewmodel.CricViewModel
import com.example.ui.theme.*

data class TeamModel(val name: String, val code: String, val flagUrl: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamsScreen(viewModel: CricViewModel) {
    val teams = listOf(
        TeamModel("India", "IND", "https://flagcdn.com/w320/in.png"),
        TeamModel("Australia", "AUS", "https://flagcdn.com/w320/au.png"),
        TeamModel("England", "ENG", "https://flagcdn.com/w320/gb-eng.png"),
        TeamModel("Pakistan", "PAK", "https://flagcdn.com/w320/pk.png"),
        TeamModel("South Africa", "RSA", "https://flagcdn.com/w320/za.png"),
        TeamModel("New Zealand", "NZ", "https://flagcdn.com/w320/nz.png"),
        TeamModel("Sri Lanka", "SL", "https://flagcdn.com/w320/lk.png"),
        TeamModel("Bangladesh", "BAN", "https://flagcdn.com/w320/bd.png"),
        TeamModel("West Indies", "WI", "https://flagcdn.com/w320/jm.png"),
        TeamModel("Afghanistan", "AFG", "https://flagcdn.com/w320/af.png")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cricket Teams", fontWeight = FontWeight.Bold) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.background)
            )
        }
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(MaterialTheme.colorScheme.background),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(teams) { team ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        AsyncImage(
                            model = team.flagUrl,
                            contentDescription = team.name,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(team.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(team.code, fontSize = 12.sp, color = SecondaryText, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}
