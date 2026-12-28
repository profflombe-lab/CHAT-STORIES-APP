package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.data.model.ItemKind
import com.example.ui.components.ScenarioDilemmaCard
import com.example.ui.state.BetweenUsUiState
import kotlinx.coroutines.launch
import kotlin.random.Random

@Composable
fun ScenariosScreen(
    state: BetweenUsUiState,
    onSetCategoryFilter: (String?) -> Unit,
    onToggleSave: (String, ItemKind) -> Unit,
    onSaveStances: (String, String?, String?) -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()

    val filteredScenarios = remember(state.allScenarios, state.scenarioCategoryFilter) {
        if (state.scenarioCategoryFilter == null) state.allScenarios
        else state.allScenarios.filter { it.categoryId == state.scenarioCategoryFilter }
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "REAL-LIFE DILEMMAS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = "${filteredScenarios.size} situations to debate",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    FilledTonalButton(
                        onClick = {
                            if (filteredScenarios.isNotEmpty()) {
                                val target = Random.nextInt(filteredScenarios.size)
                                scope.launch { listState.animateScrollToItem(target + 2) }
                            }
                        },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        ),
                        modifier = Modifier.testTag("random_scenario_btn")
                    ) {
                        Icon(Icons.Rounded.Shuffle, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Random")
                    }
                }
            }

            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        FilterChip(
                            selected = state.scenarioCategoryFilter == null,
                            onClick = { onSetCategoryFilter(null) },
                            label = { Text("All (${state.allScenarios.size})") }
                        )
                    }
                    items(state.categories) { cat ->
                        FilterChip(
                            selected = state.scenarioCategoryFilter == cat.id,
                            onClick = { onSetCategoryFilter(cat.id) },
                            label = { Text(cat.shortTitle) }
                        )
                    }
                }
            }

            items(filteredScenarios, key = { it.id }) { scen ->
                val cat = state.categoryById(scen.categoryId)
                val discussed = state.discussedMap[scen.id]
                ScenarioDilemmaCard(
                    scenario = scen,
                    categoryLabel = if (scen.isCustom) "My Card" else cat?.shortTitle ?: "Real life",
                    accent = cat?.accent ?: MaterialTheme.colorScheme.primary,
                    partnerAName = state.prefs.partnerAName,
                    partnerBName = state.prefs.partnerBName,
                    savedStanceA = discussed?.partnerAStance,
                    savedStanceB = discussed?.partnerBStance,
                    isSaved = state.savedMap.containsKey(scen.id),
                    onToggleSave = { onToggleSave(scen.id, ItemKind.SCENARIO) },
                    onSaveStances = { a, b -> onSaveStances(scen.id, a, b) },
                    onCopied = { onFeedback("Copied to clipboard") },
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
