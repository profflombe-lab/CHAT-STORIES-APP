package com.example.data.model

import androidx.compose.ui.graphics.Color
import com.example.ui.theme.StyleCasual
import com.example.ui.theme.StyleControversial
import com.example.ui.theme.StyleDeep
import com.example.ui.theme.StyleDirect
import com.example.ui.theme.StyleFlirty
import com.example.ui.theme.StyleFunny
import com.example.ui.theme.StyleHypothetical
import com.example.ui.theme.StylePersonal
import com.example.ui.theme.StyleRomantic
import com.example.ui.theme.StyleSerious

enum class ConversationStyle(
    val label: String,
    val description: String,
    val accent: Color
) {
    CASUAL("Casual", "Easy openers for relaxed moments", StyleCasual),
    FUNNY("Funny", "Light, honest laughs and mishaps", StyleFunny),
    JOKING_REAL("Joking but Real", "Playful setup with an honest answer", StyleFlirty),
    ROMANTIC("Romantic", "Warmth, affection, and attraction", StyleRomantic),
    FLIRTY("Flirty", "Playful tension and teasing honesty", StyleFlirty),
    DIRECT("Direct", "Unfiltered questions people avoid", StyleDirect),
    DEEP("Deep", "Values, fears, and what drives you", StyleDeep),
    SERIOUS("Serious", "Real decisions and life direction", StyleSerious),
    HYPOTHETICAL("What If", "Imagined situations that reveal truth", StyleHypothetical),
    PERSONAL("Personal", "Stories from real lived experience", StylePersonal),
    CONTROVERSIAL("Debate", "Respectful disagreement on tough issues", StyleControversial)
}

enum class TalkAudience(
    val id: String,
    val label: String,
    val shortLabel: String,
    val description: String
) {
    GENERAL("general", "Anyone", "Anyone", "Open chats for friends, family, or anyone"),
    BOYFRIEND("boyfriend", "Boyfriend", "Boyfriend", "Love, trust, money & future with him"),
    GIRLFRIEND("girlfriend", "Girlfriend", "Girlfriend", "Feelings, plans & real life with her"),
    HUSBAND("husband", "Husband", "Husband", "Married-life talk & home matters for him"),
    WIFE("wife", "Wife", "Wife", "Married-life talk & home matters for her"),
    MALE_FRIEND("male_friend", "Male Friend", "Bro Talk", "Honest hustle, brotherhood & debates"),
    FEMALE_FRIEND("female_friend", "Female Friend", "Sister Talk", "Real dating, life & sisterly advice"),
    NEW_FRIEND("new_friend", "New Friend", "New Friend", "Icebreakers & getting to know someone")
}

enum class ContentTypeFilter(val label: String) {
    ALL("Both"),
    QUESTIONS("Questions"),
    SCENARIOS("Scenarios")
}

enum class SavedFolder(val id: String, val label: String) {
    ALL("all", "All Saved"),
    TONIGHT("tonight", "For Tonight"),
    WEEKEND("weekend", "Weekend Talk"),
    GROUP("group", "Group Chat")
}

enum class ItemKind { QUESTION, SCENARIO }

data class ConversationQuestion(
    val id: String,
    val topicId: String,
    val categoryId: String,
    val text: String,
    val style: ConversationStyle,
    val insight: String,
    val followUp: String,
    val perspectives: List<String> = emptyList(),
    val isMature: Boolean = false,
    val audiences: Set<TalkAudience> = setOf(TalkAudience.GENERAL),
    val isCustom: Boolean = false
)

data class ConversationScenario(
    val id: String,
    val topicId: String,
    val categoryId: String,
    val title: String,
    val story: String,
    val questions: List<String>,
    val perspectives: List<String>,
    val stanceOptionA: String,
    val stanceOptionB: String,
    val isMature: Boolean = false,
    val audiences: Set<TalkAudience> = setOf(TalkAudience.GENERAL),
    val isCustom: Boolean = false
)

data class ConversationTopic(
    val id: String,
    val categoryId: String,
    val title: String,
    val description: String,
    val keywords: List<String>,
    val contextNote: String? = null,
    val contextSource: String? = null,
    val questions: List<ConversationQuestion>,
    val scenarios: List<ConversationScenario>,
    val isMature: Boolean = false,
    val isSensitive: Boolean = false,
    val audiences: Set<TalkAudience> = setOf(TalkAudience.GENERAL)
)

data class ConversationCategory(
    val id: String,
    val order: Int,
    val title: String,
    val shortTitle: String,
    val subtitle: String,
    val accent: Color,
    val iconKey: String,
    val isMature: Boolean = false,
    val isSensitive: Boolean = false,
    val sensitivityBanner: String? = null,
    val topics: List<ConversationTopic>,
    val audiences: Set<TalkAudience> = setOf(TalkAudience.GENERAL)
)

data class SavedItemRecord(
    val itemId: String,
    val kind: ItemKind,
    val savedAt: Long,
    val folder: String = SavedFolder.TONIGHT.id
)

data class DiscussedItemRecord(
    val itemId: String,
    val kind: ItemKind,
    val discussedAt: Long,
    val partnerAStance: String? = null,
    val partnerBStance: String? = null
)

data class CustomCardRecord(
    val id: String,
    val kind: ItemKind,
    val text: String,
    val followUp: String,
    val style: ConversationStyle,
    val audience: TalkAudience,
    val createdAt: Long
)

data class ResearchContextCard(
    val id: String,
    val source: String,
    val theme: String,
    val takeaway: String,
    val linkedCategoryId: String,
    val prompt: String
)
