package com.example.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface CricketApiService {

    @GET("currentMatches")
    suspend fun getCurrentMatches(
        @Query("apikey") apiKey: String,
        @Query("offset") offset: Int = 0
    ): Response<CricApiResponse<List<MatchItem>>>

    @GET("series")
    suspend fun getSeries(
        @Query("apikey") apiKey: String,
        @Query("offset") offset: Int = 0
    ): Response<CricApiResponse<List<SeriesItem>>>

    @GET("matches")
    suspend fun getMatches(
        @Query("apikey") apiKey: String,
        @Query("offset") offset: Int = 0
    ): Response<CricApiResponse<List<MatchItem>>>

    @GET("match_info")
    suspend fun getMatchInfo(
        @Query("apikey") apiKey: String,
        @Query("id") matchId: String
    ): Response<CricApiResponse<MatchInfoData>>

    @GET("match_scorecard")
    suspend fun getMatchScorecard(
        @Query("apikey") apiKey: String,
        @Query("id") matchId: String
    ): Response<CricApiResponse<ScorecardResponse>>

    @GET("players")
    suspend fun searchPlayers(
        @Query("apikey") apiKey: String,
        @Query("search") query: String,
        @Query("offset") offset: Int = 0
    ): Response<CricApiResponse<List<PlayerItem>>>

    @GET("players_info")
    suspend fun getPlayerInfo(
        @Query("apikey") apiKey: String,
        @Query("id") playerId: String
    ): Response<CricApiResponse<PlayerDetail>>

    @GET("series_points")
    suspend fun getSeriesPoints(
        @Query("apikey") apiKey: String,
        @Query("id") seriesId: String
    ): Response<CricApiResponse<List<PointsTableItem>>>
}
