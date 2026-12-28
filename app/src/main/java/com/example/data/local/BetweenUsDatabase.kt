package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SavedItemEntity::class, DiscussedItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BetweenUsDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao

    companion object {
        @Volatile
        private var instance: BetweenUsDatabase? = null

        fun getInstance(context: Context): BetweenUsDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    BetweenUsDatabase::class.java,
                    "between_us.db"
                )
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
