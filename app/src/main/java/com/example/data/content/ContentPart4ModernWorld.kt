package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.ui.theme.CatIndigo
import com.example.ui.theme.CatSage
import com.example.ui.theme.CatUmber

internal fun categoryMoney(): ConversationCategory = ConversationCategory(
    id = "money",
    order = 10,
    title = "Money & Financial Struggles",
    shortTitle = "Money",
    subtitle = "Debt, gambling, scams, lending, unequal incomes, fake luxury, and financial honesty in love.",
    accent = CatUmber,
    iconKey = "account_balance_wallet",
    topics = listOf(
        ConversationTopic(
            id = "money_habits",
            categoryId = "money",
            title = "Debt, Saving, Betting & Fake Lifestyles",
            description = "Financial discipline, sports betting, investment scams, borrowing traps, and living beyond your means.",
            keywords = listOf("money", "debt", "saving", "gambling", "sports betting", "scam", "luxury", "social media", "investing"),
            contextNote = "Consumer research across African urban youth highlights growing concern over easy mobile loans, sports betting habits, and online 'quick-return' scams.",
            contextSource = "World Bank & regional financial inclusion themes",
            questions = listOf(
                ConversationQuestion(
                    id = "mon_h1", topicId = "money_habits", categoryId = "money",
                    text = "Would you marry someone who is genuinely kind but currently carries serious personal debt?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Medical or education debt differs hugely from gambling, secret loans, or reckless spending habits.",
                    followUp = "What kind of debt would make you pause engagement completely?",
                    perspectives = listOf("Accountability and a payoff plan show character.", "Entering marriage with hidden debt breeds instant mistrust.")
                ),
                ConversationQuestion(
                    id = "mon_h2", topicId = "money_habits", categoryId = "money",
                    text = "Why has sports betting exploded among young people even when almost everyone loses long-term?",
                    style = ConversationStyle.DIRECT,
                    insight = "Economic frustration makes small, instant hope feel addictive — even as rent and food money vanish.",
                    followUp = "Where does casual entertainment turn into a serious habit?",
                    perspectives = listOf("High unemployment fuels chasing quick jackpots.", "Honest support helps break compulsive betting cycles.")
                ),
                ConversationQuestion(
                    id = "mon_h3", topicId = "money_habits", categoryId = "money",
                    text = "Why do so many people pretend to be financially successful online while quietly drowning in debt?",
                    style = ConversationStyle.DEEP,
                    insight = "Borrowed cars, credit cards, and staged cafés trade real peace for likes from strangers.",
                    followUp = "Have you ever bought something just to look like you belonged?",
                    perspectives = listOf("Social pressure rewards status over quiet savings.", "Living modestly builds true wealth silently.")
                ),
                ConversationQuestion(
                    id = "mon_h4", topicId = "money_habits", categoryId = "money",
                    text = "Should couples disclose their exact salaries and debts before deciding to move in or marry?",
                    style = ConversationStyle.DIRECT,
                    insight = "You don't need to merge everything day one — yet hiding major debts or income sets a marriage up for shock.",
                    followUp = "At what stage of dating does asking about debt stop being rude?",
                    perspectives = listOf("Full honesty lets two adults plan realistic futures.", "Timing matters — early dates aren't bank audits.")
                ),
                ConversationQuestion(
                    id = "mon_h5", topicId = "money_habits", categoryId = "money",
                    text = "Would you lend serious money to a friend who has a history of never paying back?",
                    style = ConversationStyle.CASUAL,
                    insight = "Past behavior usually predicts repayment better than heartfelt promises.",
                    followUp = "What's your best polite 'no' line when asked for cash?",
                    perspectives = listOf("Protecting your own budget prevents resentment.", "Giving only what won't hurt you keeps peace intact.")
                ),
                ConversationQuestion(
                    id = "mon_h6", topicId = "money_habits", categoryId = "money",
                    text = "Why do intelligent people still fall for 'double your money fast' investment scams?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Scammers hijack urgency, greed, and trust from friends who got early fake payouts.",
                    followUp = "What instant red flag tells you to walk away?",
                    perspectives = listOf("Guaranteed huge returns with zero risk never exist.", "Financial pressure weakens careful judgment.")
                ),
                ConversationQuestion(
                    id = "mon_h7", topicId = "money_habits", categoryId = "money",
                    text = "What's the funniest impulsive purchase you made that you immediately regretted?",
                    style = ConversationStyle.FUNNY,
                    insight = "Fancy kitchen gadgets used once, shoes that hurt immediately, or late-night online deliveries.",
                    followUp = "Do you still own it or did you pretend it disappeared?",
                    perspectives = listOf("Small mistakes teach mindful spending humorously.", "Most people have at least one silly receipt.")
                ),
                ConversationQuestion(
                    id = "mon_h8", topicId = "money_habits", categoryId = "money",
                    text = "If you received a sudden windfall equal to a full year's pay today, what's the very first move?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "How someone answers — debt, savings, land, family, or celebration — reveals their deepest money mindset.",
                    followUp = "Would you tell your whole family about it?",
                    perspectives = listOf("Quiet planning stretches sudden money far.", "Joyful small rewards stop deprivation rebounds.")
                ),
                ConversationQuestion(
                    id = "mon_h9", topicId = "money_habits", categoryId = "money",
                    text = "Did growing up around scarcity or comfort shape how anxious you feel about money today?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Some hoard from fear; others spend fast to prove they've escaped poverty.",
                    followUp = "What unhealthy money habit did you have to unlearn?",
                    perspectives = listOf("Self-awareness breaks inherited money stress.", "Talking kindly about money beats hiding fear.")
                ),
                ConversationQuestion(
                    id = "mon_h10", topicId = "money_habits", categoryId = "money",
                    text = "What small, unglamorous financial goal would make us feel deeply peaceful together?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Zero consumer debt, six months of rent saved, a small plot of land, or never panicking over bills.",
                    followUp = "Do you feel calmer dreaming big or steadily building step by step?",
                    perspectives = listOf("Shared security creates quiet romance.", "Peace beats luxury displays every time.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mon_1", topicId = "money_habits", categoryId = "money",
                    title = "The Rent Money Bet",
                    story = "You find out your partner quietly placed part of the household rent money on a 'sure' weekend football accumulator hoping to double it — and lost everything.",
                    questions = listOf(
                        "Is betting essential bill money a trust violation or a mistake?",
                        "How should the couple address the habit realistically?",
                        "Would you temporarily manage joint bills alone?"
                    ),
                    perspectives = listOf(
                        "Betting essential shelter money puts the entire household in danger.",
                        "Addiction needs firm accountability plus professional support."
                    ),
                    stanceOptionA = "Separate bill control & get help",
                    stanceOptionB = "Pause relationship over broken trust"
                ),
                ConversationScenario(
                    id = "scen_mon_2", topicId = "money_habits", categoryId = "money",
                    title = "The Luxury Lifestyle Trap",
                    story = "A couple lives nicely on a steady salary, yet one partner pushes hard for a flashy car loan and pricey restaurant nights just to match friends on Instagram.",
                    questions = listOf(
                        "How do couples resist peer lifestyle pressure?",
                        "Should one partner calmly refuse unsustainable loans?",
                        "Why does impressing strangers cost so much peace?"
                    ),
                    perspectives = listOf(
                        "Delayed gratification builds real long-term freedom.",
                        "Honest budget talks prevent constant month-end fighting."
                    ),
                    stanceOptionA = "Refuse loans & live below means",
                    stanceOptionB = "Agree on one fun splurge budget"
                ),
                ConversationScenario(
                    id = "scen_mon_3", topicId = "money_habits", categoryId = "money",
                    title = "The 'Guaranteed Return' Uncle",
                    story = "A respected relative begs you to put your savings into a shiny online platform promising 40% profit every month — insisting everyone at church joined.",
                    questions = listOf(
                        "How do you decline respectfully without calling him foolish?",
                        "Why do trusted community ties accelerate scams?",
                        "What basic rule protects hard-earned savings?"
                    ),
                    perspectives = listOf(
                        "Polite boundaries keep family peace and bank balances safe.",
                        "Never invest money you can't afford to lose in unverified schemes."
                    ),
                    stanceOptionA = "Politely say no & warn gently",
                    stanceOptionB = "Decline quietly without debate"
                )
            )
        ),
        ConversationTopic(
            id = "money_couples",
            categoryId = "money",
            title = "Financial Expectations, Fairness & Power",
            description = "Unequal incomes, supporting each other's relatives, secret purchases, and navigating hard economic seasons.",
            keywords = listOf("unequal income", "financial secrets", "support", "budget", "partnership", "bills", "disagreements"),
            questions = listOf(
                ConversationQuestion(
                    id = "mon_c1", topicId = "money_couples", categoryId = "money",
                    text = "When two partners earn very different salaries, is splitting bills 50/50 fair — or should it be proportional?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Proportional splitting keeps the lower earner from drowning while the higher earner saves effortlessly.",
                    followUp = "Does proportional contribution feel like real teamwork to you?",
                    perspectives = listOf("Percentage splits share effort equally.", "Some prefer fixed bill categories based on comfort.")
                ),
                ConversationQuestion(
                    id = "mon_c2", topicId = "money_couples", categoryId = "money",
                    text = "Above what purchase amount should partners check in with each other before spending?",
                    style = ConversationStyle.CASUAL,
                    insight = "A simple agreed threshold stops both micromanaging and shocking surprises.",
                    followUp = "Does checking in feel respectful or controlling?",
                    perspectives = listOf("Small personal money preserves independence.", "Big spending affects shared security.")
                ),
                ConversationQuestion(
                    id = "mon_c3", topicId = "money_couples", categoryId = "money",
                    text = "Can financial dishonesty hurt trust just as badly as romantic cheating?",
                    style = ConversationStyle.DEEP,
                    insight = "Yes — discovering secret loans, gambling, or hidden salaries shatters safety inside the home.",
                    followUp = "Which hurts worse: hiding debt or hiding extra money?",
                    perspectives = listOf("Deception breaks trust in any lane.", "Money secrets affect your roof and future directly.")
                ),
                ConversationQuestion(
                    id = "mon_c4", topicId = "money_couples", categoryId = "money",
                    text = "Should a wealthier partner ever expect gratitude or obedience just because they pay more bills?",
                    style = ConversationStyle.DIRECT,
                    insight = "Using money to control arguments turns partnership into an employer-employee deal.",
                    followUp = "How do you keep respect completely equal when incomes aren't?",
                    perspectives = listOf("Care shouldn't come with hidden power strings.", "Mutual contribution includes far more than cash.")
                ),
                ConversationQuestion(
                    id = "mon_c5", topicId = "money_couples", categoryId = "money",
                    text = "How much should a couple spend helping each side's relatives before discussing it together?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Setting an agreed 'family giving' line protects both sides' parents without draining joint plans.",
                    followUp = "What if one family asks far more often than the other?",
                    perspectives = listOf("Fair planning prevents quiet resentment between in-laws.", "Compassion still leaves room for real emergencies.")
                ),
                ConversationQuestion(
                    id = "mon_c6", topicId = "money_couples", categoryId = "money",
                    text = "Why do arguments about money almost never stay just about numbers?",
                    style = ConversationStyle.DEEP,
                    insight = "Underneath every budget fight sits fear, pride, safety, freedom, or wanting to feel valued.",
                    followUp = "What does money represent most deeply to you — freedom, safety, or fun?",
                    perspectives = listOf("Understanding the emotion behind spending calms fights fast.", "Savers and spenders balance each other when both feel heard.")
                ),
                ConversationQuestion(
                    id = "mon_c7", topicId = "money_couples", categoryId = "money",
                    text = "Would you rather have a super strict saver partner or a spontaneous spender who loves memories?",
                    style = ConversationStyle.FUNNY,
                    insight = "Two spenders panic at month-end; two extreme savers forget to enjoy living.",
                    followUp = "Which one are you honestly — and who keeps you grounded?",
                    perspectives = listOf("Balance builds both savings and joy.", "Honesty about habits beats pretending.")
                ),
                ConversationQuestion(
                    id = "mon_c8", topicId = "money_couples", categoryId = "money",
                    text = "If you lost your income tomorrow, could you rely honestly on your partner without feeling ashamed?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "True partnership swaps who leans and who carries without scorekeeping.",
                    followUp = "What makes accepting help feel so uncomfortable?",
                    perspectives = listOf("Seasons reverse over a lifetime together.", "Vulnerability in lean times tests real loyalty.")
                ),
                ConversationQuestion(
                    id = "mon_c9", topicId = "money_couples", categoryId = "money",
                    text = "What's the best cheap date you've ever had that beat an expensive restaurant?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Street food sunset, cooking together, long evening walk, or coffee and deep laughs.",
                    followUp = "What makes a night feel unforgettable to you without spending much?",
                    perspectives = listOf("Creativity and presence beat big bills.", "Effort matters more than price tags.")
                ),
                ConversationQuestion(
                    id = "mon_c10", topicId = "money_couples", categoryId = "money",
                    text = "What's the best money lesson you learned the hard way before today?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Every adult eventually realizes nobody saves you except consistent small habits.",
                    followUp = "What habit are you quietly proud of building now?",
                    perspectives = listOf("Small consistent savings compound quietly.", "Learning early beats learning at 50.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mon_c1", topicId = "money_couples", categoryId = "money",
                    title = "The 50/50 Squeeze",
                    story = "A man earns three times his partner's salary yet insists on splitting rent in an expensive neighborhood 50/50. She runs broke every single month while he saves comfortably.",
                    questions = listOf(
                        "Is strict 50/50 fair when lifestyle choices match the higher earner's budget?",
                        "Should they downgrade rent or split proportionally?",
                        "How does financial strain quietly affect romance?"
                    ),
                    perspectives = listOf(
                        "Proportional splits keep both partners able to breathe and save.",
                        "Living within the smaller earner's comfort prevents hidden resentment."
                    ),
                    stanceOptionA = "Split proportionally by income",
                    stanceOptionB = "Move to a cheaper place"
                ),
                ConversationScenario(
                    id = "scen_mon_c2", topicId = "money_couples", categoryId = "money",
                    title = "The Hidden Family Loan",
                    story = "Using joint savings meant for a house deposit, one spouse secretly sends a big loan to a sibling without mentioning it until the bank alert shows up.",
                    questions = listOf(
                        "Does urgency ever justify taking joint savings secretly?",
                        "How can they recover trust around family emergencies?",
                        "Should joint accounts require dual approval?"
                    ),
                    perspectives = listOf(
                        "Unilateral use of joint savings damages partnership deeply.",
                        "Compassionate family help works when agreed openly first."
                    ),
                    stanceOptionA = "Require joint approval always",
                    stanceOptionB = "Create capped separate family funds"
                ),
                ConversationScenario(
                    id = "scen_mon_c3", topicId = "money_couples", categoryId = "money",
                    title = "The Saver vs. The Enjoyer",
                    story = "One partner wants to save almost every kwacha/dollar for land and retirement. The other grew up seeing people work hard and pass young, and wants to travel and enjoy life now.",
                    questions = listOf(
                        "How do opposites balance today's joy against tomorrow's safety?",
                        "Is saving excessively its own form of anxiety?",
                        "What monthly split feels healthiest?"
                    ),
                    perspectives = listOf(
                        "Security frees the mind from panic.",
                        "Memories and health matter today, not just at sixty."
                    ),
                    stanceOptionA = "Automate savings, enjoy the rest",
                    stanceOptionB = "Prioritize big goal first for 2 years"
                )
            )
        )
    )
)

internal fun categorySocialMedia(): ConversationCategory = ConversationCategory(
    id = "social_media",
    order = 11,
    title = "Social Media & Modern Tech",
    shortTitle = "Tech & Social",
    subtitle = "Phone privacy, online dating, catfishing, fake lifestyles, AI jobs, deepfakes, and digital trust.",
    accent = CatIndigo,
    iconKey = "smartphone",
    topics = listOf(
        ConversationTopic(
            id = "tech_relationships",
            categoryId = "social_media",
            title = "Phones, Privacy & Social Media in Relationships",
            description = "Checking partners' phones, posting openly, validation, online jealousy, catfishing, and private screenshots.",
            keywords = listOf("social media", "phone", "privacy", "online dating", "catfishing", "validation", "jealousy", "provocative", "screenshots"),
            questions = listOf(
                ConversationQuestion(
                    id = "soc_r1", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Is checking your partner's phone a violation of privacy, or fair transparency in a relationship?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Going through phones secretly already signals trust is cracked — yet total secrecy with panic locks fuels suspicion too.",
                    followUp = "If your partner handed you their unlocked phone tonight, would you even look?",
                    perspectives = listOf("Respecting privacy protects adult dignity.", "Transparency helps rebuild trust after betrayal.")
                ),
                ConversationQuestion(
                    id = "soc_r2", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Would you date someone who constantly posts provocative photos or flirts in the comments for validation?",
                    style = ConversationStyle.DIRECT,
                    insight = "Confidence and seeking outside romantic attention feel very different depending on personal boundaries.",
                    followUp = "Where is the line between self-expression and disrespecting a relationship?",
                    perspectives = listOf("People own their bodies and style choices.", "Compatibility means matching comfort levels around public attention.")
                ),
                ConversationQuestion(
                    id = "soc_r3", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Can social media quietly destroy an otherwise healthy couple?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Comparing behind-the-scenes reality to strangers' curated highlight reels breeds constant dissatisfaction.",
                    followUp = "Do private relationships actually last longer than loudly posted ones?",
                    perspectives = listOf("Constant audience invites gossip and jealousy.", "Light sharing is harmless when real life stays primary.")
                ),
                ConversationQuestion(
                    id = "soc_r4", topicId = "tech_relationships", categoryId = "social_media",
                    text = "If someone leaks private chats or intimate pictures after a breakup, how seriously should society punish it?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Sharing private conversations or images without consent is abuse of trust and often illegal — never harmless payback.",
                    followUp = "Why do people forward leaked chats instead of deleting them?",
                    perspectives = listOf("Accountability belongs strictly on the person violating privacy.", "Protecting digital dignity protects everyone.")
                ),
                ConversationQuestion(
                    id = "soc_r5", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Why do people get hooked on checking likes, views, and WhatsApp statuses every ten minutes?",
                    style = ConversationStyle.DEEP,
                    insight = "Variable rewards trigger little hits of dopamine — making quiet boredom feel oddly uncomfortable.",
                    followUp = "How many hours a day honestly slip into scrolling?",
                    perspectives = listOf("Noticeable habits can be dialed back intentionally.", "Apps are engineered to keep eyes glued.")
                ),
                ConversationQuestion(
                    id = "soc_r6", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Should a committed partner ever hide their relationship completely online ('soft launch' forever)?",
                    style = ConversationStyle.DIRECT,
                    insight = "Privacy is healthy; actively pretending to be single to keep DMs open is another story.",
                    followUp = "What distinguishes protecting privacy from hiding someone?",
                    perspectives = listOf("Real-life family knowing matters far more than Instagram.", "Intent behind privacy reveals everything.")
                ),
                ConversationQuestion(
                    id = "soc_r7", topicId = "tech_relationships", categoryId = "social_media",
                    text = "What's the funniest online dating or catfish moment you've ever heard of?",
                    style = ConversationStyle.FUNNY,
                    insight = "Heavy filters, borrowed locations, and showing up looking like the cousin of the profile picture.",
                    followUp = "Would you stay polite through coffee or flee immediately?",
                    perspectives = listOf("Humor softens modern dating surprises.", "Honesty online saves everyone's afternoon.")
                ),
                ConversationQuestion(
                    id = "soc_r8", topicId = "tech_relationships", categoryId = "social_media",
                    text = "If I accidentally sent you a mushy romantic text meant for someone else — wait, what would you actually do if it happened the other way?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Instant stomach drop, scrambling for delete, praying they weren't already staring at the screen.",
                    followUp = "Would you ever recover from 'This message was deleted'?",
                    perspectives = listOf("Laughing off honest blunders beats overthinking.", "Pattern matters far more than one typo.")
                ),
                ConversationQuestion(
                    id = "soc_r9", topicId = "tech_relationships", categoryId = "social_media",
                    text = "Do you think texting constantly all day builds closeness — or kills mystery and real conversation?",
                    style = ConversationStyle.CASUAL,
                    insight = "Non-stop updates can leave couples staring at dinner with nothing left to talk about.",
                    followUp = "Calls, voice notes, or texting — what makes you feel closest?",
                    perspectives = listOf("Little check-ins feel warm during busy days.", "Saving stories for face-to-face makes evenings spark.")
                ),
                ConversationQuestion(
                    id = "soc_r10", topicId = "tech_relationships", categoryId = "social_media",
                    text = "What's the sweetest low-key online gesture someone ever did for you?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Sending a song that reminded them of you, remembering a small milestone, or defending your name quietly.",
                    followUp = "Does small private attention beat big public captions?",
                    perspectives = listOf("Thoughtfulness beats performative posts.", "Being cherished offline makes online noise irrelevant.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_soc_1", topicId = "tech_relationships", categoryId = "social_media",
                    title = "The Locked Screen & Deleted Chat",
                    story = "Whenever your partner's phone rings at night, they turn it face down, walk outside, and suddenly changed their passcode after a year of openness. When asked, they call you controlling.",
                    questions = listOf(
                        "Is sudden secrecy different from normal privacy?",
                        "Should you confront with calm curiosity or inspect secretly?",
                        "How can couples agree on healthy phone transparency?"
                    ),
                    perspectives = listOf(
                        "Sudden behavioral changes understandably raise questions.",
                        "Healthy honesty answers concerns calmly rather than attacking."
                    ),
                    stanceOptionA = "Ask calmly for direct honesty",
                    stanceOptionB = "Pause trust & observe pattern"
                ),
                ConversationScenario(
                    id = "scen_soc_2", topicId = "tech_relationships", categoryId = "social_media",
                    title = "The Viral Screenshot",
                    story = "A couple has an ugly argument over WhatsApp. Furious, one posts cropped screenshots of the private messages to social media for strangers to judge.",
                    questions = listOf(
                        "Can a relationship ever recover after public humiliation online?",
                        "Why do strangers' comments rarely solve private problems?",
                        "What digital respect rules should couples agree on early?"
                    ),
                    perspectives = listOf(
                        "Inviting thousands of strangers into a fight burns dignity permanently.",
                        "Accountability belongs offline with trusted counsel or therapy."
                    ),
                    stanceOptionA = "Hard to recover — broken respect",
                    stanceOptionB = "Only with sincere public apology"
                ),
                ConversationScenario(
                    id = "scen_soc_3", topicId = "tech_relationships", categoryId = "social_media",
                    title = "Online Validation",
                    story = "One partner gets dozens of flirty DMs every week and replies lightly to keep followers engaged because they're growing an influencer page. The other partner feels uneasy watching it.",
                    questions = listOf(
                        "Where does brand building stop and disrespectful flirting start?",
                        "How should couples support online careers with clear lines?",
                        "Is insecurity always unfair here?"
                    ),
                    perspectives = listOf(
                        "Professional engagement doesn't require flirting back.",
                        "Clear shared rules keep ambition from undermining love."
                    ),
                    stanceOptionA = "Keep DMs strictly professional",
                    stanceOptionB = "Trust them unless lines cross"
                )
            )
        ),
        ConversationTopic(
            id = "tech_ai_future",
            categoryId = "social_media",
            title = "AI, Jobs, Deepfakes & Digital Reputation",
            description = "How AI changes employment, non-consensual deepfake images, online scams, cyberbullying, and internet overload.",
            keywords = listOf("ai", "employment", "deepfakes", "scams", "cyberbullying", "reputation", "addiction", "future"),
            contextNote = "UN and ILO analyses emphasize that AI is reshaping entry-level jobs rapidly while raising urgent ethical issues around deepfakes, consent, and digital literacy.",
            contextSource = "ILO & United Nations digital transition themes",
            questions = listOf(
                ConversationQuestion(
                    id = "soc_a1", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "Which jobs around us feel safest from AI — and which ones are about to shrink fast?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Repetitive digital tasks are shifting fastest; hands-on trades, empathy, healthcare, and judgment remain deeply human.",
                    followUp = "Are you actively learning new skills to stay ahead of change?",
                    perspectives = listOf("AI amplifies people who adapt early.", "New industries emerge even as old tasks automate.")
                ),
                ConversationQuestion(
                    id = "soc_a2", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "How scary is it that fake AI-generated intimate images can be made of innocent people in seconds?",
                    style = ConversationStyle.DIRECT,
                    insight = "Non-consensual deepfakes violate dignity and reputation severely — laws and social shaming must target creators, never victims.",
                    followUp = "Should social platforms face strict penalties for failing to remove them?",
                    perspectives = listOf("Digital consent needs modern legal protection.", "Media literacy helps people question suspicious content fast.")
                ),
                ConversationQuestion(
                    id = "soc_a3", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "Is cyberbullying actually crueler than schoolyard bullying because it never stops at the front door?",
                    style = ConversationStyle.DEEP,
                    insight = "Screenshots follow people to bed, jobs, and family phones years later.",
                    followUp = "Why do people say things online they'd never dare say face to face?",
                    perspectives = listOf("Anonymity removes empathy briefly.", "Mute, block, and real support protect mental health.")
                ),
                ConversationQuestion(
                    id = "soc_a4", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "Could you go a full weekend without social media — zero scrolling, zero statuses — without feeling restless?",
                    style = ConversationStyle.CASUAL,
                    insight = "Most people grab their phone out of muscle memory inside the first twenty minutes.",
                    followUp = "What hobby would fill those quiet hours?",
                    perspectives = listOf("Short digital fasts clear anxiety rapidly.", "Connection is great when it stays intentional.")
                ),
                ConversationQuestion(
                    id = "soc_a5", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "Would you ever trust an online romance with someone you've never video-called or met in person?",
                    style = ConversationStyle.DIRECT,
                    insight = "Scammers thrive on patience, sob stories, and avoiding live video.",
                    followUp = "Have you or a friend ever narrowly avoided a scam?",
                    perspectives = listOf("Long-distance starts online often now, yet verification protects safety.", "Never wire money to someone you haven't truly met.")
                ),
                ConversationQuestion(
                    id = "soc_a6", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "If a silly joke you posted at 17 resurfaced during a big interview at 30, should it ruin your career?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Holding people accountable for genuine harm differs from refusing to let anyone outgrow teenage foolishness.",
                    followUp = "Do we leave enough room online for real growth?",
                    perspectives = listOf("Digital footprints last far longer than memories.", "Context and sincere change matter.")
                ),
                ConversationQuestion(
                    id = "soc_a7", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "What's the funniest useless thing you've asked technology or AI to help you write?",
                    style = ConversationStyle.FUNNY,
                    insight = "Polite emails to annoying coworkers, apologizing without apologizing, or decoding weird texts.",
                    followUp = "Does it ever feel weirdly human when it's too polite?",
                    perspectives = listOf("Smart tools save time on boring drafts.", "Real human warmth still can't be copied.")
                ),
                ConversationQuestion(
                    id = "soc_a8", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "If a clone could read all your chats and text your friends as you, how long before they noticed?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Your humor, typos, timing, and weird catchphrases give you away quickly to real friends.",
                    followUp = "What phrase would instantly prove it's really you?",
                    perspectives = listOf("Real relationships carry irreplaceable nuance.", "Authentic imperfections charm people.")
                ),
                ConversationQuestion(
                    id = "soc_a9", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "Has comparing yourself online ever stolen joy from a real milestone you worked hard to reach?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Someone always looks richer, fitter, or further ahead when algorithms push the top 1%.",
                    followUp = "What grounded you back into gratitude?",
                    perspectives = listOf("Running your own lane protects peace.", "Unfollowing triggers is quiet self-care.")
                ),
                ConversationQuestion(
                    id = "soc_a10", topicId = "tech_ai_future", categoryId = "social_media",
                    text = "What real offline moment do you wish nobody ever felt pressured to film?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Weddings, quiet grief, sincere charity, and genuine laughter feel richer experienced than recorded.",
                    followUp = "When do you put your phone face-down automatically?",
                    perspectives = listOf("Full presence is rare and deeply attractive.", "Living memories beats collecting clips.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_soc_a1", topicId = "tech_ai_future", categoryId = "social_media",
                    title = "The Fake Intimate Image",
                    story = "Someone creates and circulates a realistic AI-edited intimate photo of a young woman on campus to punish her for turning them down. Whispers spread instantly.",
                    questions = listOf(
                        "Why should friends speak out immediately to defend her truth?",
                        "What legal and platform protections are urgently needed?",
                        "How can communities stop blaming or mocking targets of deepfakes?"
                    ),
                    perspectives = listOf(
                        "Creating non-consensual synthetic images is serious digital abuse.",
                        "Zero tolerance for forwarding stops fake harm from spreading."
                    ),
                    stanceOptionA = "Report & support her publicly",
                    stanceOptionB = "Help collect proof for legal action"
                ),
                ConversationScenario(
                    id = "scen_soc_a2", topicId = "tech_ai_future", categoryId = "social_media",
                    title = "Replaced by Automation",
                    story = "An administrative worker's company announces AI tools will cut their team in half within a year. They're terrified about paying rent and feel too old to retrain.",
                    questions = listOf(
                        "Should employers fund retraining instead of sudden layoffs?",
                        "How does someone build fresh confidence starting over mid-career?",
                        "Which human strengths remain hardest to replace?"
                    ),
                    perspectives = listOf(
                        "Adapting step by step keeps skills relevant.",
                        "People deserve humane transitions, not instant replacement."
                    ),
                    stanceOptionA = "Retrain immediately into new tools",
                    stanceOptionB = "Pivot toward hands-on human roles"
                ),
                ConversationScenario(
                    id = "scen_soc_a3", topicId = "tech_ai_future", categoryId = "social_media",
                    title = "The Too-Perfect Online Partner",
                    story = "Your sibling falls hard for someone online who texts sweet poems daily, avoids live video due to 'camera trouble,' and suddenly asks for emergency hospital money.",
                    questions = listOf(
                        "How do you warn someone in love without making them defensive?",
                        "What instant verification checks reveal scams?",
                        "Why do emotional scammers target lonely moments?"
                    ),
                    perspectives = listOf(
                        "Warm curiosity works better than mocking someone's hope.",
                        "Firm rules protect money from manipulation."
                    ),
                    stanceOptionA = "Show proof calmly & block requests",
                    stanceOptionB = "Ask questions until they see gaps"
                )
            )
        )
    )
)

internal fun categoryMentalHealth(): ConversationCategory = ConversationCategory(
    id = "mental_health",
    order = 12,
    title = "Mental Health & Struggles",
    shortTitle = "Mental Health",
    subtitle = "Burnout, loneliness, anxiety, grief, rejection, self-esteem, and asking for real support.",
    accent = CatSage,
    iconKey = "spa",
    isSensitive = true,
    sensitivityBanner = "Mental health conditions are real health experiences — never personal weakness. Be gentle and listen well.",
    topics = listOf(
        ConversationTopic(
            id = "mental_wellbeing",
            categoryId = "mental_health",
            title = "Stress, Burnout, Anxiety & Silent Exhaustion",
            description = "Emotional overwhelm, unemployment stress, fear of failure, low self-esteem, and seeking professional help.",
            keywords = listOf("mental health", "burnout", "anxiety", "depression", "stress", "therapy", "exhaustion", "fear of failure"),
            contextNote = "The World Health Organization highlights depression and anxiety among the leading causes of hardship for young adults worldwide — yet stigma still delays care.",
            contextSource = "World Health Organization — Global mental health themes",
            isSensitive = true,
            questions = listOf(
                ConversationQuestion(
                    id = "menh_1", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "What does burnout actually feel like in your body before your brain finally admits you're exhausted?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Brain fog, snapping at loved ones, heavy sleep, and caring about nothing anymore often arrive before breakdown.",
                    followUp = "What helps you genuinely recover instead of just scrolling tired?",
                    perspectives = listOf("Rest isn't laziness; it's maintenance.", "Listening early prevents long exhaustion.")
                ),
                ConversationQuestion(
                    id = "menh_2", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "Why do people still act ashamed to see a therapist or counsellor — yet proudly see a doctor for a broken arm?",
                    style = ConversationStyle.DIRECT,
                    insight = "Stigma treats invisible pain like weak willpower instead of health.",
                    followUp = "What would make seeking help feel totally normal in your circle?",
                    perspectives = listOf("Professional support gives practical tools, not judgment.", "Faith, family, and medical care can work together respectfully.")
                ),
                ConversationQuestion(
                    id = "menh_3", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "How badly does long unemployment affect self-esteem and hope, beyond just an empty wallet?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Unanswered applications erode confidence quietly — daily structure and loving support matter hugely.",
                    followUp = "How can friends encourage someone job-hunting without giving cliché advice?",
                    perspectives = listOf("Your worth never drops just because a market is tight.", "Checking in with action — like reviewing a CV — beats empty pep talks.")
                ),
                ConversationQuestion(
                    id = "menh_4", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "When anxiety hits at 2 AM, what thought loops around your head loudest?",
                    style = ConversationStyle.DEEP,
                    insight = "Problems always feel twice as catastrophic in the dark without sleep.",
                    followUp = "Does writing it down or talking aloud shrink it for you?",
                    perspectives = listOf("Naming worries loosens their grip.", "Shared honesty reminds people they aren't uniquely broken.")
                ),
                ConversationQuestion(
                    id = "menh_5", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "Is 'pushing through everything without complaining' actually strength — or delayed collapse?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Resilience helps through short storms; chronic suppression leaks out as illness, anger, or numbness.",
                    followUp = "Where did you learn how to handle heavy stress?",
                    perspectives = listOf("Perseverance carries us forward.", "Knowing when to pause keeps strength sustainable.")
                ),
                ConversationQuestion(
                    id = "menh_6", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "What's a gentle signal someone can give you when they just need quiet company — zero fixing or lectures?",
                    style = ConversationStyle.CASUAL,
                    insight = "'Do you want comfort, solutions, or just snacks and silence?' saves so many arguments.",
                    followUp = "Which one do you usually need first?",
                    perspectives = listOf("Listening beats rushing in to fix.", "Clear signals prevent well-meant misunderstandings.")
                ),
                ConversationQuestion(
                    id = "menh_7", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "What's the biggest fear of failure that secretly stopped you from trying something exciting?",
                    style = ConversationStyle.DEEP,
                    insight = "Usually we don't fear effort — we fear people watching us stumble.",
                    followUp = "What would you try if nobody was keeping score?",
                    perspectives = listOf("Most people are far too busy thinking about themselves to watch your stumbles.", "Small bravery builds confidence.")
                ),
                ConversationQuestion(
                    id = "menh_8", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "What tiny comfort routine instantly lifts a bad mood on a terrible Tuesday?",
                    style = ConversationStyle.FUNNY,
                    insight = "Good music, hot shower, favorite snack, loud laugh with one funny person, or a shameless nap.",
                    followUp = "What's your weirdest harmless stress-relief habit?",
                    perspectives = listOf("Small joys anchor rough weeks.", "Taking life lightly briefly restores perspective.")
                ),
                ConversationQuestion(
                    id = "menh_9", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "If your closest friend felt too depressed to answer texts for two weeks, how would you reach out?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Low-pressure warmth — 'No need to reply, just reminding you I care' — keeps doors open without guilt.",
                    followUp = "Would you drop by gently if worry grew serious?",
                    perspectives = listOf("Compassion reduces shame around pulling away.", "Consistent presence shows people they matter.")
                ),
                ConversationQuestion(
                    id = "menh_10", topicId = "mental_wellbeing", categoryId = "mental_health",
                    text = "What helps you feel genuinely safe bringing your tired, unpolished self around someone?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Not having to perform happiness or hide bad days is one of love's quietest luxuries.",
                    followUp = "Do you feel that peace here?",
                    perspectives = listOf("Unconditional gentleness heals slowly.", "Safety lets real strength return.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mh_1", topicId = "mental_wellbeing", categoryId = "mental_health",
                    title = "Strong for Everyone Else",
                    story = "The dependable older sibling who solves every family emergency stops sleeping, drops weight, and bursts into tears over a tiny spilled cup of tea. Nobody knew they were overwhelmed.",
                    questions = listOf(
                        "Why do caretakers hide stress until they break?",
                        "How can relatives notice exhaustion sooner?",
                        "What practical help lifts real weight — not just 'be strong'?"
                    ),
                    perspectives = listOf(
                        "Even helpers deserve care and boundaries.",
                        "Sharing responsibilities prevents silent collapse."
                    ),
                    stanceOptionA = "Take tasks off their plate directly",
                    stanceOptionB = "Encourage rest & counselling"
                ),
                ConversationScenario(
                    id = "scen_mh_2", topicId = "mental_wellbeing", categoryId = "mental_health",
                    title = "Pray It Away vs. Real Care",
                    story = "A young adult feels persistently numb, hopeless, and unable to leave bed for weeks. Some family members tell them to just toughen up or pray harder instead of visiting a clinic or counsellor.",
                    questions = listOf(
                        "How can faith and professional healthcare complement each other safely?",
                        "Why do dismissive phrases push struggling people deeper into silence?",
                        "What's the kindest first step a trusted friend can offer?"
                    ),
                    perspectives = listOf(
                        "Depression is a treatable health condition, not lack of faith or grit.",
                        "Listening warmly helps people reach real support."
                    ),
                    stanceOptionA = "Support getting professional help",
                    stanceOptionB = "Pair spiritual & medical care"
                ),
                ConversationScenario(
                    id = "scen_mh_3", topicId = "mental_wellbeing", categoryId = "mental_health",
                    title = "Exhausted After Rejection",
                    story = "After 40 unanswered job applications in six months, a sharp graduate begins avoiding friends' weddings and calls because they can't face 'So what are you doing now?' again.",
                    questions = listOf(
                        "Why should social gatherings drop intrusive career interrogation?",
                        "How do friends keep someone included without pity?",
                        "What small daily wins restore momentum?"
                    ),
                    perspectives = listOf(
                        "Isolation worsens despair; gentle community keeps hope steady.",
                        "Dignity matters most during slow seasons."
                    ),
                    stanceOptionA = "Keep inviting with zero pressure",
                    stanceOptionB = "Offer practical CV/network help"
                )
            )
        ),
        ConversationTopic(
            id = "mental_growth",
            categoryId = "mental_health",
            title = "Grief, Rejection, Emotional Maturity & Healing",
            description = "Losing people you love, moving past harsh rejection, self-awareness, apologizing well, and personal growth.",
            keywords = listOf("grief", "rejection", "maturity", "emotional intelligence", "healing", "growth", "loneliness", "apology"),
            isSensitive = true,
            questions = listOf(
                ConversationQuestion(
                    id = "menh_g1", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What's the clearest sign that someone is genuinely emotionally mature?",
                    style = ConversationStyle.DIRECT,
                    insight = "Owning mistakes cleanly without excuses, calming down before shouting, and respecting 'no' gracefully.",
                    followUp = "Which part of emotional maturity took you longest to learn?",
                    perspectives = listOf("Emotional regulation builds peaceful homes.", "Growth stays humble and ongoing.")
                ),
                ConversationQuestion(
                    id = "menh_g2", topicId = "mental_growth", categoryId = "mental_health",
                    text = "How has grief quietly changed the way you look at ordinary days?",
                    style = ConversationStyle.DEEP,
                    insight = "Loss shrinks petty grudges and makes ordinary laughter feel surprisingly sacred.",
                    followUp = "What memory of someone you miss still brings warmth?",
                    perspectives = listOf("Grief has no tidy expiry date.", "Honoring love keeps meaning alive.")
                ),
                ConversationQuestion(
                    id = "menh_g3", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What's the difference between a real apology and 'I'm sorry you felt that way'?",
                    style = ConversationStyle.DIRECT,
                    insight = "Real apologies name the action, acknowledge the hurt, and actually change behavior next time.",
                    followUp = "Are you faster to apologize or wait for the other person?",
                    perspectives = listOf("Accountability heals faster than defensiveness.", "Sincere change proves regret.")
                ),
                ConversationQuestion(
                    id = "menh_g4", topicId = "mental_growth", categoryId = "mental_health",
                    text = "Have you ever felt lonely even inside a room full of friends or family?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Loneliness comes from feeling unseen, not just physically alone.",
                    followUp = "What helps you reconnect when you feel distant?",
                    perspectives = listOf("One honest talk beats ten crowded parties.", "Being known safely matters most.")
                ),
                ConversationQuestion(
                    id = "menh_g5", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What hard rejection later turned out to be quiet protection or a better detour?",
                    style = ConversationStyle.CASUAL,
                    insight = "Stings feel final in the moment until distance reveals what was waiting next.",
                    followUp = "How long did it take you to laugh about it?",
                    perspectives = listOf("Not every closed door measures your value.", "Patience reveals perspective.")
                ),
                ConversationQuestion(
                    id = "menh_g6", topicId = "mental_growth", categoryId = "mental_health",
                    text = "Can someone love you warmly and still trigger your deepest unhealed habits?",
                    style = ConversationStyle.DEEP,
                    insight = "Close relationships act like mirrors — exposing impatience, fear, and old defenses we never noticed solo.",
                    followUp = "What healthy pattern are you proud of building now?",
                    perspectives = listOf("Triggers reveal where gentle healing fits.", "Taking personal ownership prevents blaming partners.")
                ),
                ConversationQuestion(
                    id = "menh_g7", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What's one harsh criticism you used to carry that turned out to be completely untrue?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Voices from careless adults or exes sometimes echo long after they deserve space.",
                    followUp = "Who helped replace that voice with truth?",
                    perspectives = listOf("Self-compassion strengthens growth better than shame.", "Unlearning takes patient repetition.")
                ),
                ConversationQuestion(
                    id = "menh_g8", topicId = "mental_growth", categoryId = "mental_health",
                    text = "If you could send a two-sentence text to yourself five years ago, what would it say?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "'You survive every storm you're panicking over — stop shrinking for people who don't clap for you.'",
                    followUp = "Would your younger self actually listen?",
                    perspectives = listOf("Hindsight softens harsh self-judgment.", "Gratitude honors how much you endured.")
                ),
                ConversationQuestion(
                    id = "menh_g9", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What's a funny petty thing that used to ruin your whole day that you now barely blink at?",
                    style = ConversationStyle.FUNNY,
                    insight = "Slow Wi-Fi, bad hair days, awkward typos, or people disagreeing online.",
                    followUp = "What finally gave you perspective?",
                    perspectives = listOf("Maturity quietly raises your peace threshold.", "Humor keeps everyday friction tiny.")
                ),
                ConversationQuestion(
                    id = "menh_g10", topicId = "mental_growth", categoryId = "mental_health",
                    text = "What version of yourself feels happiest when you're with someone you trust?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Unrushed, playful, honest, and completely unafraid of silence.",
                    followUp = "When do you feel most like your real self?",
                    perspectives = listOf("Good company draws out ease and warmth.", "Peace is the truest sign of belonging.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mh_g1", topicId = "mental_growth", categoryId = "mental_health",
                    title = "Six Months After Loss",
                    story = "Half a year after losing her mother, everyone expects Ruth to be 'back to normal' and stops checking in. She still cries randomly on drives and feels guilty dampening moods.",
                    questions = listOf(
                        "Why do communities rush grieving people too quickly?",
                        "What kind gestures matter long after the funeral ends?",
                        "Is grieving slowly a sign of love rather than weakness?"
                    ),
                    perspectives = listOf(
                        "Grief reshapes life permanently — it doesn't vanish in a month.",
                        "Remembering loved ones out loud comforts more than awkward silence."
                    ),
                    stanceOptionA = "Keep checking in & sharing memories",
                    stanceOptionB = "Offer flexible low-pressure time"
                ),
                ConversationScenario(
                    id = "scen_mh_g2", topicId = "mental_growth", categoryId = "mental_health",
                    title = "The Non-Apology",
                    story = "After humiliating you during dinner, a partner texts 'Sorry if you took it the wrong way, I was just stressed.' They want everything instantly cheerful again.",
                    questions = listOf(
                        "Should you accept that to avoid drama or ask for real ownership?",
                        "Why does explaining away hurt invalidate trust?",
                        "What makes an apology truly land?"
                    ),
                    perspectives = listOf(
                        "Stress explains tone; it never excuses disrespect.",
                        "Calm honesty teaches people how to repair properly."
                    ),
                    stanceOptionA = "Ask calmly for real accountability",
                    stanceOptionB = "Take space before talking again"
                ),
                ConversationScenario(
                    id = "scen_mh_g3", topicId = "mental_growth", categoryId = "mental_health",
                    title = "The Self-Critical Perfectionist",
                    story = "A talented person turns down every big promotion and dating opportunity because they feel they'll eventually embarrass themselves and prove they're not good enough.",
                    questions = listOf(
                        "Where does healthy humility cross into fear holding life hostage?",
                        "How can loved ones encourage courage without pressuring?",
                        "What small step breaks perfectionism?"
                    ),
                    perspectives = listOf(
                        "Trying imperfectly beats regretting silence forever.",
                        "Encouragement focuses on growth, not flawless outcomes."
                    ),
                    stanceOptionA = "Take one small brave step weekly",
                    stanceOptionB = "Work on confidence roots first"
                )
            )
        )
    )
)
