package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FavoriteEntity::class], version = 1, exportSchema = false)
abstract class CricDatabase : RoomDatabase() {
    abstract fun cricDao(): CricDao

    companion object {
        @Volatile
        private var INSTANCE: CricDatabase? = null

        fun getDatabase(context: Context): CricDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CricDatabase::class.java,
                    "crichub_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
