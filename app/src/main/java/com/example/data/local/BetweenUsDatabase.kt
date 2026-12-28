package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [SavedItemEntity::class, DiscussedItemEntity::class, CustomCardEntity::class],
    version = 2,
    exportSchema = false
)
abstract class BetweenUsDatabase : RoomDatabase() {
    abstract fun conversationDao(): ConversationDao

    companion object {
        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE saved_items ADD COLUMN folder TEXT NOT NULL DEFAULT 'tonight'")
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS custom_cards (
                        id TEXT NOT NULL PRIMARY KEY,
                        kind TEXT NOT NULL,
                        text TEXT NOT NULL,
                        followUp TEXT NOT NULL,
                        style TEXT NOT NULL,
                        audience TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        @Volatile
        private var instance: BetweenUsDatabase? = null

        fun getInstance(context: Context): BetweenUsDatabase {
            return instance ?: synchronized(this) {
                instance ?: Room.databaseBuilder(
                    context.applicationContext,
                    BetweenUsDatabase::class.java,
                    "between_us.db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .fallbackToDestructiveMigration(true)
                    .build()
                    .also { instance = it }
            }
        }
    }
}
