package com.projects.recipeapp.data.source.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [MealDB::class], version = 1)
abstract class RoomModule : RoomDatabase() {

    abstract fun dao(): DataDao

    companion object {

        @Volatile
        private var INSTANCE: RoomModule? = null

        fun getDatabase(context: Context): RoomModule {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    RoomModule::class.java,
                    "details_to_favourite__database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}