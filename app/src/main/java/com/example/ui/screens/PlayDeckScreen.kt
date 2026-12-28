package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.FilterList
import androidx.compose.material.icons.outlined.Lightbulb
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.util.lerp
import com.example.data.model.ContentTypeFilter
import com.example.data.model.ConversationStyle
import com.example.data.model.ItemKind
import com.example.data.model.SavedFolder
import com.example.data.model.TalkAudience
import com.example.data.repository.DeckCard
import com.example.ui.components.AddCustomCardSheet
import com.example.ui.components.FolderPickerSheet
import com.example.ui.components.StyleBadge
import com.example.ui.components.copyConversationText
import com.example.ui.components.shareConversationText
import com.example.ui.state.BetweenUsUiState
import kotlinx.coroutines.launch
import kotlin.math.absoluteValue

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlayDeckScreen(
    state: BetweenUsUiState,
    onShuffle: () -> Unit,
    onSetCategoryFilter: (String?) -> Unit,
    onSetStyleFilter: (ConversationStyle?) -> Unit,
    onSetAudienceFilter: (TalkAudience) -> Unit,
    onSetContentType: (ContentTypeFilter) -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onMoveToFolder: (String, ItemKind, SavedFolder) -> Unit,
    onToggleDiscussed: (String, ItemKind) -> Unit,
    onAddCustomCard: (ItemKind, String, String, ConversationStyle, TalkAudience) -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val cards = state.deckCards
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    var showFilterSheet by remember { mutableStateOf(false) }
    var showAddSheet by remember { mutableStateOf(false) }
    var folderSheetCard by remember { mutableStateOf<DeckCard?>(null) }

    val pagerState = rememberPagerState(pageCount = { cards.size.coerceAtLeast(1) })
    LaunchedEffect(state.deckSeed, state.deckFilter) {
        if (pagerState.currentPage != 0) {
            pagerState.scrollToPage(0)
        }
    }

    val activeTitle = remember(state.deckFilter, state.categories) {
        when {
            state.deckFilter.topicId != null -> state.topicById(state.deckFilter.topicId)?.title ?: "Topic Deck"
            state.deckFilter.categoryId != null -> state.categoryById(state.deckFilter.categoryId)?.shortTitle ?: "Deck"
            state.deckFilter.audience != TalkAudience.GENERAL -> "For ${state.deckFilter.audience.shortLabel}"
            state.deckFilter.style != null -> "${state.deckFilter.style.label} Deck"
            else -> "Everything Deck"
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.background,
                        MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.7f),
                        MaterialTheme.colorScheme.background
                    )
                )
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .padding(top = 12.dp, bottom = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "CONVERSATION TABLE",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = activeTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        maxLines = 1
                    )
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { showAddSheet = true },
                        modifier = Modifier.testTag("deck_add_card_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Add,
                            contentDescription = "Add custom card",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    IconButton(
                        onClick = { showFilterSheet = true },
                        modifier = Modifier.testTag("deck_filter_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FilterList,
                            contentDescription = "Filter deck",
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    IconButton(
                        onClick = onShuffle,
                        modifier = Modifier.testTag("deck_shuffle_btn")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Shuffle,
                            contentDescription = "Shuffle deck",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            // One-tap Audience switcher bar
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(top = 4.dp, bottom = 4.dp)
            ) {
                items(TalkAudience.entries) { aud ->
                    FilterChip(
                        selected = state.deckFilter.audience == aud && state.deckFilter.categoryId == null,
                        onClick = { onSetAudienceFilter(aud) },
                        label = { Text(aud.shortLabel) },
                        modifier = Modifier.testTag("deck_aud_${aud.id}")
                    )
                }
            }

            if (cards.isEmpty()) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "No cards match this filter",
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Try switching back to Any mood or Both types to deal a fresh deck.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(onClick = {
                            onSetAudienceFilter(TalkAudience.GENERAL)
                            onSetStyleFilter(null)
                            onSetContentType(ContentTypeFilter.ALL)
                        }) {
                            Text("Deal Full Deck")
                        }
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(4.dp))
                val currentIdx = pagerState.currentPage.coerceIn(0, cards.lastIndex)
                val turnPrompt = when (currentIdx % 3) {
                    0 -> "${state.prefs.partnerAName} asks ${state.prefs.partnerBName}"
                    1 -> "Both answer honestly"
                    else -> "${state.prefs.partnerBName} asks ${state.prefs.partnerAName}"
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                    ) {
                        Text(
                            text = turnPrompt,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                        )
                    }
                    Text(
                        text = "${currentIdx + 1} / ${cards.size}",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                HorizontalPager(
                    state = pagerState,
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    pageSpacing = 14.dp,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .testTag("deck_pager")
                ) { page ->
                    val card = cards[page]
                    val pageOffset = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction).absoluteValue
                    val scale = lerp(0.92f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                    val alpha = lerp(0.75f, 1f, 1f - pageOffset.coerceIn(0f, 1f))
                    val catTitle = if (card.isCustom) "My Card"
                    else state.categoryById(card.categoryId)?.shortTitle ?: "Real Life"

                    val copyText = when (card) {
                        is DeckCard.QuestionCard -> "${card.question.text}\nFollow-up: ${card.question.followUp}"
                        is DeckCard.ScenarioCard -> "${card.scenario.title}\n\n${card.scenario.story}\n\n${card.scenario.questions.joinToString("\n") { "• $it" }}"
                    }

                    DeckTableCard(
                        card = card,
                        categoryTitle = catTitle,
                        isSaved = state.savedMap.containsKey(card.id),
                        isDiscussed = state.discussedMap.containsKey(card.id),
                        onToggleSave = {
                            if (state.savedMap.containsKey(card.id)) {
                                onToggleSave(card.id, card.kind)
                            } else {
                                folderSheetCard = card
                            }
                        },
                        onToggleDiscussed = { onToggleDiscussed(card.id, card.kind) },
                        onCopy = {
                            copyConversationText(context, "Between Us", copyText) {
                                onFeedback("Copied to clipboard")
                            }
                        },
                        onShare = {
                            shareConversationText(context, "Between Us — $catTitle", copyText)
                        },
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                                this.alpha = alpha
                                rotationZ = (pagerState.currentPageOffsetFraction * 2f).coerceIn(-2f, 2f) *
                                    if (page == pagerState.currentPage) 1f else 0.3f
                            }
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        IconButton(
                            onClick = {
                                if (currentIdx > 0) scope.launch {
                                    pagerState.animateScrollToPage(currentIdx - 1)
                                }
                            },
                            enabled = currentIdx > 0,
                            modifier = Modifier.testTag("deck_prev_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                contentDescription = "Previous card"
                            )
                        }
                    }

                    Text(
                        text = "Swipe or tap for next card",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        IconButton(
                            onClick = {
                                if (currentIdx < cards.lastIndex) scope.launch {
                                    pagerState.animateScrollToPage(currentIdx + 1)
                                }
                            },
                            enabled = currentIdx < cards.lastIndex,
                            modifier = Modifier.testTag("deck_next_btn")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Next card",
                                tint = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }
        }
    }

    if (showFilterSheet) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        ModalBottomSheet(
            onDismissRequest = { showFilterSheet = false },
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Filter Deck", style = MaterialTheme.typography.headlineSmall)
                    TextButton(onClick = {
                        onSetCategoryFilter(null)
                        onSetStyleFilter(null)
                        onSetAudienceFilter(TalkAudience.GENERAL)
                        onSetContentType(ContentTypeFilter.ALL)
                    }) {
                        Text("Clear all")
                    }
                }

                Text("Card Type", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                    ContentTypeFilter.entries.forEachIndexed { idx, type ->
                        SegmentedButton(
                            selected = state.deckFilter.contentType == type,
                            onClick = { onSetContentType(type) },
                            shape = SegmentedButtonDefaults.itemShape(idx, ContentTypeFilter.entries.size)
                        ) {
                            Text(type.label)
                        }
                    }
                }

                Text("Mood / Style", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(ConversationStyle.entries) { style ->
                        FilterChip(
                            selected = state.deckFilter.style == style,
                            onClick = {
                                onSetStyleFilter(if (state.deckFilter.style == style) null else style)
                            },
                            label = { Text(style.label) }
                        )
                    }
                }

                Text("Theme", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = state.deckFilter.categoryId == null,
                            onClick = { onSetCategoryFilter(null) },
                            label = { Text("All (${state.categories.size})") }
                        )
                    }
                    items(state.categories) { cat ->
                        FilterChip(
                            selected = state.deckFilter.categoryId == cat.id,
                            onClick = { onSetCategoryFilter(cat.id) },
                            label = { Text(cat.shortTitle) }
                        )
                    }
                }

                Button(
                    onClick = { showFilterSheet = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Play ${cards.size} cards")
                }
            }
        }
    }

    if (showAddSheet) {
        AddCustomCardSheet(
            onSave = onAddCustomCard,
            onDismiss = { showAddSheet = false }
        )
    }

    folderSheetCard?.let { card ->
        FolderPickerSheet(
            currentFolderId = state.savedMap[card.id]?.folder,
            onSelectFolder = { folder -> onMoveToFolder(card.id, card.kind, folder) },
            onDismiss = { folderSheetCard = null }
        )
    }
}

@Composable
private fun DeckTableCard(
    card: DeckCard,
    categoryTitle: String,
    isSaved: Boolean,
    isDiscussed: Boolean,
    onToggleSave: () -> Unit,
    onToggleDiscussed: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    modifier: Modifier = Modifier
) {
    var revealed by remember(card.id) { mutableStateOf(false) }

    Surface(
        modifier = modifier
            .clickable { revealed = !revealed }
            .testTag("active_deck_card"),
        shape = RoundedCornerShape(30.dp),
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 6.dp,
        border = BorderStroke(
            width = 1.5.dp,
            color = card.style.accent.copy(alpha = 0.28f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                    StyleBadge(style = card.style)
                    if (card is DeckCard.ScenarioCard) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.tertiaryContainer
                        ) {
                            Text(
                                text = "SCENARIO",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }
                }
                Text(
                    text = categoryTitle.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(vertical = 18.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                when (card) {
                    is DeckCard.QuestionCard -> {
                        Text(
                            text = card.question.text,
                            style = MaterialTheme.typography.displayLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }
                    is DeckCard.ScenarioCard -> {
                        Text(
                            text = card.scenario.title,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = card.scenario.story,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )
                    }
                }

                AnimatedVisibility(
                    visible = revealed,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        when (card) {
                            is DeckCard.QuestionCard -> {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Lightbulb,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier
                                            .size(18.dp)
                                            .padding(top = 2.dp)
                                    )
                                    Text(
                                        text = card.question.insight,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = "FOLLOW-UP",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = card.question.followUp,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                            is DeckCard.ScenarioCard -> {
                                Text(
                                    text = "TALK IT THROUGH",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                card.scenario.questions.forEachIndexed { idx, q ->
                                    Text(
                                        text = "${idx + 1}. $q",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }
                    }
                }

                if (!revealed) {
                    Spacer(modifier = Modifier.height(22.dp))
                    Text(
                        text = if (card is DeckCard.ScenarioCard) "Tap card to reveal discussion questions"
                        else "Tap card to reveal insight & follow-up",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isDiscussed) MaterialTheme.colorScheme.secondaryContainer
                    else MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.clickable(onClick = onToggleDiscussed)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = if (isDiscussed) Icons.Rounded.CheckCircle else Icons.Outlined.CheckCircle,
                            contentDescription = "Mark discussed",
                            tint = if (isDiscussed) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = if (isDiscussed) "Talked" else "Done",
                            style = MaterialTheme.typography.labelLarge,
                            color = if (isDiscussed) MaterialTheme.colorScheme.onSecondaryContainer
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                IconButton(onClick = onCopy, modifier = Modifier.testTag("deck_copy_btn")) {
                    Icon(
                        imageVector = Icons.Outlined.ContentCopy,
                        contentDescription = "Copy card",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }

                IconButton(onClick = onToggleSave, modifier = Modifier.testTag("deck_save_btn")) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                        contentDescription = "Save card to folder",
                        tint = if (isSaved) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                IconButton(onClick = onShare, modifier = Modifier.testTag("deck_share_btn")) {
                    Icon(
                        imageVector = Icons.Outlined.Share,
                        contentDescription = "Share card",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}
