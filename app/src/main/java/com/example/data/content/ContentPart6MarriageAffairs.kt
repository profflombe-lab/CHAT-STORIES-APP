package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.data.model.TalkAudience
import com.example.ui.theme.CatForest
import com.example.ui.theme.CatRose

private val husbandOnly = setOf(TalkAudience.HUSBAND)
private val wifeOnly = setOf(TalkAudience.WIFE)

internal fun categoryHusbandAffairs(): ConversationCategory = ConversationCategory(
    id = "husband_affairs",
    order = 15,
    title = "Husband Affairs",
    shortTitle = "For Husband",
    subtitle = "Strictly married-life talk for your husband: money, in-laws, respect, intimacy & home peace.",
    accent = CatForest,
    iconKey = "home",
    audiences = husbandOnly,
    topics = listOf(
        ConversationTopic(
            id = "husband_home_money",
            categoryId = "husband_affairs",
            title = "Home Life, Money & Silent Pressure",
            description = "Joint accounts, financial stress, extended family, chores, job loss, and long-term security.",
            keywords = listOf("husband", "married", "money", "chores", "in-laws", "job loss", "legacy", "respect"),
            audiences = husbandOnly,
            questions = listOf(
                ConversationQuestion(
                    id = "hus_1", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "Should a husband and wife put all their money in one account, or keep separate accounts?",
                    style = ConversationStyle.SERIOUS,
                    insight = "What protects marriage most isn't the account setup — it's full honesty about what comes in and goes out.",
                    followUp = "What if one person earns much more?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_2", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "If your parents criticize me, do you defend me in front of them or handle it privately?",
                    style = ConversationStyle.DIRECT,
                    insight = "Standing united builds emotional safety while letting both sides keep dignity.",
                    followUp = "Has family interference ever caused a fight between us?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_3", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "What is one thing you wish I understood better about the pressure you carry as a husband?",
                    style = ConversationStyle.DEEP,
                    insight = "Many husbands quietly carry provider pressure even when nobody reminds them.",
                    followUp = "How can I make your week easier?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_4", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "Do you think a husband should carry financial stress silently to protect his wife, or share the full numbers?",
                    style = ConversationStyle.DEEP,
                    insight = "Silence may feel protective in the moment, yet surprises damage teamwork far worse.",
                    followUp = "How do you prefer I react when money is tight?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_5", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "Should a husband help with cooking and home chores even after a long day at work?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Both partners deserve real rest time at home — shared effort keeps resentment out.",
                    followUp = "What is a fair way to share responsibilities?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_6", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "How should we handle a situation where one of us wants to give a big loan to a friend?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Deciding together prevents silent stress when repayments stall.",
                    followUp = "Should both of us have veto power?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_7", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "What is a marriage lesson you learned from your parents — something to copy or something to avoid?",
                    style = ConversationStyle.SERIOUS,
                    insight = "We carry home habits into marriage automatically until we pause to inspect them.",
                    followUp = "How does it show up in our home?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_8", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "Should couples stay married only for the sake of the children even if both people are deeply unhappy?",
                    style = ConversationStyle.DEEP,
                    insight = "Children absorb tension in the house more deeply than adults realize.",
                    followUp = "What does a healthy marriage teach kids?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_9", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "When we disagree on how to discipline the children, how do we present a united front?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Quiet unity keeps kids secure and teaches mutual respect between parents.",
                    followUp = "Should we correct each other privately later?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_10", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "How do we handle retirement planning and long-term property so neither of us feels insecure later?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Small steady steps early beat frantic catching up later.",
                    followUp = "Are we saving aggressively enough?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_11", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "If I started a new business or went back to school, what support could you realistically give?",
                    style = ConversationStyle.DIRECT,
                    insight = "Honest expectations keep big dreams from straining the home budget.",
                    followUp = "Would you worry about the schedule or the cost?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_12", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "What is the hardest sacrifice you have made for our family that you feel went unnoticed?",
                    style = ConversationStyle.DEEP,
                    insight = "Naming invisible sacrifices replaces quiet bitterness with real gratitude.",
                    followUp = "I want to hear it and appreciate it.",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_13", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "What does a 'successful home' look like to you beyond just having money and a nice house?",
                    style = ConversationStyle.DEEP,
                    insight = "Peace, laughter, safety, and mutual respect outlast furniture and status.",
                    followUp = "What value comes first in our home?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_14", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "What kind of legacy or reputation do you want our marriage to have in our family?",
                    style = ConversationStyle.DEEP,
                    insight = "Daily consistency shapes the example kids and younger relatives remember.",
                    followUp = "What habit builds that reputation?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_15", topicId = "husband_home_money", categoryId = "husband_affairs",
                    text = "If you had to survive a whole week doing every single chore I do, which day would break you?",
                    style = ConversationStyle.JOKING_REAL,
                    insight = "Light humor opens appreciation for routines we take for granted.",
                    followUp = "Be completely honest!",
                    audiences = husbandOnly
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_hus_1", topicId = "husband_home_money", categoryId = "husband_affairs",
                    title = "Lending Rent Money to a Brother",
                    story = "A husband lends money to his brother without telling his wife, and now rent is short. Both are stressed as month-end approaches.",
                    questions = listOf(
                        "Who is more wrong — the brother for not paying back, or the husband for hiding it?",
                        "How should we decide together on helping relatives?",
                        "What rebuilds trust fast after money secrecy?"
                    ),
                    perspectives = listOf(
                        "Urgent family loyalty is understandable, yet joint bills require joint decisions.",
                        "Honesty before lending avoids double stress later."
                    ),
                    stanceOptionA = "Hiding it hurt more",
                    stanceOptionB = "Not repaying hurt more",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_2", topicId = "husband_home_money", categoryId = "husband_affairs",
                    title = "Eight Months Between Jobs",
                    story = "A husband loses his job and stays home for 8 months while his wife pays for everything. Tension creeps into small conversations.",
                    questions = listOf(
                        "How do we protect mutual respect during long unemployment?",
                        "What helps you keep your confidence during hard months?",
                        "How can roles at home shift fairly temporarily?"
                    ),
                    perspectives = listOf(
                        "A partner's worth is never measured solely by a temporary payslip.",
                        "Teamwork and active effort keep both spirits steady."
                    ),
                    stanceOptionA = "Share home tasks while hunting",
                    stanceOptionB = "Prioritize open money check-ins",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_3", topicId = "husband_home_money", categoryId = "husband_affairs",
                    title = "Unexpected Extended Family Stay",
                    story = "Your extended family wants to stay with us for three months without giving much notice. Neither of you has discussed costs, space, or house rules yet.",
                    questions = listOf(
                        "How do we agree before saying yes?",
                        "What boundaries keep peace in the house?",
                        "How do you honor family while protecting your spouse's rest?"
                    ),
                    perspectives = listOf(
                        "Hospitality matters deeply, and clear timeframes prevent silent burnout.",
                        "Joint agreement before confirming protects both partners."
                    ),
                    stanceOptionA = "Agree on a firm end date first",
                    stanceOptionB = "Help arrange an alternative stay",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_4", topicId = "husband_home_money", categoryId = "husband_affairs",
                    title = "The Hidden Small Purchase",
                    story = "You find out I hid a small purchase because I didn't want a lecture about spending.",
                    questions = listOf(
                        "Would you be upset about the money or the hiding?",
                        "How do we keep money talk judgment-free?",
                        "Should each spouse have small 'no-questions' spending money?"
                    ),
                    perspectives = listOf(
                        "Personal breathing room inside the budget removes the urge to hide.",
                        "Fear of lecturing often causes tiny secrets."
                    ),
                    stanceOptionA = "The hiding bothers me more",
                    stanceOptionB = "Create guilt-free personal budgets",
                    audiences = husbandOnly
                )
            )
        ),
        ConversationTopic(
            id = "husband_love_trust",
            categoryId = "husband_affairs",
            title = "Attraction, Trust, Respect & Laughs",
            description = "Staying close after years, boundaries with coworkers and friends, conflict repair, and playful honesty.",
            keywords = listOf("husband", "trust", "attraction", "coworker", "phone", "vows", "funny", "conflict"),
            audiences = husbandOnly,
            questions = listOf(
                ConversationQuestion(
                    id = "hus_16", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "How do we make sure we stay attracted to each other even when work, bills, and kids take all our energy?",
                    style = ConversationStyle.DIRECT,
                    insight = "Attraction needs protected pockets of rest, curiosity, and affection.",
                    followUp = "When do you feel most wanted by me?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_17", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Is it okay to check each other's phone, or should trust mean privacy at all times?",
                    style = ConversationStyle.DIRECT,
                    insight = "Comfort grows when nothing feels guarded, yet respect avoids snooping.",
                    followUp = "Would you be comfortable leaving your phone unlocked around me?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_18", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "What is one small habit from when we were still dating that you miss the most?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Old warmth rarely disappears — it just gets buried under errands.",
                    followUp = "Can we bring it back this week?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_19", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "What is one thing I do at home that makes you feel deeply respected as a man and husband?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Specific appreciation tells your spouse exactly what lands deepest.",
                    followUp = "What do you wish I did more often?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_20", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Should a husband ever complain about his wife to his mother or sisters?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Spouses forgive each other quickly; relatives often remember the complaint for years.",
                    followUp = "Where should a husband go when he needs advice?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_21", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "When we argue in front of the kids, how should we repair it afterward?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Seeing healthy apologies teaches children that conflict can be repaired safely.",
                    followUp = "Should they see us apologize to each other?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_22", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "How often do you need alone time or time with the boys to feel like yourself again?",
                    style = ConversationStyle.DIRECT,
                    insight = "Restful space makes coming back home feel joyful instead of tense.",
                    followUp = "How can we balance that with family time?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_23", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Be honest: what is one habit of mine that secretly tests your patience, even though you love me?",
                    style = ConversationStyle.JOKING_REAL,
                    insight = "Playful honesty catches tiny annoyances before they become big lectures.",
                    followUp = "Can we laugh about it or fix it?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_24", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Should a husband apologize first even when he thinks he is only 30% wrong, just to keep the peace?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Humility opens healing; fake apologies hide resentment.",
                    followUp = "When does keeping the peace turn into resentment?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_25", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Who takes longer to get ready when we are already late for church or an event?",
                    style = ConversationStyle.FUNNY,
                    insight = "Instant laughs before tackling the heavier questions.",
                    followUp = "Don't lie — give me the honest answer!",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_26", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "When you come home exhausted, do you want 20 minutes of quiet or to vent right away?",
                    style = ConversationStyle.DIRECT,
                    insight = "Knowing each other's decompression style prevents accidental arguments at the door.",
                    followUp = "How can I read your mood better?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_27", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "If we renewed our vows today, what one new promise would you add to them?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Growing couples keep updating how they show love across seasons.",
                    followUp = "Why does that promise matter now?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_28", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "What is one topic we keep postponing because we both know it might turn into an argument?",
                    style = ConversationStyle.DIRECT,
                    insight = "Postponed talks quietly steal closeness.",
                    followUp = "Should we tackle it calmly this weekend?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_29", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Who is more dramatic when they catch a simple flu — you or me?",
                    style = ConversationStyle.FUNNY,
                    insight = "A guaranteed debate with dramatic reenactments.",
                    followUp = "Defend your answer with evidence!",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_30", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "On a scale of 1 to 10, how supported do you feel by me right now — and what moves it up by one point?",
                    style = ConversationStyle.DIRECT,
                    insight = "One point up is always realistic and immediately actionable.",
                    followUp = "I'm listening with an open mind.",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_31", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Be honest: who is the better driver and who gives the most unwanted directions from the passenger seat?",
                    style = ConversationStyle.JOKING_REAL,
                    insight = "Best asked nowhere near a roundabout.",
                    followUp = "Don't blame the traffic!",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_32", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "What is one meal I cook that you secretly love and wish I made twice a week?",
                    style = ConversationStyle.JOKING_REAL,
                    insight = "Zero diplomacy allowed.",
                    followUp = "Pick your real favorite!",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_33", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "Should a husband and wife always sleep in the same bed even after an unresolved argument?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Cooling off briefly helps; punishing with silent nights damages warmth.",
                    followUp = "Do you believe in never going to bed angry?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_34", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "When life feels heavy, what reminds you why you chose to marry me?",
                    style = ConversationStyle.DEEP,
                    insight = "Gratitude anchors tough seasons.",
                    followUp = "Do we say thank you enough?",
                    audiences = husbandOnly
                ),
                ConversationQuestion(
                    id = "hus_35", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    text = "What is one place you still dream of traveling to with me before we get old?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Shared dreams give everyday budgeting a joyful horizon.",
                    followUp = "How soon could we start saving for it?",
                    audiences = husbandOnly
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_hus_5", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    title = "Late-Night Coworker Texts",
                    story = "A female coworker starts texting you late at night about 'work' and drifting into personal problems. It hasn't turned romantic yet, just cozy.",
                    questions = listOf(
                        "Where do you draw the line clearly?",
                        "Would you tell me immediately or handle it quietly?",
                        "How do you keep work friendships respectful?"
                    ),
                    perspectives = listOf(
                        "Small early boundaries prevent major damage later.",
                        "Openness builds immediate trust at home."
                    ),
                    stanceOptionA = "Tell me & keep texts daytime-only",
                    stanceOptionB = "Handle firmly right away",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_6", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    title = "Best Friend Asks You to Lie",
                    story = "Your best friend asks you to cover for him and lie to me about where the two of you went last night.",
                    questions = listOf(
                        "What do you do right then?",
                        "Is brotherhood ever worth risking home peace?",
                        "What does real loyalty in friendship look like?"
                    ),
                    perspectives = listOf(
                        "Real friends never ask you to risk your marriage for their secret.",
                        "Trust at home takes years to build and seconds to break."
                    ),
                    stanceOptionA = "Refuse to lie immediately",
                    stanceOptionB = "Tell him to own his own story",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_7", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    title = "Boys' Trip on Our Anniversary",
                    story = "A friend invites you on a long-planned boys' trip that lands right on our wedding anniversary week.",
                    questions = listOf(
                        "How do you decide?",
                        "How important are milestone dates to you?",
                        "Would celebrating the weekend before feel fair?"
                    ),
                    perspectives = listOf(
                        "Honoring core milestones makes a spouse feel chosen.",
                        "Flexible planning works when both feel genuinely considered."
                    ),
                    stanceOptionA = "Skip trip, protect anniversary",
                    stanceOptionB = "Celebrate big a week early",
                    audiences = husbandOnly
                ),
                ConversationScenario(
                    id = "scen_hus_8", topicId = "husband_love_trust", categoryId = "husband_affairs",
                    title = "Sibling Disrespect at a Gathering",
                    story = "One of your siblings makes a sharp disrespectful remark about me during a family gathering and expects everyone to laugh it off.",
                    questions = listOf(
                        "How do you handle it in that room?",
                        "What does standing by your wife look like there?",
                        "How do you keep family peace without letting disrespect slide?"
                    ),
                    perspectives = listOf(
                        "Calm, unmistakable defense in the moment sets healthy respect forever.",
                        "Silence often gets read as agreement."
                    ),
                    stanceOptionA = "Address it calmly right there",
                    stanceOptionB = "Defend me & talk privately after",
                    audiences = husbandOnly
                )
            )
        )
    )
)

internal fun categoryWifeAffairs(): ConversationCategory = ConversationCategory(
    id = "wife_affairs",
    order = 16,
    title = "Wife Affairs",
    shortTitle = "For Wife",
    subtitle = "Strictly married-life talk for your wife: support, mental load, romance, family & trust.",
    accent = CatRose,
    iconKey = "favorite",
    audiences = wifeOnly,
    topics = listOf(
        ConversationTopic(
            id = "wife_home_support",
            categoryId = "wife_affairs",
            title = "Support, Mental Load & Dreams",
            description = "Feeling seen at home, splitting invisible work, career goals on hold, money honesty, and parenting balance.",
            keywords = listOf("wife", "married", "mental load", "career", "motherhood", "support", "home", "in-laws"),
            audiences = wifeOnly,
            questions = listOf(
                ConversationQuestion(
                    id = "wif_1", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "Should a wife and husband put all their money in one account, or keep separate accounts?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Mutual visibility protects both partners' peace of mind.",
                    followUp = "What feels safest for you?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_2", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "If your parents criticize me, do you defend me in front of them or handle it privately?",
                    style = ConversationStyle.DIRECT,
                    insight = "Protecting your spouse's dignity builds unshakable trust.",
                    followUp = "How do you want us to handle family visits?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_3", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "What is one thing you wish I understood better about the pressure you carry as a wife?",
                    style = ConversationStyle.DEEP,
                    insight = "Wives often carry invisible expectations from both households silently.",
                    followUp = "What kind of support helps you most right now?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_4", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "Should a wife who works full-time still be expected to carry most of the mental load at home?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Remembering lists, appointments, meals, and forms is real cognitive work.",
                    followUp = "What can I take off your plate this week?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_5", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "Do you feel like I notice and appreciate the invisible work you do to keep the house running?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Being noticed lowers exhaustion almost as much as getting help.",
                    followUp = "What task drains you the most?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_6", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "How do you feel about how we split parenting, school runs, and bedtime routines right now?",
                    style = ConversationStyle.DIRECT,
                    insight = "Fairness changes as children grow — regular check-ins keep both energized.",
                    followUp = "What would feel like a real relief?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_7", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "Is there a dream or career goal you put on hold after marriage that you still want to chase?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Marriage should nurture both people's growth, not quietly pause one.",
                    followUp = "How can I help you make room for it?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_8", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "When you feel overwhelmed as a wife, what is the quickest way I can make you feel safe and supported?",
                    style = ConversationStyle.DEEP,
                    insight = "Asking instead of assuming saves so much frustration.",
                    followUp = "Do you want solutions or just a hug and listening?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_9", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "When you are upset with me, do you prefer talking immediately or cooling down first?",
                    style = ConversationStyle.DEEP,
                    insight = "Matching conflict timing prevents chasing or stonewalling.",
                    followUp = "How can I listen better when you are hurt?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_10", topicId = "wife_home_support", categoryId = "wife_affairs",
                    text = "What is one boundary with outside friends or social media that protects our marriage best?",
                    style = ConversationStyle.DIRECT,
                    insight = "Clear agreements keep outside noise out of private joy.",
                    followUp = "Is there anything online that makes you uneasy?",
                    audiences = wifeOnly
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_wif_1", topicId = "wife_home_support", categoryId = "wife_affairs",
                    title = "Sending Grocery Money Home",
                    story = "A wife sends money to her family without telling her husband, and now groceries are tight for the rest of the month.",
                    questions = listOf(
                        "How should couples repair trust around surprise family support?",
                        "What is our rule for helping family without straining our home?",
                        "Should there be a monthly family-giving allowance?"
                    ),
                    perspectives = listOf(
                        "Loving your family deeply and honoring your household budget both matter.",
                        "Transparency removes secrecy and guilt."
                    ),
                    stanceOptionA = "Set an agreed monthly cap",
                    stanceOptionB = "Discuss every large send first",
                    audiences = wifeOnly
                ),
                ConversationScenario(
                    id = "scen_wif_2", topicId = "wife_home_support", categoryId = "wife_affairs",
                    title = "Feeling Invisible After Kids",
                    story = "After having children, everyone who visits asks about the baby and chores — nobody asks how the wife is actually feeling.",
                    questions = listOf(
                        "How do we fix that together at home?",
                        "What do you need more of: words, protected rest time, or hands-on help?",
                        "How can friends and family show up better for mothers?"
                    ),
                    perspectives = listOf(
                        "A wife is still her own full person, not only a caregiver.",
                        "Consistent check-ins and solo breaks restore joy fast."
                    ),
                    stanceOptionA = "Schedule weekly solo rest for her",
                    stanceOptionB = "Protect regular date nights",
                    audiences = wifeOnly
                ),
                ConversationScenario(
                    id = "scen_wif_3", topicId = "wife_home_support", categoryId = "wife_affairs",
                    title = "Friends Fishing for Dirt",
                    story = "During brunch, friends start complaining loudly about their husbands and ask personal questions fishing for dirt about ours.",
                    questions = listOf(
                        "What do you share and what stays strictly private?",
                        "Where is the line between healthy venting and disrespect?",
                        "Who is safe to confide in when you really need counsel?"
                    ),
                    perspectives = listOf(
                        "Trusted neutral wisdom helps; group gossip slowly poisons loyalty.",
                        "Protecting privacy preserves respect when tension passes."
                    ),
                    stanceOptionA = "Keep marriage private from groups",
                    stanceOptionB = "Confide only in one wise mentor",
                    audiences = wifeOnly
                )
            )
        ),
        ConversationTopic(
            id = "wife_romance_fun",
            categoryId = "wife_affairs",
            title = "Romance, Boundaries & Married Laughs",
            description = "Keeping desire alive, feeling pursued, online boundaries, honest humor, and future dreams together.",
            keywords = listOf("wife", "romance", "date night", "boundary", "pursued", "funny", "remote"),
            audiences = wifeOnly,
            questions = listOf(
                ConversationQuestion(
                    id = "wif_11", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "How do we keep romance and desire alive when kids, work, and exhaustion take over?",
                    style = ConversationStyle.DIRECT,
                    insight = "Intimacy grows out of rest, playfulness, and feeling emotionally close all day.",
                    followUp = "What makes you feel most appreciated by me?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_12", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "What is one small moment in our marriage that made you feel deeply proud of us?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Celebrating wins reminds two busy people how strong their team is.",
                    followUp = "Can we plan a quiet night together soon?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_13", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "What makes you feel truly pursued and cherished by me — even after years of marriage?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Thoughtful attention hits deeper than expensive last-minute gifts.",
                    followUp = "Is it surprises, words, or quiet time?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_14", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "If I planned a surprise date night this week, what would make it feel effortless and special for you?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Handling logistics completely gives the gift of real rest.",
                    followUp = "Dinner out, quiet drive, or movie night at home?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_15", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "Be honest: what is one thing I say or do during small disagreements that instantly makes you roll your eyes?",
                    style = ConversationStyle.JOKING_REAL,
                    insight = "Laughing gently at predictable habits softens future arguments.",
                    followUp = "I promise not to get defensive!",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_16", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "Who actually controls the TV remote and the bedroom temperature in this house?",
                    style = ConversationStyle.FUNNY,
                    insight = "The real marriage power balance revealed.",
                    followUp = "Wait — who wins when we disagree?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_17", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "What small daily affection makes you smile in the middle of a stressful weekday?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "A quick check-in text, warm hug, or making tea unasked goes far.",
                    followUp = "How can we do more of it without turning it into a chore?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_18", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "What is one funny memory from our early relationship that still catches you off guard laughing?",
                    style = ConversationStyle.FUNNY,
                    insight = "Re-telling early laughs instantly refreshes connection.",
                    followUp = "Have we gotten wiser or just funnier since then?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_19", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "What does genuine emotional safety look like to you during a season of hard decisions?",
                    style = ConversationStyle.DEEP,
                    insight = "Being heard calmly without mockery or rushing builds deep loyalty.",
                    followUp = "When do you feel most heard by me?",
                    audiences = wifeOnly
                ),
                ConversationQuestion(
                    id = "wif_20", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    text = "If we looked back ten years from now, what adventure together would make you proudest we took?",
                    style = ConversationStyle.DEEP,
                    insight = "Big shared horizons pull daily energy toward joy.",
                    followUp = "What first tiny step gets us closer?",
                    audiences = wifeOnly
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_wif_4", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    title = "Compliments From the Past",
                    story = "A male friend from your past starts regularly complimenting your photos and casually asking how marriage is treating you.",
                    questions = listOf(
                        "How do you handle it cleanly?",
                        "What boundary feels fair to both of us?",
                        "When does politeness turn into leaving a door open?"
                    ),
                    perspectives = listOf(
                        "Shutting subtle flirting down early protects peace and respect.",
                        "Transparency removes unnecessary suspicion."
                    ),
                    stanceOptionA = "Ignore/limit replies & mention it",
                    stanceOptionB = "State clear married boundary politely",
                    audiences = wifeOnly
                ),
                ConversationScenario(
                    id = "scen_wif_5", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    title = "Overbooked Weekend vs. Rest",
                    story = "Every weekend fills up with errands, visits, and favors for extended family — leaving zero quiet evening just for the two of you.",
                    questions = listOf(
                        "How do you say no to loving people to protect your marriage?",
                        "Should one weekend day always be protected?",
                        "Which visits drain you most right now?"
                    ),
                    perspectives = listOf(
                        "Rested couples show up far more generously for everyone else.",
                        "Saying 'not this weekend' kindly is healthy stewardship."
                    ),
                    stanceOptionA = "Protect one quiet evening weekly",
                    stanceOptionB = "Rotate family visits every other week",
                    audiences = wifeOnly
                ),
                ConversationScenario(
                    id = "scen_wif_6", topicId = "wife_romance_fun", categoryId = "wife_affairs",
                    title = "Different Love Languages at Home",
                    story = "Your husband shows love mostly by fixing things and paying bills reliably; you feel loved mostly through warm words, hugs, and unhurried conversation.",
                    questions = listOf(
                        "How do couples learn each other's dialect without keeping score?",
                        "What tiny daily cue reminds both partners what matters most?",
                        "How does gratitude soften unspoken needs?"
                    ),
                    perspectives = listOf(
                        "Honoring the effort already given builds warmth to ask for more.",
                        "Small consistent words bridge big emotional gaps."
                    ),
                    stanceOptionA = "Ask directly for what fills you",
                    stanceOptionB = "Trade one intentional act daily",
                    audiences = wifeOnly
                )
            )
        )
    )
)
