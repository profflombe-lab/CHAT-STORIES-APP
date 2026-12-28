package com.example.ui.screens

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.Folder
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Shield
import androidx.compose.material.icons.outlined.Upload
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.ConversationStyle
import com.example.data.model.ItemKind
import com.example.data.model.SavedFolder
import com.example.data.model.TalkAudience
import com.example.ui.components.AddCustomCardSheet
import com.example.ui.components.EditorialImage
import com.example.ui.components.FolderPickerSheet
import com.example.ui.components.QuestionListCard
import com.example.ui.components.ScenarioDilemmaCard
import com.example.ui.components.StyleBadge
import com.example.ui.state.BetweenUsUiState
import com.example.ui.theme.ThemeMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SavedScreen(
    state: BetweenUsUiState,
    onBack: () -> Unit,
    onSelectFolderFilter: (SavedFolder) -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onMoveToFolder: (String, ItemKind, SavedFolder) -> Unit,
    onToggleDiscussed: (String, ItemKind) -> Unit,
    onSaveStances: (String, String?, String?) -> Unit,
    onAddCustomCard: (ItemKind, String, String, ConversationStyle, TalkAudience) -> Unit,
    onDeleteCustomCard: (String) -> Unit,
    onFeedback: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var folderSheetItem by remember { mutableStateOf<Pair<String, ItemKind>?>(null) }
    var showAddSheet by remember { mutableStateOf(false) }

    val filteredSaved = remember(state.savedOrder, state.savedFolderFilter) {
        if (state.savedFolderFilter == SavedFolder.ALL) state.savedOrder
        else state.savedOrder.filter { it.folder == state.savedFolderFilter.id }
    }
    val savedQuestions = remember(filteredSaved, state.allQuestions) {
        filteredSaved
            .filter { it.kind == ItemKind.QUESTION }
            .mapNotNull { rec -> state.questionById(rec.itemId)?.let { it to rec.folder } }
    }
    val savedScenarios = remember(filteredSaved, state.allScenarios) {
        filteredSaved
            .filter { it.kind == ItemKind.SCENARIO }
            .mapNotNull { rec -> state.scenarioById(rec.itemId)?.let { it to rec.folder } }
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
                title = { Text("Saved & My Cards", style = MaterialTheme.typography.titleLarge) },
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
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showAddSheet = true },
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.testTag("saved_add_card_fab")
            ) {
                Icon(Icons.Outlined.Add, contentDescription = "Add custom card")
            }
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
                        text = { Text("Saved (${state.savedOrder.size})") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("My Cards (${state.customCards.size})") }
                    )
                    Tab(
                        selected = selectedTab == 2,
                        onClick = { selectedTab = 2 },
                        text = { Text("Talked (${discussedQuestions.size})") }
                    )
                }

                if (selectedTab == 0) {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(SavedFolder.entries) { folder ->
                            FilterChip(
                                selected = state.savedFolderFilter == folder,
                                onClick = { onSelectFolderFilter(folder) },
                                leadingIcon = if (folder != SavedFolder.ALL) {
                                    { Icon(Icons.Outlined.Folder, contentDescription = null, modifier = Modifier.size(16.dp)) }
                                } else null,
                                label = { Text(folder.label) },
                                modifier = Modifier.testTag("saved_folder_${folder.id}")
                            )
                        }
                    }
                }

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, top = 8.dp, bottom = 92.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    when (selectedTab) {
                        0 -> {
                            if (savedQuestions.isEmpty() && savedScenarios.isEmpty()) {
                                item {
                                    EmptySavedState(
                                        title = if (state.savedFolderFilter == SavedFolder.ALL)
                                            stringResource(R.string.empty_saved_title)
                                        else "Nothing in ${state.savedFolderFilter.label} yet",
                                        subtitle = "Tap the bookmark icon on any card to organize questions for tonight, the weekend, or group chats."
                                    )
                                }
                            } else {
                                items(savedQuestions, key = { "sq_${it.first.id}" }) { (q, folderId) ->
                                    val folderLabel = SavedFolder.entries.find { it.id == folderId }?.label
                                    QuestionListCard(
                                        question = q,
                                        isSaved = true,
                                        isDiscussed = state.discussedMap.containsKey(q.id),
                                        onToggleSave = { onToggleSave(q.id, ItemKind.QUESTION) },
                                        onToggleDiscussed = { onToggleDiscussed(q.id, ItemKind.QUESTION) },
                                        onCopied = { onFeedback("Copied to clipboard") },
                                        savedFolderLabel = folderLabel,
                                        onMoveFolder = { folderSheetItem = q.id to ItemKind.QUESTION },
                                        categoryLabel = if (q.isCustom) "My Card" else state.categoryById(q.categoryId)?.shortTitle
                                    )
                                }
                                items(savedScenarios, key = { "ss_${it.first.id}" }) { (scen, _) ->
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
                                        onSaveStances = { a, b -> onSaveStances(scen.id, a, b) },
                                        onCopied = { onFeedback("Copied to clipboard") }
                                    )
                                }
                            }
                        }

                        1 -> {
                            if (state.customCards.isEmpty()) {
                                item {
                                    EmptySavedState(
                                        title = "No custom cards yet",
                                        subtitle = "Tap + to write your own honest question or real-life scenario for your decks."
                                    )
                                }
                            } else {
                                items(state.customCards, key = { "cust_${it.id}" }) { card ->
                                    Surface(
                                        shape = RoundedCornerShape(20.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                    ) {
                                        Column(modifier = Modifier.padding(16.dp)) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                horizontalArrangement = Arrangement.SpaceBetween,
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Row(
                                                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    StyleBadge(style = card.style)
                                                    Text(
                                                        text = card.audience.shortLabel,
                                                        style = MaterialTheme.typography.labelMedium,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                                IconButton(onClick = { onDeleteCustomCard(card.id) }) {
                                                    Icon(
                                                        Icons.Outlined.DeleteOutline,
                                                        contentDescription = "Delete custom card",
                                                        tint = MaterialTheme.colorScheme.error,
                                                        modifier = Modifier.size(20.dp)
                                                    )
                                                }
                                            }
                                            Text(
                                                text = card.text,
                                                style = MaterialTheme.typography.headlineSmall,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            if (card.followUp.isNotBlank()) {
                                                Spacer(modifier = Modifier.height(6.dp))
                                                Text(
                                                    text = "Follow-up: ${card.followUp}",
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        else -> {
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
                                        onCopied = { onFeedback("Copied to clipboard") },
                                        categoryLabel = if (q.isCustom) "My Card" else state.categoryById(q.categoryId)?.shortTitle
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    folderSheetItem?.let { (id, kind) ->
        FolderPickerSheet(
            currentFolderId = state.savedMap[id]?.folder,
            onSelectFolder = { folder -> onMoveToFolder(id, kind, folder) },
            onDismiss = { folderSheetItem = null }
        )
    }

    if (showAddSheet) {
        AddCustomCardSheet(
            onSave = onAddCustomCard,
            onDismiss = { showAddSheet = false }
        )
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
    onResetProgress: () -> Unit,
    onBuildBackupJson: () -> String,
    onImportBackupJson: (String) -> Unit,
    onFeedback: (String) -> Unit
) {
    val context = LocalContext.current
    var nameA by remember(state.prefs.partnerAName) { mutableStateOf(state.prefs.partnerAName) }
    var nameB by remember(state.prefs.partnerBName) { mutableStateOf(state.prefs.partnerBName) }
    var showResetDialog by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            runCatching {
                context.contentResolver.openOutputStream(uri)?.use { stream ->
                    stream.write(onBuildBackupJson().toByteArray(Charsets.UTF_8))
                }
                onFeedback("Backup saved")
            }.onFailure {
                onFeedback("Couldn't save backup")
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            runCatching {
                val json = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                if (!json.isNullOrBlank()) {
                    onImportBackupJson(json)
                }
            }.onFailure {
                onFeedback("Couldn't open backup file")
            }
        }
    }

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

                // Backup & Restore (zero-permission Android SAF!)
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
                            Text("Backup & Restore", style = MaterialTheme.typography.titleMedium)
                            Text(
                                text = "Save your folders, custom cards, and discussed history to a JSON file — or restore them anytime.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { exportLauncher.launch("between-us-backup.json") },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("export_backup_btn")
                                ) {
                                    Icon(Icons.Outlined.Upload, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Export")
                                }
                                OutlinedButton(
                                    onClick = { importLauncher.launch(arrayOf("application/json", "text/plain")) },
                                    modifier = Modifier
                                        .weight(1f)
                                        .testTag("import_backup_btn")
                                ) {
                                    Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Import")
                                }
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

                // Conversation Standards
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

                // Research grounding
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
