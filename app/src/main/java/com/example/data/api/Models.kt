package com.example.data.api

import com.squareup.moshi.Json
import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class CricApiResponse<T>(
    @Json(name = "status") val status: String?,
    @Json(name = "data") val data: T?,
    @Json(name = "message") val message: String?,
    @Json(name = "apikey") val apikey: String?
)

@JsonClass(generateAdapter = true)
data class MatchItem(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "matchType") val matchType: String?,
    @Json(name = "status") val status: String?,
    @Json(name = "venue") val venue: String?,
    @Json(name = "date") val date: String?,
    @Json(name = "dateTimeGMT") val dateTimeGMT: String?,
    @Json(name = "teams") val teams: List<String>?,
    @Json(name = "teamInfo") val teamInfo: List<TeamInfo>?,
    @Json(name = "score") val score: List<Score>?,
    @Json(name = "matchStarted") val matchStarted: Boolean?,
    @Json(name = "matchEnded") val matchEnded: Boolean?
)

@JsonClass(generateAdapter = true)
data class TeamInfo(
    @Json(name = "name") val name: String?,
    @Json(name = "shortname") val shortname: String?,
    @Json(name = "img") val img: String?
)

@JsonClass(generateAdapter = true)
data class Score(
    @Json(name = "r") val r: Int?,
    @Json(name = "w") val w: Int?,
    @Json(name = "o") val o: Double?,
    @Json(name = "inning") val inning: String?
)

@JsonClass(generateAdapter = true)
data class SeriesItem(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "startDate") val startDate: String?,
    @Json(name = "endDate") val endDate: String?,
    @Json(name = "odi") val odi: Int?,
    @Json(name = "t20") val t20: Int?,
    @Json(name = "test") val test: Int?,
    @Json(name = "matches") val matches: Int?
)

@JsonClass(generateAdapter = true)
data class MatchInfoData(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "matchType") val matchType: String?,
    @Json(name = "status") val status: String?,
    @Json(name = "venue") val venue: String?,
    @Json(name = "date") val date: String?,
    @Json(name = "dateTimeGMT") val dateTimeGMT: String?,
    @Json(name = "teams") val teams: List<String>?,
    @Json(name = "teamInfo") val teamInfo: List<TeamInfo>?,
    @Json(name = "score") val score: List<Score>?,
    @Json(name = "tossWinner") val tossWinner: String?,
    @Json(name = "tossChoice") val tossChoice: String?,
    @Json(name = "matchStarted") val matchStarted: Boolean?,
    @Json(name = "matchEnded") val matchEnded: Boolean?
)

@JsonClass(generateAdapter = true)
data class ScorecardResponse(
    @Json(name = "matchInfo") val matchInfo: MatchInfoData?,
    @Json(name = "scorecard") val scorecard: List<InningScorecard>?
)

@JsonClass(generateAdapter = true)
data class InningScorecard(
    @Json(name = "inning") val inning: String?,
    @Json(name = "batting") val batting: List<BattingStat>?,
    @Json(name = "bowling") val bowling: List<BowlingStat>?,
    @Json(name = "extras_counts") val extrasCounts: ExtrasCounts?,
    @Json(name = "totals") val totals: Totals?
)

@JsonClass(generateAdapter = true)
data class BattingStat(
    @Json(name = "batsman") val batsman: PlayerRef?,
    @Json(name = "dismissal-text") val dismissalText: String?,
    @Json(name = "r") val runs: Int?,
    @Json(name = "b") val balls: Int?,
    @Json(name = "4s") val fours: Int?,
    @Json(name = "6s") val sixes: Int?,
    @Json(name = "sr") val strikeRate: Double?
)

@JsonClass(generateAdapter = true)
data class PlayerRef(
    @Json(name = "id") val id: String?,
    @Json(name = "name") val name: String?
)

@JsonClass(generateAdapter = true)
data class BowlingStat(
    @Json(name = "bowler") val bowler: PlayerRef?,
    @Json(name = "o") val overs: Double?,
    @Json(name = "m") val maidens: Int?,
    @Json(name = "r") val runs: Int?,
    @Json(name = "w") val wickets: Int?,
    @Json(name = "eco") val economy: Double?,
    @Json(name = "0s") val dots: Int?,
    @Json(name = "4s") val fours: Int?,
    @Json(name = "6s") val sixes: Int?,
    @Json(name = "wd") val wides: Int?,
    @Json(name = "nb") val noBalls: Int?
)

@JsonClass(generateAdapter = true)
data class ExtrasCounts(
    @Json(name = "b") val byes: Int?,
    @Json(name = "lb") val legByes: Int?,
    @Json(name = "w") val wides: Int?,
    @Json(name = "nb") val noBalls: Int?,
    @Json(name = "p") val penalty: Int?,
    @Json(name = "total") val total: Int?
)

@JsonClass(generateAdapter = true)
data class Totals(
    @Json(name = "r") val runs: Int?,
    @Json(name = "w") val wickets: Int?,
    @Json(name = "o") val overs: Double?
)

@JsonClass(generateAdapter = true)
data class PlayerItem(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "country") val country: String?,
    @Json(name = "playerImg") val playerImg: String?
)

@JsonClass(generateAdapter = true)
data class PlayerDetail(
    @Json(name = "id") val id: String,
    @Json(name = "name") val name: String,
    @Json(name = "country") val country: String?,
    @Json(name = "role") val role: String?,
    @Json(name = "battingStyle") val battingStyle: String?,
    @Json(name = "bowlingStyle") val bowlingStyle: String?,
    @Json(name = "dateOfBirth") val dateOfBirth: String?,
    @Json(name = "playerImg") val playerImg: String?,
    @Json(name = "stats") val stats: List<PlayerStat>?
)

@JsonClass(generateAdapter = true)
data class PlayerStat(
    @Json(name = "fn") val format: String?,
    @Json(name = "m") val matches: Int?,
    @Json(name = "runs") val runs: Int?,
    @Json(name = "wkts") val wickets: Int?,
    @Json(name = "avg") val average: Double?,
    @Json(name = "sr") val strikeRate: Double?,
    @Json(name = "hs") val highestScore: String?,
    @Json(name = "bbi") val bestBowling: String?
)

@JsonClass(generateAdapter = true)
data class PointsTableItem(
    @Json(name = "teamname") val teamname: String?,
    @Json(name = "shortname") val shortname: String?,
    @Json(name = "img") val img: String?,
    @Json(name = "matches") val matches: Int?,
    @Json(name = "won") val won: Int?,
    @Json(name = "lost") val lost: Int?,
    @Json(name = "tied") val tied: Int?,
    @Json(name = "nr") val nr: Int?,
    @Json(name = "pts") val pts: Int?,
    @Json(name = "nrr") val nrr: Double?
)
