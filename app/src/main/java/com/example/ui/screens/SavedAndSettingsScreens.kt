package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ItemKind
import com.example.ui.components.EditorialImage
import com.example.ui.components.QuestionListCard
import com.example.ui.components.ScenarioDilemmaCard
import com.example.ui.state.BetweenUsUiState
import com.example.ui.theme.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedScreen(
    state: BetweenUsUiState,
    onBack: () -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onToggleDiscussed: (String, ItemKind) -> Unit,
    onSaveStances: (String, String?, String?) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val savedQuestions = remember(state.savedOrder, state.allQuestions) {
        state.savedOrder
            .filter { it.kind == ItemKind.QUESTION }
            .mapNotNull { state.questionById(it.itemId) }
    }
    val savedScenarios = remember(state.savedOrder, state.allScenarios) {
        state.savedOrder
            .filter { it.kind == ItemKind.SCENARIO }
            .mapNotNull { state.scenarioById(it.itemId) }
    }
    val discussedQuestions = remember(state.discussedOrder, state.allQuestions) {
        state.discussedOrder
            .filter { it.kind == ItemKind.QUESTION }
            .mapNotNull { state.questionById(it.itemId) }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Saved & History", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("saved_back_btn")) {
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
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
            ) {
                PrimaryTabRow(
                    selectedTabIndex = selectedTab,
                    containerColor = MaterialTheme.colorScheme.background
                ) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Saved (${savedQuestions.size + savedScenarios.size})") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Talked (${discussedQuestions.size})") }
                    )
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    if (selectedTab == 0) {
                        if (savedQuestions.isEmpty() && savedScenarios.isEmpty()) {
                            item {
                                EmptySavedState()
                            }
                        } else {
                            items(savedQuestions, key = { "sq_${it.id}" }) { q ->
                                QuestionListCard(
                                    question = q,
                                    isSaved = true,
                                    isDiscussed = state.discussedMap.containsKey(q.id),
                                    onToggleSave = { onToggleSave(q.id, ItemKind.QUESTION) },
                                    onToggleDiscussed = { onToggleDiscussed(q.id, ItemKind.QUESTION) },
                                    categoryLabel = state.categoryById(q.categoryId)?.shortTitle
                                )
                            }
                            items(savedScenarios, key = { "ss_${it.id}" }) { scen ->
                                val cat = state.categoryById(scen.categoryId)
                                val rec = state.discussedMap[scen.id]
                                ScenarioDilemmaCard(
                                    scenario = scen,
                                    categoryLabel = cat?.shortTitle ?: "Real life",
                                    accent = cat?.accent ?: MaterialTheme.colorScheme.primary,
                                    partnerAName = state.prefs.partnerAName,
                                    partnerBName = state.prefs.partnerBName,
                                    savedStanceA = rec?.partnerAStance,
                                    savedStanceB = rec?.partnerBStance,
                                    isSaved = true,
                                    onToggleSave = { onToggleSave(scen.id, ItemKind.SCENARIO) },
                                    onSaveStances = { a, b -> onSaveStances(scen.id, a, b) }
                                )
                            }
                        }
                    } else {
                        if (discussedQuestions.isEmpty()) {
                            item {
                                EmptySavedState(
                                    title = "No conversations logged yet",
                                    subtitle = "Tap Done or Talked on any question card to remember which topics you've explored together."
                                )
                            }
                        } else {
                            items(discussedQuestions, key = { "dq_${it.id}" }) { q ->
                                QuestionListCard(
                                    question = q,
                                    isSaved = state.savedMap.containsKey(q.id),
                                    isDiscussed = true,
                                    onToggleSave = { onToggleSave(q.id, ItemKind.QUESTION) },
                                    onToggleDiscussed = { onToggleDiscussed(q.id, ItemKind.QUESTION) },
                                    categoryLabel = state.categoryById(q.categoryId)?.shortTitle
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptySavedState(
    title: String = stringResource(R.string.empty_saved_title),
    subtitle: String = stringResource(R.string.empty_saved_subtitle)
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 32.dp, horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        EditorialImage(
            resId = R.drawable.img_empty_saved,
            contentDescription = "Stack of cream conversation cards tied with forest green ribbon",
            modifier = Modifier
                .size(180.dp)
                .aspectRatio(1f)
                .clip(RoundedCornerShape(28.dp))
        )
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(6.dp))
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: BetweenUsUiState,
    onBack: () -> Unit,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetIncludeMature: (Boolean) -> Unit,
    onSetPartnerNames: (String, String) -> Unit,
    onResetProgress: () -> Unit
) {
    var nameA by remember(state.prefs.partnerAName) { mutableStateOf(state.prefs.partnerAName) }
    var nameB by remember(state.prefs.partnerBName) { mutableStateOf(state.prefs.partnerBName) }
    var showResetDialog by remember { mutableStateOf(false) }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            TopAppBar(
                title = { Text("Settings & Standards", style = MaterialTheme.typography.titleLarge) },
                navigationIcon = {
                    IconButton(onClick = onBack, modifier = Modifier.testTag("settings_back_btn")) {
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
                contentPadding = PaddingValues(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Appearance
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.theme_section_title),
                                style = MaterialTheme.typography.titleMedium
                            )
                            val options = listOf(
                                ThemeMode.SYSTEM to "Auto",
                                ThemeMode.LIGHT to "Linen",
                                ThemeMode.DARK to "Velvet"
                            )
                            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                                options.forEachIndexed { idx, (mode, label) ->
                                    SegmentedButton(
                                        selected = state.prefs.themeMode == mode,
                                        onClick = { onSetThemeMode(mode) },
                                        shape = SegmentedButtonDefaults.itemShape(
                                            index = idx,
                                            count = options.size
                                        )
                                    ) {
                                        Text(label)
                                    }
                                }
                            }
                        }
                    }
                }

                // Partner Names
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text("Your names at the table", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "Used on turn prompts and blind-pick dilemma polls.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedTextField(
                                    value = nameA,
                                    onValueChange = { nameA = it.take(20) },
                                    label = { Text("First") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedTextField(
                                    value = nameB,
                                    onValueChange = { nameB = it.take(20) },
                                    label = { Text("Second") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                            Button(
                                onClick = { onSetPartnerNames(nameA, nameB) },
                                enabled = nameA != state.prefs.partnerAName || nameB != state.prefs.partnerBName,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Save Names")
                            }
                        }
                    }
                }

                // Content Preferences
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = stringResource(R.string.mature_toggle_title),
                                        style = MaterialTheme.typography.titleMedium
                                    )
                                    Text(
                                        text = stringResource(R.string.mature_toggle_subtitle),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Switch(
                                    checked = state.prefs.includeMatureTopics,
                                    onCheckedChange = onSetIncludeMature,
                                    modifier = Modifier.testTag("mature_topics_switch")
                                )
                            }

                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                            OutlinedButton(
                                onClick = { showResetDialog = true },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("reset_progress_btn"),
                                colors = ButtonDefaults.outlinedButtonColors(
                                    contentColor = MaterialTheme.colorScheme.error
                                )
                            ) {
                                Icon(
                                    Icons.Outlined.DeleteOutline,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(stringResource(R.string.reset_progress_title))
                            }
                        }
                    }
                }

                // Conversation Standards (from Section 18)
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.2f))
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Outlined.Shield,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = stringResource(R.string.content_standards_title),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                            listOf(
                                "Honest, direct questions without promoting manipulation or coercion.",
                                "Consent, safety, and digital privacy treated with full seriousness.",
                                "Balanced viewpoints across genders, cultures, faiths, and backgrounds.",
                                "Mental health handled compassionately — never as personal weakness.",
                                "Personal opinions kept distinct from established facts."
                            ).forEach { rule ->
                                Text(
                                    text = "• $rule",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            }
                        }
                    }
                }

                // Research grounding (from Section 19)
                item {
                    Surface(
                        shape = RoundedCornerShape(22.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(
                                    Icons.Outlined.MenuBook,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Text(
                                    text = "Real-World Themes Informed By",
                                    style = MaterialTheme.typography.titleMedium
                                )
                            }
                            Text(
                                text = "Afrobarometer • World Health Organization • UNICEF • United Nations • World Bank • International Labour Organization",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                text = "Used to surface relevant social, economic, health, and digital topics across Zambia, Africa, and globally without turning conversations into lectures or invented statistics.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("Reset discussed progress?") },
            text = { Text(stringResource(R.string.reset_progress_subtitle)) },
            confirmButton = {
                Button(
                    onClick = {
                        onResetProgress()
                        showResetDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Reset")
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
