package com.example.data.repository

import com.example.data.content.ConversationLibrary
import com.example.data.local.ConversationDao
import com.example.data.local.CustomCardEntity
import com.example.data.local.DiscussedItemEntity
import com.example.data.local.SavedItemEntity
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.UserPrefs
import com.example.data.model.ContentTypeFilter
import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.data.model.CustomCardRecord
import com.example.data.model.DiscussedItemRecord
import com.example.data.model.ItemKind
import com.example.data.model.ResearchContextCard
import com.example.data.model.SavedFolder
import com.example.data.model.SavedItemRecord
import com.example.data.model.TalkAudience
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

sealed class DeckCard {
    abstract val id: String
    abstract val style: ConversationStyle
    abstract val categoryId: String
    abstract val followUp: String
    abstract val kind: ItemKind
    abstract val isCustom: Boolean

    data class QuestionCard(val question: ConversationQuestion) : DeckCard() {
        override val id: String get() = question.id
        override val style: ConversationStyle get() = question.style
        override val categoryId: String get() = question.categoryId
        override val followUp: String get() = question.followUp
        override val kind: ItemKind get() = ItemKind.QUESTION
        override val isCustom: Boolean get() = question.isCustom
    }

    data class ScenarioCard(
        val scenario: ConversationScenario,
        override val style: ConversationStyle = ConversationStyle.SERIOUS
    ) : DeckCard() {
        override val id: String get() = scenario.id
        override val categoryId: String get() = scenario.categoryId
        override val followUp: String get() = scenario.questions.firstOrNull().orEmpty()
        override val kind: ItemKind get() = ItemKind.SCENARIO
        override val isCustom: Boolean get() = scenario.isCustom
    }
}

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
                savedAt = it.savedAt,
                folder = it.folder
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

    val customCards: Flow<List<CustomCardRecord>> = dao.observeCustomCards().map { list ->
        list.map {
            CustomCardRecord(
                id = it.id,
                kind = if (it.kind == ItemKind.SCENARIO.name) ItemKind.SCENARIO else ItemKind.QUESTION,
                text = it.text,
                followUp = it.followUp,
                style = runCatching { ConversationStyle.valueOf(it.style) }.getOrDefault(ConversationStyle.DIRECT),
                audience = TalkAudience.entries.find { a -> a.id == it.audience } ?: TalkAudience.GENERAL,
                createdAt = it.createdAt
            )
        }
    }

    fun getCategories(includeMature: Boolean): List<ConversationCategory> =
        if (includeMature) ConversationLibrary.categories
        else ConversationLibrary.categories.filter { !it.isMature }

    fun getQuestions(includeMature: Boolean, custom: List<CustomCardRecord> = emptyList()): List<ConversationQuestion> {
        val base = if (includeMature) ConversationLibrary.allQuestions
        else ConversationLibrary.allQuestions.filter { !it.isMature }
        val customQuestions = custom.filter { it.kind == ItemKind.QUESTION }.map {
            ConversationQuestion(
                id = it.id,
                topicId = "custom",
                categoryId = "custom",
                text = it.text,
                style = it.style,
                insight = "Your own conversation card — talk honestly and listen without rushing.",
                followUp = it.followUp.ifBlank { "Why did this question come to mind for you?" },
                audiences = setOf(it.audience),
                isCustom = true
            )
        }
        return customQuestions + base
    }

    fun getScenarios(includeMature: Boolean, custom: List<CustomCardRecord> = emptyList()): List<ConversationScenario> {
        val base = if (includeMature) ConversationLibrary.allScenarios
        else ConversationLibrary.allScenarios.filter { !it.isMature }
        val customScenarios = custom.filter { it.kind == ItemKind.SCENARIO }.map {
            ConversationScenario(
                id = it.id,
                topicId = "custom",
                categoryId = "custom",
                title = "Your Custom Scenario",
                story = it.text,
                questions = listOf(
                    it.followUp.ifBlank { "What would you honestly do in this situation?" },
                    "Would your answer change depending on who was involved?"
                ),
                perspectives = listOf("Both people may see different priorities here."),
                stanceOptionA = "Take the direct route",
                stanceOptionB = "Handle gently first",
                audiences = setOf(it.audience),
                isCustom = true
            )
        }
        return customScenarios + base
    }

    fun getResearchCards(): List<ResearchContextCard> = ConversationLibrary.researchContextCards

    fun getCategoryById(id: String): ConversationCategory? = ConversationLibrary.categoryById(id)

    fun getTopicById(id: String): ConversationTopic? = ConversationLibrary.topicById(id)

    fun getQuestionById(id: String): ConversationQuestion? = ConversationLibrary.questionById(id)

    fun getScenarioById(id: String): ConversationScenario? = ConversationLibrary.scenarioById(id)

    fun buildMixedDeck(
        includeMature: Boolean,
        custom: List<CustomCardRecord>,
        categoryId: String? = null,
        topicId: String? = null,
        style: ConversationStyle? = null,
        audience: TalkAudience = TalkAudience.GENERAL,
        contentType: ContentTypeFilter = ContentTypeFilter.ALL
    ): List<DeckCard> {
        val matchesAudience: (Set<TalkAudience>) -> Boolean = { set ->
            when (audience) {
                TalkAudience.GENERAL -> true
                TalkAudience.HUSBAND -> set.contains(TalkAudience.HUSBAND)
                TalkAudience.WIFE -> set.contains(TalkAudience.WIFE)
                else -> set.contains(audience)
            }
        }

        val qs = if (contentType == ContentTypeFilter.SCENARIOS) emptyList()
        else getQuestions(includeMature, custom).filter { q ->
            (categoryId == null || q.categoryId == categoryId) &&
                (topicId == null || q.topicId == topicId) &&
                (style == null || q.style == style) &&
                (categoryId != null || topicId != null || matchesAudience(q.audiences))
        }.map { DeckCard.QuestionCard(it) }

        val scs = if (contentType == ContentTypeFilter.QUESTIONS) emptyList()
        else getScenarios(includeMature, custom).filter { s ->
            (categoryId == null || s.categoryId == categoryId) &&
                (topicId == null || s.topicId == topicId) &&
                (style == null || style == ConversationStyle.SERIOUS || style == ConversationStyle.DIRECT || style == ConversationStyle.CONTROVERSIAL) &&
                (categoryId != null || topicId != null || matchesAudience(s.audiences))
        }.map { DeckCard.ScenarioCard(it) }

        return qs + scs
    }

    suspend fun toggleSaved(
        itemId: String,
        kind: ItemKind,
        currentlySaved: Boolean,
        folder: String = SavedFolder.TONIGHT.id
    ) {
        if (currentlySaved) {
            dao.deleteSavedItem(itemId)
        } else {
            dao.insertSavedItem(
                SavedItemEntity(
                    itemId = itemId,
                    kind = kind.name,
                    savedAt = System.currentTimeMillis(),
                    folder = folder
                )
            )
        }
    }

    suspend fun moveSavedToFolder(itemId: String, kind: ItemKind, folder: String) {
        dao.insertSavedItem(
            SavedItemEntity(
                itemId = itemId,
                kind = kind.name,
                savedAt = System.currentTimeMillis(),
                folder = folder
            )
        )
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

    suspend fun addCustomCard(
        kind: ItemKind,
        text: String,
        followUp: String,
        style: ConversationStyle,
        audience: TalkAudience
    ): String {
        val id = "custom_${UUID.randomUUID().toString().take(8)}"
        dao.upsertCustomCard(
            CustomCardEntity(
                id = id,
                kind = kind.name,
                text = text.trim(),
                followUp = followUp.trim(),
                style = style.name,
                audience = audience.id,
                createdAt = System.currentTimeMillis()
            )
        )
        return id
    }

    suspend fun deleteCustomCard(id: String) {
        dao.deleteCustomCard(id)
        dao.deleteSavedItem(id)
        dao.deleteDiscussedItem(id)
    }

    suspend fun resetProgress() {
        dao.clearAllDiscussedItems()
    }

    fun encodeBackupJson(
        saved: List<SavedItemRecord>,
        discussed: List<DiscussedItemRecord>,
        custom: List<CustomCardRecord>
    ): String {
        val root = JSONObject()
        root.put("app", "Between Us")
        root.put("version", 2)
        root.put("exportedAt", System.currentTimeMillis())

        val savedArr = JSONArray()
        saved.forEach {
            savedArr.put(JSONObject().apply {
                put("itemId", it.itemId)
                put("kind", it.kind.name)
                put("savedAt", it.savedAt)
                put("folder", it.folder)
            })
        }
        root.put("saved", savedArr)

        val discussedArr = JSONArray()
        discussed.forEach {
            discussedArr.put(JSONObject().apply {
                put("itemId", it.itemId)
                put("kind", it.kind.name)
                put("discussedAt", it.discussedAt)
                put("partnerAStance", it.partnerAStance ?: JSONObject.NULL)
                put("partnerBStance", it.partnerBStance ?: JSONObject.NULL)
            })
        }
        root.put("discussed", discussedArr)

        val customArr = JSONArray()
        custom.forEach {
            customArr.put(JSONObject().apply {
                put("id", it.id)
                put("kind", it.kind.name)
                put("text", it.text)
                put("followUp", it.followUp)
                put("style", it.style.name)
                put("audience", it.audience.id)
                put("createdAt", it.createdAt)
            })
        }
        root.put("customCards", customArr)

        return root.toString(2)
    }

    suspend fun importBackupJson(json: String): Result<Int> = runCatching {
        val root = JSONObject(json)
        var restoredCount = 0

        root.optJSONArray("saved")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val id = obj.optString("itemId").takeIf { it.isNotBlank() } ?: continue
                dao.insertSavedItem(
                    SavedItemEntity(
                        itemId = id,
                        kind = obj.optString("kind", ItemKind.QUESTION.name),
                        savedAt = obj.optLong("savedAt", System.currentTimeMillis()),
                        folder = obj.optString("folder", SavedFolder.TONIGHT.id)
                    )
                )
                restoredCount++
            }
        }

        root.optJSONArray("discussed")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val id = obj.optString("itemId").takeIf { it.isNotBlank() } ?: continue
                dao.upsertDiscussedItem(
                    DiscussedItemEntity(
                        itemId = id,
                        kind = obj.optString("kind", ItemKind.QUESTION.name),
                        discussedAt = obj.optLong("discussedAt", System.currentTimeMillis()),
                        partnerAStance = if (obj.isNull("partnerAStance")) null else obj.optString("partnerAStance"),
                        partnerBStance = if (obj.isNull("partnerBStance")) null else obj.optString("partnerBStance")
                    )
                )
                restoredCount++
            }
        }

        root.optJSONArray("customCards")?.let { arr ->
            for (i in 0 until arr.length()) {
                val obj = arr.getJSONObject(i)
                val id = obj.optString("id").takeIf { it.isNotBlank() } ?: continue
                val text = obj.optString("text").takeIf { it.isNotBlank() } ?: continue
                dao.upsertCustomCard(
                    CustomCardEntity(
                        id = id,
                        kind = obj.optString("kind", ItemKind.QUESTION.name),
                        text = text,
                        followUp = obj.optString("followUp", ""),
                        style = obj.optString("style", ConversationStyle.DIRECT.name),
                        audience = obj.optString("audience", TalkAudience.GENERAL.id),
                        createdAt = obj.optLong("createdAt", System.currentTimeMillis())
                    )
                )
                restoredCount++
            }
        }

        restoredCount
    }

    suspend fun setThemeMode(mode: ThemeMode) = prefsRepo.setThemeMode(mode)

    suspend fun setIncludeMatureTopics(include: Boolean) = prefsRepo.setIncludeMatureTopics(include)

    suspend fun setPartnerNames(nameA: String, nameB: String) = prefsRepo.setPartnerNames(nameA, nameB)
}
