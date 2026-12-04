package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorites")
data class FavoriteEntity(
    @PrimaryKey val id: String,
    val type: String, // "match", "player", "series", "team"
    val title: String,
    val subtitle: String?,
    val imageUrl: String?
)
