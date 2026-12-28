package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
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
import com.example.data.repository.ConversationRepository
import com.example.data.repository.DeckCard
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

data class DeckFilter(
    val categoryId: String? = null,
    val topicId: String? = null,
    val style: ConversationStyle? = null,
    val audience: TalkAudience = TalkAudience.GENERAL,
    val contentType: ContentTypeFilter = ContentTypeFilter.ALL
)

data class BetweenUsUiState(
    val prefs: UserPrefs = UserPrefs(),
    val categories: List<ConversationCategory> = emptyList(),
    val allQuestions: List<ConversationQuestion> = emptyList(),
    val allScenarios: List<ConversationScenario> = emptyList(),
    val customCards: List<CustomCardRecord> = emptyList(),
    val researchCards: List<ResearchContextCard> = emptyList(),
    val savedMap: Map<String, SavedItemRecord> = emptyMap(),
    val discussedMap: Map<String, DiscussedItemRecord> = emptyMap(),
    val savedOrder: List<SavedItemRecord> = emptyList(),
    val discussedOrder: List<DiscussedItemRecord> = emptyList(),
    val deckFilter: DeckFilter = DeckFilter(),
    val deckCards: List<DeckCard> = emptyList(),
    val deckSeed: Int = 0,
    val spotlightQuestion: ConversationQuestion? = null,
    val searchQuery: String = "",
    val libraryStyleFilter: ConversationStyle? = null,
    val libraryAudienceFilter: TalkAudience = TalkAudience.GENERAL,
    val scenarioCategoryFilter: String? = null,
    val savedFolderFilter: SavedFolder = SavedFolder.ALL,
    val setupAudience: TalkAudience = TalkAudience.GENERAL,
    val setupMood: ConversationStyle? = null,
    val setupType: ContentTypeFilter = ContentTypeFilter.ALL,
    val feedbackMessage: String? = null
) {
    val totalQuestionsDiscussed: Int
        get() = discussedMap.values.count { it.kind == ItemKind.QUESTION }

    val totalScenariosDiscussed: Int
        get() = discussedMap.values.count { it.kind == ItemKind.SCENARIO }

    fun topicById(id: String): ConversationTopic? =
        categories.asSequence().flatMap { it.topics.asSequence() }.find { it.id == id }

    fun categoryById(id: String): ConversationCategory? =
        categories.find { it.id == id }

    fun questionById(id: String): ConversationQuestion? =
        allQuestions.find { it.id == id }

    fun scenarioById(id: String): ConversationScenario? =
        allScenarios.find { it.id == id }

    fun categoryProgress(category: ConversationCategory): Float {
        val qs = category.topics.flatMap { it.questions }
        if (qs.isEmpty()) return 0f
        val done = qs.count { discussedMap.containsKey(it.id) }
        return done.toFloat() / qs.size.toFloat()
    }

    fun countForSetup(audience: TalkAudience, mood: ConversationStyle?, type: ContentTypeFilter): Int {
        val matchAud: (Set<TalkAudience>) -> Boolean = { set ->
            when (audience) {
                TalkAudience.GENERAL -> true
                else -> set.contains(audience)
            }
        }
        val qCount = if (type == ContentTypeFilter.SCENARIOS) 0 else allQuestions.count {
            matchAud(it.audiences) && (mood == null || it.style == mood)
        }
        val sCount = if (type == ContentTypeFilter.QUESTIONS) 0 else allScenarios.count {
            matchAud(it.audiences) && (mood == null || mood == ConversationStyle.SERIOUS || mood == ConversationStyle.DIRECT || mood == ConversationStyle.CONTROVERSIAL)
        }
        return qCount + sCount
    }
}

private data class LocalControls(
    val deckFilter: DeckFilter = DeckFilter(),
    val deckSeed: Int = 101,
    val searchQuery: String = "",
    val libraryStyleFilter: ConversationStyle? = null,
    val libraryAudienceFilter: TalkAudience = TalkAudience.GENERAL,
    val scenarioCategoryFilter: String? = null,
    val savedFolderFilter: SavedFolder = SavedFolder.ALL,
    val setupAudience: TalkAudience = TalkAudience.GENERAL,
    val setupMood: ConversationStyle? = null,
    val setupType: ContentTypeFilter = ContentTypeFilter.ALL,
    val spotlightIndex: Int = 0,
    val feedbackMessage: String? = null
)

class BetweenUsViewModel(
    private val repository: ConversationRepository
) : ViewModel() {

    private val controls = MutableStateFlow(LocalControls())

    val uiState: StateFlow<BetweenUsUiState> = combine(
        repository.userPrefs,
        repository.savedItems,
        repository.discussedItems,
        repository.customCards,
        controls
    ) { prefs, savedList, discussedList, customList, ctrl ->
        val categories = repository.getCategories(prefs.includeMatureTopics)
        val allQuestions = repository.getQuestions(prefs.includeMatureTopics, customList)
        val allScenarios = repository.getScenarios(prefs.includeMatureTopics, customList)

        val effectiveFilter = ctrl.deckFilter.let { filter ->
            if (filter.categoryId != null && categories.none { it.id == filter.categoryId }) {
                filter.copy(categoryId = null, topicId = null)
            } else {
                filter
            }
        }

        val deckBase = repository.buildMixedDeck(
            includeMature = prefs.includeMatureTopics,
            custom = customList,
            categoryId = effectiveFilter.categoryId,
            topicId = effectiveFilter.topicId,
            style = effectiveFilter.style,
            audience = effectiveFilter.audience,
            contentType = effectiveFilter.contentType
        )
        val deckCards = deckBase.shuffled(Random(ctrl.deckSeed))

        val spotlight = if (allQuestions.isNotEmpty()) {
            val safeIdx = (ctrl.spotlightIndex.mod(allQuestions.size) + allQuestions.size).mod(allQuestions.size)
            allQuestions[safeIdx]
        } else null

        BetweenUsUiState(
            prefs = prefs,
            categories = categories,
            allQuestions = allQuestions,
            allScenarios = allScenarios,
            customCards = customList,
            researchCards = repository.getResearchCards(),
            savedMap = savedList.associateBy { it.itemId },
            discussedMap = discussedList.associateBy { it.itemId },
            savedOrder = savedList,
            discussedOrder = discussedList,
            deckFilter = effectiveFilter,
            deckCards = deckCards,
            deckSeed = ctrl.deckSeed,
            spotlightQuestion = spotlight,
            searchQuery = ctrl.searchQuery,
            libraryStyleFilter = ctrl.libraryStyleFilter,
            libraryAudienceFilter = ctrl.libraryAudienceFilter,
            scenarioCategoryFilter = ctrl.scenarioCategoryFilter,
            savedFolderFilter = ctrl.savedFolderFilter,
            setupAudience = ctrl.setupAudience,
            setupMood = ctrl.setupMood,
            setupType = ctrl.setupType,
            feedbackMessage = ctrl.feedbackMessage
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = BetweenUsUiState()
    )

    fun refreshSpotlight() {
        val size = uiState.value.allQuestions.size.coerceAtLeast(1)
        controls.update { it.copy(spotlightIndex = Random.nextInt(size)) }
    }

    fun setSetupAudience(audience: TalkAudience) {
        controls.update { it.copy(setupAudience = audience) }
    }

    fun setSetupMood(mood: ConversationStyle?) {
        controls.update { it.copy(setupMood = if (it.setupMood == mood) null else mood) }
    }

    fun setSetupType(type: ContentTypeFilter) {
        controls.update { it.copy(setupType = type) }
    }

    fun startDeck(
        categoryId: String? = null,
        topicId: String? = null,
        style: ConversationStyle? = null,
        audience: TalkAudience = TalkAudience.GENERAL,
        contentType: ContentTypeFilter = ContentTypeFilter.ALL,
        shuffle: Boolean = true
    ) {
        controls.update {
            it.copy(
                deckFilter = DeckFilter(
                    categoryId = categoryId,
                    topicId = topicId,
                    style = style,
                    audience = audience,
                    contentType = contentType
                ),
                deckSeed = if (shuffle) Random.nextInt() else it.deckSeed
            )
        }
    }

    fun shuffleDeck() {
        controls.update { it.copy(deckSeed = Random.nextInt()) }
    }

    fun setDeckCategoryFilter(categoryId: String?) {
        controls.update {
            it.copy(
                deckFilter = it.deckFilter.copy(categoryId = categoryId, topicId = null),
                deckSeed = Random.nextInt()
            )
        }
    }

    fun setDeckStyleFilter(style: ConversationStyle?) {
        controls.update {
            it.copy(
                deckFilter = it.deckFilter.copy(style = style),
                deckSeed = Random.nextInt()
            )
        }
    }

    fun setDeckAudienceFilter(audience: TalkAudience) {
        controls.update {
            it.copy(
                deckFilter = it.deckFilter.copy(audience = audience, categoryId = null, topicId = null),
                deckSeed = Random.nextInt()
            )
        }
    }

    fun setDeckContentType(type: ContentTypeFilter) {
        controls.update {
            it.copy(
                deckFilter = it.deckFilter.copy(contentType = type),
                deckSeed = Random.nextInt()
            )
        }
    }

    fun setSearchQuery(query: String) {
        controls.update { it.copy(searchQuery = query) }
    }

    fun setLibraryStyleFilter(style: ConversationStyle?) {
        controls.update {
            it.copy(libraryStyleFilter = if (it.libraryStyleFilter == style) null else style)
        }
    }

    fun setLibraryAudienceFilter(audience: TalkAudience) {
        controls.update { it.copy(libraryAudienceFilter = audience) }
    }

    fun setScenarioCategoryFilter(categoryId: String?) {
        controls.update {
            it.copy(scenarioCategoryFilter = if (it.scenarioCategoryFilter == categoryId) null else categoryId)
        }
    }

    fun setSavedFolderFilter(folder: SavedFolder) {
        controls.update { it.copy(savedFolderFilter = folder) }
    }

    fun toggleSaved(itemId: String, kind: ItemKind, folder: String = SavedFolder.TONIGHT.id) {
        val currentlySaved = uiState.value.savedMap.containsKey(itemId)
        viewModelScope.launch {
            repository.toggleSaved(itemId, kind, currentlySaved, folder)
            postFeedback(if (currentlySaved) "Removed from saved" else "Saved to ${SavedFolder.entries.find { it.id == folder }?.label ?: "Saved"}")
        }
    }

    fun moveSavedToFolder(itemId: String, kind: ItemKind, folder: SavedFolder) {
        viewModelScope.launch {
            repository.moveSavedToFolder(itemId, kind, folder.id)
            postFeedback("Moved to ${folder.label}")
        }
    }

    fun toggleDiscussed(itemId: String, kind: ItemKind) {
        val existing = uiState.value.discussedMap[itemId]
        viewModelScope.launch {
            repository.toggleDiscussed(
                itemId = itemId,
                kind = kind,
                currentlyDiscussed = existing != null,
                existingA = existing?.partnerAStance,
                existingB = existing?.partnerBStance
            )
        }
    }

    fun recordScenarioStances(scenarioId: String, stanceA: String?, stanceB: String?) {
        viewModelScope.launch {
            repository.saveScenarioStances(scenarioId, stanceA, stanceB)
        }
    }

    fun addCustomCard(
        kind: ItemKind,
        text: String,
        followUp: String,
        style: ConversationStyle,
        audience: TalkAudience
    ) {
        if (text.isBlank()) return
        viewModelScope.launch {
            repository.addCustomCard(kind, text, followUp, style, audience)
            postFeedback("Custom card added")
        }
    }

    fun deleteCustomCard(id: String) {
        viewModelScope.launch {
            repository.deleteCustomCard(id)
            postFeedback("Custom card deleted")
        }
    }

    fun buildBackupJson(): String {
        val s = uiState.value
        return repository.encodeBackupJson(s.savedOrder, s.discussedOrder, s.customCards)
    }

    fun importBackupJson(json: String) {
        viewModelScope.launch {
            val result = repository.importBackupJson(json)
            result.onSuccess { count ->
                postFeedback("Restored $count items from backup")
            }.onFailure {
                postFeedback("Couldn't read that backup file")
            }
        }
    }

    fun postFeedback(message: String) {
        controls.update { it.copy(feedbackMessage = message) }
    }

    fun clearFeedback() {
        controls.update { it.copy(feedbackMessage = null) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setIncludeMatureTopics(include: Boolean) {
        viewModelScope.launch { repository.setIncludeMatureTopics(include) }
    }

    fun setPartnerNames(nameA: String, nameB: String) {
        viewModelScope.launch {
            repository.setPartnerNames(nameA, nameB)
            postFeedback("Names updated")
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repository.resetProgress()
            postFeedback("Discussed progress reset")
        }
    }

    class Factory(private val repository: ConversationRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return BetweenUsViewModel(repository) as T
        }
    }
}
