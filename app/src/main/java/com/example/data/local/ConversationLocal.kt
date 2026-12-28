package com.example.data.local

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "saved_items")
data class SavedItemEntity(
    @PrimaryKey val itemId: String,
    val kind: String,
    val savedAt: Long
)

@Entity(tableName = "discussed_items")
data class DiscussedItemEntity(
    @PrimaryKey val itemId: String,
    val kind: String,
    val discussedAt: Long,
    val partnerAStance: String? = null,
    val partnerBStance: String? = null
)

@Dao
interface ConversationDao {
    @Query("SELECT * FROM saved_items ORDER BY savedAt DESC")
    fun observeSavedItems(): Flow<List<SavedItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavedItem(item: SavedItemEntity)

    @Query("DELETE FROM saved_items WHERE itemId = :itemId")
    suspend fun deleteSavedItem(itemId: String)

    @Query("SELECT * FROM discussed_items ORDER BY discussedAt DESC")
    fun observeDiscussedItems(): Flow<List<DiscussedItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDiscussedItem(item: DiscussedItemEntity)

    @Query("DELETE FROM discussed_items WHERE itemId = :itemId")
    suspend fun deleteDiscussedItem(itemId: String)

    @Query("DELETE FROM discussed_items")
    suspend fun clearAllDiscussedItems()
}
