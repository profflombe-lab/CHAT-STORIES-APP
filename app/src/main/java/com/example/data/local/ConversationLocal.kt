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
    val savedAt: Long,
    val folder: String = "tonight"
)

@Entity(tableName = "discussed_items")
data class DiscussedItemEntity(
    @PrimaryKey val itemId: String,
    val kind: String,
    val discussedAt: Long,
    val partnerAStance: String? = null,
    val partnerBStance: String? = null
)

@Entity(tableName = "custom_cards")
data class CustomCardEntity(
    @PrimaryKey val id: String,
    val kind: String,
    val text: String,
    val followUp: String,
    val style: String,
    val audience: String,
    val createdAt: Long
)

@Dao
interface ConversationDao {
    @Query("SELECT * FROM saved_items ORDER BY savedAt DESC")
    fun observeSavedItems(): Flow<List<SavedItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSavedItem(item: SavedItemEntity)

    @Query("UPDATE saved_items SET folder = :folder WHERE itemId = :itemId")
    suspend fun updateSavedFolder(itemId: String, folder: String)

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

    @Query("SELECT * FROM custom_cards ORDER BY createdAt DESC")
    fun observeCustomCards(): Flow<List<CustomCardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCustomCard(card: CustomCardEntity)

    @Query("DELETE FROM custom_cards WHERE id = :id")
    suspend fun deleteCustomCard(id: String)

    @Query("DELETE FROM saved_items")
    suspend fun clearAllSavedItems()

    @Query("DELETE FROM custom_cards")
    suspend fun clearAllCustomCards()
}
