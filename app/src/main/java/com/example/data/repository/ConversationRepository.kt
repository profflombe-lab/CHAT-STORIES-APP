package com.example.data.repository

import com.example.data.content.ConversationLibrary
import com.example.data.local.ConversationDao
import com.example.data.local.DiscussedItemEntity
import com.example.data.local.SavedItemEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.UserPrefs
import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.data.model.DiscussedItemRecord
import com.example.data.model.ItemKind
import com.example.data.model.ResearchContextCard
import com.example.data.model.SavedItemRecord
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ConversationRepository(
    private val dao: ConversationDao,
    private val prefsRepo: UserPreferencesRepository
) {
    val userPrefs: Flow<UserPrefs> = prefsRepo.userPrefs

    val savedItems: Flow<List<SavedItemRecord>> = dao.observeSavedItems().map { list ->
        list.map {
            SavedItemRecord(
                itemId = it.itemId,
                kind = if (it.kind == ItemKind.SCENARIO.name) ItemKind.SCENARIO else ItemKind.QUESTION,
                savedAt = it.savedAt
            )
        }
    }

    val discussedItems: Flow<List<DiscussedItemRecord>> = dao.observeDiscussedItems().map { list ->
        list.map {
            DiscussedItemRecord(
                itemId = it.itemId,
                kind = if (it.kind == ItemKind.SCENARIO.name) ItemKind.SCENARIO else ItemKind.QUESTION,
                discussedAt = it.discussedAt,
                partnerAStance = it.partnerAStance,
                partnerBStance = it.partnerBStance
            )
        }
    }

    fun getCategories(includeMature: Boolean): List<ConversationCategory> =
        if (includeMature) ConversationLibrary.categories
        else ConversationLibrary.categories.filter { !it.isMature }

    fun getQuestions(includeMature: Boolean): List<ConversationQuestion> =
        if (includeMature) ConversationLibrary.allQuestions
        else ConversationLibrary.allQuestions.filter { !it.isMature }

    fun getScenarios(includeMature: Boolean): List<ConversationScenario> =
        if (includeMature) ConversationLibrary.allScenarios
        else ConversationLibrary.allScenarios.filter { !it.isMature }

    fun getResearchCards(): List<ResearchContextCard> = ConversationLibrary.researchContextCards

    fun getCategoryById(id: String): ConversationCategory? = ConversationLibrary.categoryById(id)

    fun getTopicById(id: String): ConversationTopic? = ConversationLibrary.topicById(id)

    fun getQuestionById(id: String): ConversationQuestion? = ConversationLibrary.questionById(id)

    fun getScenarioById(id: String): ConversationScenario? = ConversationLibrary.scenarioById(id)

    fun buildDeck(
        includeMature: Boolean,
        categoryId: String? = null,
        topicId: String? = null,
        style: ConversationStyle? = null
    ): List<ConversationQuestion> {
        return getQuestions(includeMature).filter { q ->
            (categoryId == null || q.categoryId == categoryId) &&
                (topicId == null || q.topicId == topicId) &&
                (style == null || q.style == style)
        }
    }

    suspend fun toggleSaved(itemId: String, kind: ItemKind, currentlySaved: Boolean) {
        if (currentlySaved) {
            dao.deleteSavedItem(itemId)
        } else {
            dao.insertSavedItem(
                SavedItemEntity(
                    itemId = itemId,
                    kind = kind.name,
                    savedAt = System.currentTimeMillis()
                )
            )
        }
    }

    suspend fun toggleDiscussed(
        itemId: String,
        kind: ItemKind,
        currentlyDiscussed: Boolean,
        existingA: String? = null,
        existingB: String? = null
    ) {
        if (currentlyDiscussed) {
            dao.deleteDiscussedItem(itemId)
        } else {
            dao.upsertDiscussedItem(
                DiscussedItemEntity(
                    itemId = itemId,
                    kind = kind.name,
                    discussedAt = System.currentTimeMillis(),
                    partnerAStance = existingA,
                    partnerBStance = existingB
                )
            )
        }
    }

    suspend fun saveScenarioStances(
        scenarioId: String,
        partnerAStance: String?,
        partnerBStance: String?
    ) {
        dao.upsertDiscussedItem(
            DiscussedItemEntity(
                itemId = scenarioId,
                kind = ItemKind.SCENARIO.name,
                discussedAt = System.currentTimeMillis(),
                partnerAStance = partnerAStance,
                partnerBStance = partnerBStance
            )
        )
    }

    suspend fun resetProgress() {
        dao.clearAllDiscussedItems()
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)

    suspend fun setIncludeMatureTopics(include: Boolean) = prefsRepo.setIncludeMatureTopics(include)

    suspend fun setPartnerNames(nameA: String, nameB: String) = prefsRepo.setPartnerNames(nameA, nameB)
}
