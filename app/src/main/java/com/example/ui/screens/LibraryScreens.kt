package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationStyle
import com.example.data.model.ItemKind
import com.example.data.model.TalkAudience
import com.example.ui.components.AddCustomCardSheet
import com.example.ui.components.QuestionListCard
import com.example.ui.components.ScenarioDilemmaCard
import com.example.ui.components.SensitivityNoticeBanner
import com.example.ui.components.audienceIconFor
import com.example.ui.components.categoryIconFor
import com.example.ui.state.BetweenUsUiState

@Composable
fun LibraryScreen(
    state: BetweenUsUiState,
    onSearchChange: (String) -> Unit,
    onStyleFilterToggle: (ConversationStyle) -> Unit,
    onAudienceFilterSelect: (TalkAudience) -> Unit,
    onOpenCategory: (String) -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onToggleDiscussed: (String, ItemKind) -> Unit,
    onAddCustomCard: (ItemKind, String, String, ConversationStyle, TalkAudience) -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val query = state.searchQuery.trim()
    val hasSearch = query.isNotBlank() || state.libraryStyleFilter != null
    var showAddSheet by remember { mutableStateOf(false) }

    val filteredCategories = remember(state.categories, state.libraryAudienceFilter) {
        if (state.libraryAudienceFilter == TalkAudience.GENERAL) state.categories
        else state.categories.filter { it.audiences.contains(state.libraryAudienceFilter) }
    }

    val matchingQuestions = remember(query, state.libraryStyleFilter, state.libraryAudienceFilter, state.allQuestions) {
        if (!hasSearch) emptyList()
        else {
            val lower = query.lowercase()
            state.allQuestions.filter { q ->
                val audOk = state.libraryAudienceFilter == TalkAudience.GENERAL || q.audiences.contains(state.libraryAudienceFilter)
                val styleOk = state.libraryStyleFilter == null || q.style == state.libraryStyleFilter
                val topic = state.topicById(q.topicId)
                val textOk = lower.isBlank() ||
                    q.text.lowercase().contains(lower) ||
                    q.insight.lowercase().contains(lower) ||
                    (topic?.keywords?.any { it.lowercase().contains(lower) } == true) ||
                    (topic?.title?.lowercase()?.contains(lower) == true)
                audOk && styleOk && textOk
            }.take(50)
        }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 92.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "CONVERSATION LIBRARY",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "${filteredCategories.size} themes · ${state.allQuestions.size} questions",
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onSearchChange,
                    placeholder = { Text(stringResource(R.string.search_hint)) },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    trailingIcon = {
                        if (state.searchQuery.isNotEmpty()) {
                            IconButton(onClick = { onSearchChange("") }) {
                                Icon(
                                    Icons.Outlined.Close,
                                    contentDescription = stringResource(R.string.action_clear_search)
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("library_search_input")
                )
            }

            // Who are you talking to?
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(TalkAudience.entries) { aud ->
                        FilterChip(
                            selected = state.libraryAudienceFilter == aud,
                            onClick = { onAudienceFilterSelect(aud) },
                            leadingIcon = {
                                Icon(
                                    imageVector = audienceIconFor(aud),
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            label = { Text(aud.shortLabel) },
                            modifier = Modifier.testTag("lib_aud_${aud.id}")
                        )
                    }
                }
            }

            // Mood/Style filter row
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(ConversationStyle.entries) { style ->
                        val selected = state.libraryStyleFilter == style
                        FilterChip(
                            selected = selected,
                            onClick = { onStyleFilterToggle(style) },
                            label = { Text(style.label) },
                            modifier = Modifier.testTag("lib_style_${style.name.lowercase()}")
                        )
                    }
                }
            }

            if (hasSearch) {
                item {
                    Text(
                        text = "${matchingQuestions.size} matching questions",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }

                if (matchingQuestions.isEmpty()) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 32.dp, vertical = 36.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = stringResource(R.string.empty_search_title),
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = stringResource(R.string.empty_search_subtitle),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    items(matchingQuestions, key = { it.id }) { q ->
                        val cat = state.categoryById(q.categoryId)
                        QuestionListCard(
                            question = q,
                            isSaved = state.savedMap.containsKey(q.id),
                            isDiscussed = state.discussedMap.containsKey(q.id),
                            onToggleSave = { onToggleSave(q.id, ItemKind.QUESTION) },
                            onToggleDiscussed = { onToggleDiscussed(q.id, ItemKind.QUESTION) },
                            onCopied = { onFeedback("Copied to clipboard") },
                            categoryLabel = if (q.isCustom) "My Card" else cat?.shortTitle,
                            modifier = Modifier.padding(horizontal = 20.dp)
                        )
                    }
                }
            } else {
                items(filteredCategories, key = { it.id }) { category ->
                    CategoryEditorialCard(
                        category = category,
                        progress = state.categoryProgress(category),
                        onClick = { onOpenCategory(category.id) },
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                }
            }
        }

        FloatingActionButton(
            onClick = { showAddSheet = true },
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(20.dp)
                .testTag("library_add_card_fab")
        ) {
            Icon(Icons.Outlined.Add, contentDescription = "Add custom card")
        }
    }

    if (showAddSheet) {
        AddCustomCardSheet(
            onSave = onAddCustomCard,
            onDismiss = { showAddSheet = false }
        )
    }
}

@Composable
private fun CategoryEditorialCard(
    category: ConversationCategory,
    progress: Float,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val qCount = category.topics.sumOf { it.questions.size }
    val sCount = category.topics.sumOf { it.scenarios.size }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("category_card_${category.id}"),
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(52.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(category.accent.copy(alpha = 0.14f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = categoryIconFor(category.iconKey),
                    contentDescription = category.title,
                    tint = category.accent,
                    modifier = Modifier.size(25.dp)
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f, fill = false)
                    )
                    if (category.isMature) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = category.accent.copy(alpha = 0.15f)
                        ) {
                            Text(
                                text = "ADULT",
                                style = MaterialTheme.typography.labelSmall,
                                color = category.accent,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = category.subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "$qCount Qs · $sCount dilemmas",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        color = category.accent,
                        trackColor = category.accent.copy(alpha = 0.15f),
                        strokeCap = StrokeCap.Round,
                        modifier = Modifier
                            .weight(1f)
                            .height(5.dp)
                    )
                }
            }

            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CategoryDetailScreen(
    categoryId: String,
    state: BetweenUsUiState,
    onBack: () -> Unit,
    onOpenTopic: (String) -> Unit,
    onPlayCategoryDeck: (String) -> Unit
) {
    val category = state.categoryById(categoryId)
    if (category == null) {
        LaunchedEffect(Unit) { onBack() }
        return
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text(category.shortTitle, style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("category_back_btn")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onPlayCategoryDeck(category.id) },
                icon = { Icon(Icons.Rounded.Shuffle, contentDescription = null) },
                text = { Text("Play Deck") },
                containerColor = category.accent,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("category_play_deck_fab")
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(category.accent.copy(alpha = 0.14f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = categoryIconFor(category.iconKey),
                                contentDescription = null,
                                tint = category.accent,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Text(
                            text = category.title,
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = category.subtitle,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                if (!category.sensitivityBanner.isNullOrBlank()) {
                    item { SensitivityNoticeBanner(text = category.sensitivityBanner) }
                }

                items(category.topics, key = { it.id }) { topic ->
                    val done = topic.questions.count { state.discussedMap.containsKey(it.id) }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onOpenTopic(topic.id) }
                            .testTag("topic_card_${topic.id}"),
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "$done/${topic.questions.size} talked · ${topic.scenarios.size} dilemmas",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = category.accent
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = topic.title,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = topic.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                topic.keywords.take(5).forEach { kw ->
                                    Surface(
                                        shape = CircleShape,
                                        color = MaterialTheme.colorScheme.surfaceContainerLow
                                    ) {
                                        Text(
                                            text = kw,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(72.dp)) }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicDetailScreen(
    topicId: String,
    state: BetweenUsUiState,
    onBack: () -> Unit,
    onPlayTopicDeck: (String) -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onToggleDiscussed: (String, ItemKind) -> Unit,
    onSaveStances: (String, String?, String?) -> Unit,
    onFeedback: (String) -> Unit
) {
    val topic = state.topicById(topicId)
    val category = topic?.let { state.categoryById(it.categoryId) }
    if (topic == null || category == null) {
        LaunchedEffect(Unit) { onBack() }
        return
    }

    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = category.shortTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("topic_back_btn")) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { onPlayTopicDeck(topic.id) },
                icon = { Icon(Icons.Rounded.Shuffle, contentDescription = null) },
                text = { Text("Play Topic") },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("topic_play_fab")
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = topic.title,
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = topic.description,
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        if (!topic.contextNote.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = (topic.contextSource ?: "REAL-LIFE CONTEXT").uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = topic.contextNote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onTertiaryContainer
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    PrimaryTabRow(
                        selectedTabIndex = selectedTab,
                        containerColor = MaterialTheme.colorScheme.background
                    ) {
                        Tab(
                            selected = selectedTab == 0,
                            onClick = { selectedTab = 0 },
                            text = { Text("Questions (${topic.questions.size})") }
                        )
                        Tab(
                            selected = selectedTab == 1,
                            onClick = { selectedTab = 1 },
                            text = { Text("Scenarios (${topic.scenarios.size})") }
                        )
                    }
                }

                if (selectedTab == 0) {
                    items(topic.questions, key = { it.id }) { q ->
                        QuestionListCard(
                            question = q,
                            isSaved = state.savedMap.containsKey(q.id),
                            isDiscussed = state.discussedMap.containsKey(q.id),
                            onToggleSave = { onToggleSave(q.id, ItemKind.QUESTION) },
                            onToggleDiscussed = { onToggleDiscussed(q.id, ItemKind.QUESTION) },
                            onCopied = { onFeedback("Copied to clipboard") }
                        )
                    }
                } else {
                    items(topic.scenarios, key = { it.id }) { scen ->
                        val rec = state.discussedMap[scen.id]
                        ScenarioDilemmaCard(
                            scenario = scen,
                            categoryLabel = category.shortTitle,
                            accent = category.accent,
                            partnerAName = state.prefs.partnerAName,
                            partnerBName = state.prefs.partnerBName,
                            savedStanceA = rec?.partnerAStance,
                            savedStanceB = rec?.partnerBStance,
                            isSaved = state.savedMap.containsKey(scen.id),
                            onToggleSave = { onToggleSave(scen.id, ItemKind.SCENARIO) },
                            onSaveStances = { a, b -> onSaveStances(scen.id, a, b) },
                            onCopied = { onFeedback("Copied to clipboard") }
                        )
                    }
                }
                item { Spacer(modifier = Modifier.height(78.dp)) }
            }
        }
    }
}
