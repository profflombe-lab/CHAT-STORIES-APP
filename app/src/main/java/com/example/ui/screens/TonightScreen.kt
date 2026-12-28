package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ContentTypeFilter
import com.example.data.model.ConversationStyle
import com.example.data.model.ItemKind
import com.example.data.model.TalkAudience
import com.example.ui.components.EditorialImage
import com.example.ui.components.StyleBadge
import com.example.ui.components.audienceIconFor
import com.example.ui.components.copyConversationText
import com.example.ui.state.BetweenUsUiState

@Composable
fun TonightScreen(
    state: BetweenUsUiState,
    onStartDeck: (categoryId: String?, style: ConversationStyle?, audience: TalkAudience, type: ContentTypeFilter) -> Unit,
    onSetSetupAudience: (TalkAudience) -> Unit,
    onSetSetupMood: (ConversationStyle?) -> Unit,
    onSetSetupType: (ContentTypeFilter) -> Unit,
    onOpenCategory: (String) -> Unit,
    onOpenScenarios: (String?) -> Unit,
    onOpenSaved: () -> Unit,
    onOpenSettings: () -> Unit,
    onRefreshSpotlight: () -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val spotlight = state.spotlightQuestion
    var revealSpotlightInsight by remember(spotlight?.id) { mutableStateOf(false) }
    val context = LocalContext.current
    val setupMatchCount = state.countForSetup(state.setupAudience, state.setupMood, state.setupType)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Top Editorial Header
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "BETWEEN US",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "Good evening",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onOpenSaved,
                            modifier = Modifier.testTag("top_saved_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.BookmarkBorder,
                                contentDescription = stringResource(R.string.action_saved),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier.testTag("top_settings_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Settings,
                                contentDescription = stringResource(R.string.action_settings),
                                tint = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }

            // Hero Banner Card
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("hero_play_card"),
                    shape = RoundedCornerShape(26.dp),
                    tonalElevation = 2.dp
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 9.5f)
                    ) {
                        EditorialImage(
                            resId = R.drawable.img_hero_evening,
                            contentDescription = "Two warm coffee cups and conversation cards at sunset",
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        0f to Color(0xD91A110E),
                                        0.62f to Color(0xA61A110E),
                                        1f to Color(0x281A110E)
                                    )
                                )
                        )
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            verticalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.fillMaxWidth(0.78f)) {
                                Text(
                                    text = stringResource(R.string.hero_eyebrow),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFEAB964)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = stringResource(R.string.hero_title),
                                    style = MaterialTheme.typography.headlineLarge,
                                    color = Color(0xFFFFFBF6)
                                )
                                Spacer(modifier = Modifier.height(5.dp))
                                Text(
                                    text = "${state.allQuestions.size} questions · ${state.allScenarios.size} scenarios · ${state.categories.size} themes",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFE8DDD4)
                                )
                            }

                            Button(
                                onClick = { onStartDeck(null, null, TalkAudience.GENERAL, ContentTypeFilter.ALL) },
                                shape = RoundedCornerShape(50),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFFFFBF6),
                                    contentColor = Color(0xFF221916)
                                ),
                                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
                                modifier = Modifier.testTag("hero_shuffle_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Shuffle,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = stringResource(R.string.action_start_deck),
                                    style = MaterialTheme.typography.labelLarge
                                )
                            }
                        }
                    }
                }
            }

            // Quick Talk Setup Card (Audience + Mood + Content Type)
            item {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .testTag("quick_setup_card"),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                ) {
                    Column(
                        modifier = Modifier.padding(vertical = 18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 18.dp)) {
                            Text(
                                text = "SET THE TABLE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Who are you talking to?",
                                style = MaterialTheme.typography.titleLarge,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 18.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            items(TalkAudience.entries) { audience ->
                                val selected = state.setupAudience == audience
                                FilterChip(
                                    selected = selected,
                                    onClick = { onSetSetupAudience(audience) },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = audienceIconFor(audience),
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    },
                                    label = { Text(audience.shortLabel) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                        selectedLeadingIconColor = MaterialTheme.colorScheme.primary
                                    ),
                                    modifier = Modifier.testTag("setup_audience_${audience.id}")
                                )
                            }
                        }

                        // Compact Mood row
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = 18.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            item {
                                FilterChip(
                                    selected = state.setupMood == null,
                                    onClick = { onSetSetupMood(null) },
                                    label = { Text("Any mood") }
                                )
                            }
                            items(ConversationStyle.entries) { style ->
                                FilterChip(
                                    selected = state.setupMood == style,
                                    onClick = { onSetSetupMood(style) },
                                    label = { Text(style.label) }
                                )
                            }
                        }

                        // Content Type switcher
                        SingleChoiceSegmentedButtonRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp)
                        ) {
                            ContentTypeFilter.entries.forEachIndexed { idx, type ->
                                SegmentedButton(
                                    selected = state.setupType == type,
                                    onClick = { onSetSetupType(type) },
                                    shape = SegmentedButtonDefaults.itemShape(
                                        index = idx,
                                        count = ContentTypeFilter.entries.size
                                    )
                                ) {
                                    Text(type.label)
                                }
                            }
                        }

                        Button(
                            onClick = {
                                onStartDeck(null, state.setupMood, state.setupAudience, state.setupType)
                            },
                            enabled = setupMatchCount > 0,
                            shape = RoundedCornerShape(16.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 18.dp)
                                .testTag("setup_deal_deck_btn")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(20.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Deal $setupMatchCount Cards for ${state.setupAudience.shortLabel}")
                        }
                    }
                }
            }

            // Married Life Direct Access Row (Husband & Wife Affairs!)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onOpenCategory("husband_affairs") }
                            .testTag("shortcut_husband_affairs"),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "MARRIED LIFE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Husband\nAffairs",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .clickable { onOpenCategory("wife_affairs") }
                            .testTag("shortcut_wife_affairs"),
                        shape = RoundedCornerShape(20.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "MARRIED LIFE",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Wife\nAffairs",
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
            }

            // Spotlight Card of the Moment
            if (spotlight != null) {
                item {
                    val isSaved = state.savedMap.containsKey(spotlight.id)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp)
                            .clickable { revealSpotlightInsight = !revealSpotlightInsight }
                            .testTag("spotlight_card"),
                        shape = RoundedCornerShape(24.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "CARD TO START WITH",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    StyleBadge(style = spotlight.style)
                                }
                                Row {
                                    IconButton(
                                        onClick = {
                                            copyConversationText(
                                                context,
                                                "Between Us",
                                                "${spotlight.text}\nFollow-up: ${spotlight.followUp}"
                                            ) { onFeedback("Copied to clipboard") }
                                        }
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.ContentCopy,
                                            contentDescription = "Copy card",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = { onToggleSave(spotlight.id, ItemKind.QUESTION) },
                                        modifier = Modifier.testTag("spotlight_save_btn")
                                    ) {
                                        Icon(
                                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                            contentDescription = "Save card",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    IconButton(
                                        onClick = onRefreshSpotlight,
                                        modifier = Modifier.testTag("spotlight_refresh_btn")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.Refresh,
                                            contentDescription = "Draw another card",
                                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))

                            Text(
                                text = spotlight.text,
                                style = MaterialTheme.typography.displayMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )

                            AnimatedVisibility(visible = revealSpotlightInsight) {
                                Column(modifier = Modifier.padding(top = 14.dp)) {
                                    Text(
                                        text = spotlight.insight,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = "Follow-up: ${spotlight.followUp}",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (revealSpotlightInsight) "Tap to tuck away insight" else "Tap card to peek at insight & follow-up",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Progress Snapshot Row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    StatTile(
                        value = "${state.totalQuestionsDiscussed}",
                        label = "Talked through",
                        accent = MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.weight(1f),
                        onClick = onOpenSaved
                    )
                    StatTile(
                        value = "${state.savedMap.size}",
                        label = "Saved cards",
                        accent = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f),
                        onClick = onOpenSaved
                    )
                    StatTile(
                        value = "${state.customCards.size}",
                        label = "My cards",
                        accent = MaterialTheme.colorScheme.tertiary,
                        modifier = Modifier.weight(1f),
                        onClick = onOpenSaved
                    )
                }
            }

            // Curated Deck Artwork Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(
                        text = "Curated decks for two",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(horizontal = 20.dp)
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        item {
                            FeaturedArtworkDeck(
                                resId = R.drawable.img_deck_romance,
                                eyebrow = "ROMANCE & TRUST",
                                title = "Love Without\nthe Script",
                                subtitle = "Attraction, exes, jealousy & honesty",
                                onClick = { onOpenCategory("romance") }
                            )
                        }
                        item {
                            FeaturedArtworkDeck(
                                resId = R.drawable.img_deck_life,
                                eyebrow = "ZAMBIA • AFRICA • GLOBAL",
                                title = "Everyday Life\n& Real Pressure",
                                subtitle = "Costs, power cuts, rent & community",
                                onClick = { onOpenCategory("society") }
                            )
                        }
                        if (state.prefs.includeMatureTopics) {
                            item {
                                Surface(
                                    modifier = Modifier
                                        .width(240.dp)
                                        .aspectRatio(4f / 3.2f)
                                        .clickable { onOpenCategory("intimacy") },
                                    shape = RoundedCornerShape(22.dp),
                                    color = MaterialTheme.colorScheme.secondary
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .padding(18.dp),
                                        verticalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        Text(
                                            text = "DIRECT & RESPECTFUL",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = Color(0xFFEAB964)
                                        )
                                        Column {
                                            Text(
                                                text = "Intimacy &\nExpectations",
                                                style = MaterialTheme.typography.headlineMedium,
                                                color = Color(0xFFFFFBF6)
                                            )
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "Desire, consent, health & trust",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color(0xFFDDEEE9)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Real-World Research Context Cards
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                        Text(
                            text = "Grounded in real life",
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Text(
                            text = "Themes shaped by current issues across Zambia, Africa & globally",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(state.researchCards) { card ->
                            Surface(
                                modifier = Modifier
                                    .width(276.dp)
                                    .clickable {
                                        if (state.categoryById(card.linkedCategoryId) != null) {
                                            onOpenCategory(card.linkedCategoryId)
                                        } else {
                                            onOpenScenarios(null)
                                        }
                                    },
                                shape = RoundedCornerShape(20.dp),
                                color = MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Text(
                                        text = card.source.uppercase(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = card.theme,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = card.takeaway,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 4,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Text(
                                            text = "Explore topic",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.size(14.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StatTile(
    value: String,
    label: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(
                text = value,
                style = MaterialTheme.typography.displayMedium.copy(fontWeight = FontWeight.SemiBold),
                color = accent
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun FeaturedArtworkDeck(
    resId: Int,
    eyebrow: String,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .width(248.dp)
            .aspectRatio(4f / 3.2f)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(22.dp)
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            EditorialImage(
                resId = resId,
                contentDescription = title.replace("\n", " "),
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            0f to Color(0x281A110E),
                            0.55f to Color(0x701A110E),
                            1f to Color(0xD61A110E)
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = eyebrow,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFEAB964)
                )
                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color(0xFFFFFBF6)
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFFEAE0D6),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
