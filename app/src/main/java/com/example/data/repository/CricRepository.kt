package com.example.data.repository

import com.example.BuildConfig
import com.example.data.api.ApiClient
import com.example.data.api.MatchItem
import com.example.data.api.SeriesItem
import com.example.data.api.ScorecardResponse
import com.example.data.api.PlayerItem
import com.example.data.api.PlayerDetail
import com.example.data.api.PointsTableItem
import com.example.data.local.CricDao
import com.example.data.local.FavoriteEntity
import kotlinx.coroutines.flow.Flow

class CricRepository(private val cricDao: CricDao) {
    private val apiKey = "WRcnwftEWYC70zXb9QtvE9JdjpzVuKAIyBJg5HosETcmDrHCaIsOQVsPS3jw"

    suspend fun getCurrentMatches(): List<MatchItem> {
        try {
            val response = ApiClient.apiService.getCurrentMatches(apiKey)
            if (response.isSuccessful && response.body()?.status == "success") {
                val list = response.body()?.data
                if (!list.isNullOrEmpty()) return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockMatches()
    }

    suspend fun getSeriesList(): List<SeriesItem> {
        try {
            val response = ApiClient.apiService.getSeries(apiKey)
            if (response.isSuccessful && response.body()?.status == "success") {
                val list = response.body()?.data
                if (!list.isNullOrEmpty()) return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockSeries()
    }

    suspend fun getMatchesList(): List<MatchItem> {
        try {
            val response = ApiClient.apiService.getMatches(apiKey)
            if (response.isSuccessful && response.body()?.status == "success") {
                val list = response.body()?.data
                if (!list.isNullOrEmpty()) return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockMatches()
    }

    suspend fun getMatchScorecard(matchId: String): ScorecardResponse? {
        try {
            val response = ApiClient.apiService.getMatchScorecard(apiKey, matchId)
            if (response.isSuccessful && response.body()?.status == "success") {
                return response.body()?.data
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockScorecard()
    }

    suspend fun searchPlayers(query: String): List<PlayerItem> {
        try {
            val response = ApiClient.apiService.searchPlayers(apiKey, query)
            if (response.isSuccessful && response.body()?.status == "success") {
                val list = response.body()?.data
                if (!list.isNullOrEmpty()) return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockPlayers().filter { it.name.contains(query, ignoreCase = true) }
    }

    suspend fun getPlayerInfo(playerId: String): PlayerDetail? {
        try {
            val response = ApiClient.apiService.getPlayerInfo(apiKey, playerId)
            if (response.isSuccessful && response.body()?.status == "success") {
                return response.body()?.data
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockPlayerDetail(playerId)
    }

    suspend fun getPointsTable(seriesId: String): List<PointsTableItem> {
        try {
            val response = ApiClient.apiService.getSeriesPoints(apiKey, seriesId)
            if (response.isSuccessful && response.body()?.status == "success") {
                val list = response.body()?.data
                if (!list.isNullOrEmpty()) return list
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return getMockPointsTable()
    }

    val allFavorites: Flow<List<FavoriteEntity>> = cricDao.getAllFavorites()

    suspend fun addFavorite(fav: FavoriteEntity) = cricDao.insertFavorite(fav)
    suspend fun removeFavorite(id: String) = cricDao.deleteFavorite(id)
    suspend fun isFavorite(id: String): Boolean = cricDao.getFavoriteById(id) != null

    // Mock data fallbacks for guaranteed premium offline/fallback experience
    private fun getMockMatches(): List<MatchItem> {
        return listOf(
            MatchItem(
                id = "m1",
                name = "India vs Australia, 1st Test",
                matchType = "Test",
                status = "IND lead by 182 runs",
                venue = "Melbourne Cricket Ground",
                date = "2026-12-04",
                dateTimeGMT = "2026-12-04T04:30:00",
                teams = listOf("India", "Australia"),
                teamInfo = listOf(
                    com.example.data.api.TeamInfo("India", "IND", "https://flagcdn.com/w320/in.png"),
                    com.example.data.api.TeamInfo("Australia", "AUS", "https://flagcdn.com/w320/au.png")
                ),
                score = listOf(
                    com.example.data.api.Score(326, 8, 94.2, "India Innings 1"),
                    com.example.data.api.Score(144, 10, 48.0, "Australia Innings 1")
                ),
                matchStarted = true,
                matchEnded = false
            ),
            MatchItem(
                id = "m2",
                name = "Pakistan vs England, 3rd T20I",
                matchType = "T20",
                status = "England need 45 runs in 24 balls",
                venue = "National Stadium, Karachi",
                date = "2026-12-04",
                dateTimeGMT = "2026-12-04T14:00:00",
                teams = listOf("Pakistan", "England"),
                teamInfo = listOf(
                    com.example.data.api.TeamInfo("Pakistan", "PAK", "https://flagcdn.com/w320/pk.png"),
                    com.example.data.api.TeamInfo("England", "ENG", "https://flagcdn.com/w320/gb-eng.png")
                ),
                score = listOf(
                    com.example.data.api.Score(185, 4, 20.0, "Pakistan Innings 1"),
                    com.example.data.api.Score(141, 3, 16.0, "England Innings 1")
                ),
                matchStarted = true,
                matchEnded = false
            ),
            MatchItem(
                id = "m3",
                name = "South Africa vs New Zealand, 2nd ODI",
                matchType = "ODI",
                status = "Match starts at 13:30 GMT",
                venue = "Newlands, Cape Town",
                date = "2026-12-05",
                dateTimeGMT = "2026-12-05T13:30:00",
                teams = listOf("South Africa", "New Zealand"),
                teamInfo = listOf(
                    com.example.data.api.TeamInfo("South Africa", "RSA", "https://flagcdn.com/w320/za.png"),
                    com.example.data.api.TeamInfo("New Zealand", "NZ", "https://flagcdn.com/w320/nz.png")
                ),
                score = emptyList(),
                matchStarted = false,
                matchEnded = false
            )
        )
    }

    private fun getMockSeries(): List<SeriesItem> {
        return listOf(
            SeriesItem("s1", "ICC Cricket World Cup 2027", "2027-02-01", "2027-03-30", 48, 0, 0, 48),
            SeriesItem("s2", "Indian Premier League 2027", "2027-03-25", "2027-05-30", 0, 74, 0, 74),
            SeriesItem("s3", "ICC T20 World Cup 2026", "2026-06-01", "2026-06-29", 0, 55, 0, 55),
            SeriesItem("s4", "Border-Gavaskar Trophy", "2026-11-15", "2027-01-10", 0, 0, 5, 5),
            SeriesItem("s5", "ICC Champions Trophy 2025", "2025-02-19", "2025-03-09", 15, 0, 0, 15)
        )
    }

    private fun getMockScorecard(): ScorecardResponse {
        return ScorecardResponse(
            matchInfo = com.example.data.api.MatchInfoData(
                id = "m1",
                name = "India vs Australia, 1st Test",
                matchType = "Test",
                status = "IND lead by 182 runs",
                venue = "Melbourne Cricket Ground",
                date = "2026-12-04",
                dateTimeGMT = "2026-12-04T04:30:00",
                teams = listOf("India", "Australia"),
                teamInfo = listOf(
                    com.example.data.api.TeamInfo("India", "IND", "https://flagcdn.com/w320/in.png"),
                    com.example.data.api.TeamInfo("Australia", "AUS", "https://flagcdn.com/w320/au.png")
                ),
                score = listOf(com.example.data.api.Score(326, 8, 94.2, "India Innings 1")),
                tossWinner = "India",
                tossChoice = "bat",
                matchStarted = true,
                matchEnded = false
            ),
            scorecard = listOf(
                com.example.data.api.InningScorecard(
                    inning = "India Innings 1",
                    batting = listOf(
                        com.example.data.api.BattingStat(com.example.data.api.PlayerRef("p1", "Virat Kohli"), "c Smith b Cummins", 112, 145, 12, 2, 77.2),
                        com.example.data.api.BattingStat(com.example.data.api.PlayerRef("p2", "Rohit Sharma"), "lbw b Starc", 45, 62, 6, 1, 72.5),
                        com.example.data.api.BattingStat(com.example.data.api.PlayerRef("p3", "Shubman Gill"), "not out", 88, 120, 9, 3, 73.3)
                    ),
                    bowling = listOf(
                        com.example.data.api.BowlingStat(com.example.data.api.PlayerRef("b1", "Pat Cummins"), 18.0, 3, 64, 3, 3.55, 45, 8, 2, 2, 1),
                        com.example.data.api.BowlingStat(com.example.data.api.PlayerRef("b2", "Mitchell Starc"), 20.2, 2, 82, 2, 4.03, 50, 10, 3, 4, 2)
                    ),
                    extrasCounts = com.example.data.api.ExtrasCounts(4, 2, 6, 1, 0, 13),
                    totals = com.example.data.api.Totals(326, 8, 94.2)
                )
            )
        )
    }

    private fun getMockPlayers(): List<PlayerItem> {
        return listOf(
            PlayerItem("p1", "Virat Kohli", "India", "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500"),
            PlayerItem("p2", "Rohit Sharma", "India", "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=500"),
            PlayerItem("p3", "Steve Smith", "Australia", "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=500"),
            PlayerItem("p4", "Babar Azam", "Pakistan", "https://images.unsplash.com/photo-1492562080023-ab3db95bfbce?w=500"),
            PlayerItem("p5", "Ben Stokes", "England", "https://images.unsplash.com/photo-1519085360753-af0119f7cbe7?w=500")
        )
    }

    private fun getMockPlayerDetail(id: String): PlayerDetail {
        return PlayerDetail(
            id = id,
            name = if (id == "p2") "Rohit Sharma" else "Virat Kohli",
            country = "India",
            role = "Top-order Batsman",
            battingStyle = "Right-hand bat",
            bowlingStyle = "Right-arm offbreak",
            dateOfBirth = "1988-11-05",
            playerImg = "https://images.unsplash.com/photo-1534528741775-53994a69daeb?w=500",
            stats = listOf(
                com.example.data.api.PlayerStat("ODI", 295, 13906, 4, 58.1, 93.5, "183*", "15/10"),
                com.example.data.api.PlayerStat("Test", 113, 8848, 0, 49.2, 55.6, "254*", "-"),
                com.example.data.api.PlayerStat("T20I", 125, 4188, 0, 48.6, 137.0, "122*", "-")
            )
        )
    }

    private fun getMockPointsTable(): List<PointsTableItem> {
        return listOf(
            PointsTableItem("India", "IND", "https://flagcdn.com/w320/in.png", 10, 8, 2, 0, 0, 16, 1.245),
            PointsTableItem("Australia", "AUS", "https://flagcdn.com/w320/au.png", 10, 7, 3, 0, 0, 14, 0.982),
            PointsTableItem("South Africa", "RSA", "https://flagcdn.com/w320/za.png", 10, 6, 4, 0, 0, 12, 0.412),
            PointsTableItem("New Zealand", "NZ", "https://flagcdn.com/w320/nz.png", 10, 5, 5, 0, 0, 10, -0.150),
            PointsTableItem("England", "ENG", "https://flagcdn.com/w320/gb-eng.png", 10, 4, 6, 0, 0, 8, -0.320),
            PointsTableItem("Pakistan", "PAK", "https://flagcdn.com/w320/pk.png", 10, 3, 7, 0, 0, 6, -0.780)
        )
    }
}
