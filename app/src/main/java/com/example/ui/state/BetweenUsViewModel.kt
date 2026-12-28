package com.example.ui.state

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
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
import com.example.data.repository.ConversationRepository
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
    val style: ConversationStyle? = null
)

data class BetweenUsUiState(
    val prefs: UserPrefs = UserPrefs(),
    val categories: List<ConversationCategory> = emptyList(),
    val allQuestions: List<ConversationQuestion> = emptyList(),
    val allScenarios: List<ConversationScenario> = emptyList(),
    val researchCards: List<ResearchContextCard> = emptyList(),
    val savedMap: Map<String, SavedItemRecord> = emptyMap(),
    val discussedMap: Map<String, DiscussedItemRecord> = emptyMap(),
    val savedOrder: List<SavedItemRecord> = emptyList(),
    val discussedOrder: List<DiscussedItemRecord> = emptyList(),
    val deckFilter: DeckFilter = DeckFilter(),
    val deckCards: List<ConversationQuestion> = emptyList(),
    val deckSeed: Int = 0,
    val spotlightQuestion: ConversationQuestion? = null,
    val searchQuery: String = "",
    val libraryStyleFilter: ConversationStyle? = null,
    val scenarioCategoryFilter: String? = null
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
}

private data class LocalControls(
    val deckFilter: DeckFilter = DeckFilter(),
    val deckSeed: Int = 101,
    val searchQuery: String = "",
    val libraryStyleFilter: ConversationStyle? = null,
    val scenarioCategoryFilter: String? = null,
    val spotlightIndex: Int = 0
)

class BetweenUsViewModel(
    private val repository: ConversationRepository
) : ViewModel() {

    private val controls = MutableStateFlow(LocalControls())

    val uiState: StateFlow<BetweenUsUiState> = combine(
        repository.userPrefs,
        repository.savedItems,
        repository.discussedItems,
        controls
    ) { prefs, savedList, discussedList, ctrl ->
        val categories = repository.getCategories(prefs.includeMatureTopics)
        val allQuestions = repository.getQuestions(prefs.includeMatureTopics)
        val allScenarios = repository.getScenarios(prefs.includeMatureTopics)

        val effectiveFilter = ctrl.deckFilter.let { filter ->
            if (filter.categoryId != null && categories.none { it.id == filter.categoryId }) {
                DeckFilter(style = filter.style)
            } else {
                filter
            }
        }

        val deckBase = repository.buildDeck(
            includeMature = prefs.includeMatureTopics,
            categoryId = effectiveFilter.categoryId,
            topicId = effectiveFilter.topicId,
            style = effectiveFilter.style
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
            scenarioCategoryFilter = ctrl.scenarioCategoryFilter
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

    fun startDeck(
        categoryId: String? = null,
        topicId: String? = null,
        style: ConversationStyle? = null,
        shuffle: Boolean = true
    ) {
        controls.update {
            it.copy(
                deckFilter = DeckFilter(categoryId = categoryId, topicId = topicId, style = style),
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

    fun setSearchQuery(query: String) {
        controls.update { it.copy(searchQuery = query) }
    }

    fun setLibraryStyleFilter(style: ConversationStyle?) {
        controls.update {
            it.copy(libraryStyleFilter = if (it.libraryStyleFilter == style) null else style)
        }
    }

    fun setScenarioCategoryFilter(categoryId: String?) {
        controls.update {
            it.copy(scenarioCategoryFilter = if (it.scenarioCategoryFilter == categoryId) null else categoryId)
        }
    }

    fun toggleSaved(itemId: String, kind: ItemKind) {
        val currentlySaved = uiState.value.savedMap.containsKey(itemId)
        viewModelScope.launch {
            repository.toggleSaved(itemId, kind, currentlySaved)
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

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.setThemeMode(mode) }
    }

    fun setIncludeMatureTopics(include: Boolean) {
        viewModelScope.launch { repository.setIncludeMatureTopics(include) }
    }

    fun setPartnerNames(nameA: String, nameB: String) {
        viewModelScope.launch { repository.setPartnerNames(nameA, nameB) }
    }

    fun resetProgress() {
        viewModelScope.launch { repository.resetProgress() }
    }

    class Factory(private val repository: ConversationRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return BetweenUsViewModel(repository) as T
        }
    }
}
