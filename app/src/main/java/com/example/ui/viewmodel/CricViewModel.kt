package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.api.MatchItem
import com.example.data.api.SeriesItem
import com.example.data.api.ScorecardResponse
import com.example.data.api.PlayerItem
import com.example.data.api.PlayerDetail
import com.example.data.api.PointsTableItem
import com.example.data.local.CricDatabase
import com.example.data.local.FavoriteEntity
import com.example.data.repository.CricRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CricViewModel(application: Application) : AndroidViewModel(application) {
    private val _matches = MutableStateFlow<List<MatchItem>>(emptyList())
    val matches: StateFlow<List<MatchItem>> = _matches.asStateFlow()

    private val _seriesList = MutableStateFlow<List<SeriesItem>>(emptyList())
    val seriesList: StateFlow<List<SeriesItem>> = _seriesList.asStateFlow()

    private val _currentScorecard = MutableStateFlow<ScorecardResponse?>(null)
    val currentScorecard: StateFlow<ScorecardResponse?> = _currentScorecard.asStateFlow()

    private val _searchResults = MutableStateFlow<List<PlayerItem>>(emptyList())
    val searchResults: StateFlow<List<PlayerItem>> = _searchResults.asStateFlow()

    private val _playerDetail = MutableStateFlow<PlayerDetail?>(null)
    val playerDetail: StateFlow<PlayerDetail?> = _playerDetail.asStateFlow()

    private val _pointsTable = MutableStateFlow<List<PointsTableItem>>(emptyList())
    val pointsTable: StateFlow<List<PointsTableItem>> = _pointsTable.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val repository = CricRepository(CricDatabase.getDatabase(application).cricDao())

    val favorites: StateFlow<List<FavoriteEntity>> = repository.allFavorites
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        loadHomeData()
    }

    fun loadHomeData() {
        viewModelScope.launch {
            _isLoading.value = true
            _matches.value = repository.getCurrentMatches()
            _seriesList.value = repository.getSeriesList()
            _pointsTable.value = repository.getPointsTable("s1")
            _isLoading.value = false
        }
    }

    fun loadMatchScorecard(matchId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _currentScorecard.value = repository.getMatchScorecard(matchId)
            _isLoading.value = false
        }
    }

    fun searchPlayers(query: String) {
        if (query.isBlank()) {
            _searchResults.value = emptyList()
            return
        }
        viewModelScope.launch {
            _searchResults.value = repository.searchPlayers(query)
        }
    }

    fun loadPlayerDetail(playerId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _playerDetail.value = repository.getPlayerInfo(playerId)
            _isLoading.value = false
        }
    }

    fun toggleFavorite(id: String, type: String, title: String, subtitle: String?, imageUrl: String?) {
        viewModelScope.launch {
            if (repository.isFavorite(id)) {
                repository.removeFavorite(id)
            } else {
                repository.addFavorite(FavoriteEntity(id, type, title, subtitle, imageUrl))
            }
        }
    }
}
