package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.ui.theme.CatForest
import com.example.ui.theme.CatRose
import com.example.ui.theme.CatTerracotta

internal fun categoryRomance(): ConversationCategory = ConversationCategory(
    id = "romance",
    order = 1,
    title = "Romance, Attraction & Dating",
    shortTitle = "Romance",
    subtitle = "Mixed signals, chemistry, loyalty, jealousy, exes, and what actually makes love last.",
    accent = CatTerracotta,
    iconKey = "favorite",
    topics = listOf(
        ConversationTopic(
            id = "romance_chemistry",
            categoryId = "romance",
            title = "Attraction, Mixed Signals & Situationships",
            description = "From playful flirting and first-date nerves to undefined relationships and emotional availability.",
            keywords = listOf("attraction", "flirting", "situationship", "mixed signals", "first date", "feelings", "availability", "red flags", "green flags"),
            contextNote = "Modern dating blends face-to-face meetings with apps and texting, which often makes intentions blurrier and stretches the 'talking stage' much longer.",
            contextSource = "Global relationship & youth culture observations",
            questions = listOf(
                ConversationQuestion(
                    id = "rom_c1", topicId = "romance_chemistry", categoryId = "romance",
                    text = "Have you ever liked someone so much you pretended you didn't care?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Playing it cool usually protects pride, not the heart — and sometimes convinces the other person to walk away.",
                    followUp = "How did they react, and would you handle it differently now?",
                    perspectives = listOf("Guarding feelings feels safer early on.", "Direct honesty saves months of guessing.")
                ),
                ConversationQuestion(
                    id = "rom_c2", topicId = "romance_chemistry", categoryId = "romance",
                    text = "What makes someone instantly attractive to you beyond how they look?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Voice, warmth, humor, confidence without arrogance, and the way someone listens often outlast first impressions.",
                    followUp = "Which of those traits do you think you naturally give off?",
                    perspectives = listOf("Physical chemistry opens the door.", "Presence and energy decide who stays.")
                ),
                ConversationQuestion(
                    id = "rom_c3", topicId = "romance_chemistry", categoryId = "romance",
                    text = "How long can a 'talking stage' last before it's just a polite waste of time?",
                    style = ConversationStyle.DIRECT,
                    insight = "People move at different paces, yet silence about intentions usually hurts the person hoping for more.",
                    followUp = "Who should ask 'what are we?' first, or does it matter?",
                    perspectives = listOf("Taking time builds real trust.", "Clear check-ins prevent situationship fatigue.")
                ),
                ConversationQuestion(
                    id = "rom_c4", topicId = "romance_chemistry", categoryId = "romance",
                    text = "Can two people sleep together casually without anyone developing feelings?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Some people genuinely compartmentalize; others say they can until one person stops replying fast.",
                    followUp = "Is honesty beforehand enough, or do feelings still complicate it?",
                    perspectives = listOf("Consent and clear rules make casual setups possible.", "Physical closeness often bonds at least one person emotionally.")
                ),
                ConversationQuestion(
                    id = "rom_c5", topicId = "romance_chemistry", categoryId = "romance",
                    text = "What is the most obvious green flag on a first date that people overlook?",
                    style = ConversationStyle.CASUAL,
                    insight = "How someone treats waiters, handles small delays, or listens without checking their phone says more than big promises.",
                    followUp = "And what's a small habit that instantly turns you off?",
                    perspectives = listOf("Small manners show daily character.", "First-date nerves can sometimes mask genuine warmth.")
                ),
                ConversationQuestion(
                    id = "rom_c6", topicId = "romance_chemistry", categoryId = "romance",
                    text = "Why are so many people drawn to someone who is emotionally unavailable?",
                    style = ConversationStyle.DEEP,
                    insight = "Unpredictability mimics excitement. People sometimes mistake chasing validation for deep chemistry.",
                    followUp = "Have you ever mistaken peace for boredom?",
                    perspectives = listOf("Familiar patterns feel like sparks even when unhealthy.", "Some people genuinely hope patience will open someone up.")
                ),
                ConversationQuestion(
                    id = "rom_c7", topicId = "romance_chemistry", categoryId = "romance",
                    text = "If I noticed you flirting with me right now, what move would actually work?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Most people prefer specific, warm attention over rehearsed lines.",
                    followUp = "What flirting style makes you laugh instead of cringe?",
                    perspectives = listOf("Playful teasing keeps things light.", "Direct compliments feel rare and refreshing.")
                ),
                ConversationQuestion(
                    id = "rom_c8", topicId = "romance_chemistry", categoryId = "romance",
                    text = "When did you last feel genuinely butterflies — and what triggered it?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "It's rarely a grand gesture; it's often a sentence that makes you feel completely seen.",
                    followUp = "Do you still believe love should feel calm, exciting, or both?",
                    perspectives = listOf("Butterflies signal curiosity and desire.", "Long-term love shifts from nerves to steadiness.")
                ),
                ConversationQuestion(
                    id = "rom_c9", topicId = "romance_chemistry", categoryId = "romance",
                    text = "What is the funniest reason you ever lost interest in a crush?",
                    style = ConversationStyle.FUNNY,
                    insight = "One tiny 'ick' — chewing loud, bad voice notes, weird ringtone — can undo weeks of daydreaming.",
                    followUp = "Looking back, was it actually fair or totally petty?",
                    perspectives = listOf("Humor keeps dating realistic.", "Sometimes small quirks grow endearing once you love someone.")
                ),
                ConversationQuestion(
                    id = "rom_c10", topicId = "romance_chemistry", categoryId = "romance",
                    text = "If we met for the first time tomorrow with zero history, would we end up here?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Timing changes almost everything about whether two people click or pass each other by.",
                    followUp = "What version of yourself from five years ago would surprise me most?",
                    perspectives = listOf("Right person, wrong timing is real.", "People who share core values often find each other anyway.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_rom_1", topicId = "romance_chemistry", categoryId = "romance",
                    title = "Six Months Without a Label",
                    story = "Chanda and David spend weekends together, talk every day, and meet each other's friends. Whenever Chanda asks where things are going, David says he 'doesn't like rushing labels' and just wants to enjoy the vibe.",
                    questions = listOf(
                        "Is David being cautious or keeping his options open?",
                        "Should Chanda stay patient or step back?",
                        "How long is reasonable before clarity becomes basic respect?"
                    ),
                    perspectives = listOf(
                        "A past hurt can genuinely make someone slow to commit.",
                        "Enjoying relationship benefits without commitment can be unfair to the person wanting security."
                    ),
                    stanceOptionA = "Give it a clear deadline",
                    stanceOptionB = "Walk away now"
                ),
                ConversationScenario(
                    id = "scen_rom_2", topicId = "romance_chemistry", categoryId = "romance",
                    title = "The Returning Ex",
                    story = "Someone who rejected you years ago suddenly messages after seeing that your career and life are doing well. They say they 'never forgot you' and ask to meet for coffee.",
                    questions = listOf(
                        "Should you give them another chance?",
                        "Do people genuinely change or just notice success?",
                        "How do you tell love apart from convenience?"
                    ),
                    perspectives = listOf(
                        "People do mature and re-evaluate who they truly valued.",
                        "Timing and stability shouldn't be the only reason someone suddenly finds you attractive."
                    ),
                    stanceOptionA = "Hear them out carefully",
                    stanceOptionB = "Leave the past closed"
                ),
                ConversationScenario(
                    id = "scen_rom_3", topicId = "romance_chemistry", categoryId = "romance",
                    title = "The First Date Bill Split",
                    story = "A couple hits it off on a first date. When the bill arrives, one assumes the man will pay everything automatically, while the other expects to split it to keep things equal. The silence gets awkward fast.",
                    questions = listOf(
                        "Does offering to pay test generosity or outdated expectations?",
                        "Should the person who invited always cover the bill?",
                        "Can awkward money moments actually tell you if you're compatible?"
                    ),
                    perspectives = listOf(
                        "Gestures of care mean different things across cultures and upbringings.",
                        "Openness about expectations beats silent scorekeeping on day one."
                    ),
                    stanceOptionA = "Inviter should pay",
                    stanceOptionB = "Split or take turns"
                )
            )
        ),
        ConversationTopic(
            id = "romance_trust",
            categoryId = "romance",
            title = "Trust, Jealousy, Exes & Second Chances",
            description = "Navigating infidelity, emotional cheating, lingering exes, breakups, and difficult partner histories.",
            keywords = listOf("trust", "jealousy", "cheating", "infidelity", "ex", "forgiveness", "breakup", "long distance", "past", "children", "struggling"),
            questions = listOf(
                ConversationQuestion(
                    id = "rom_t1", topicId = "romance_trust", categoryId = "romance",
                    text = "Can you genuinely love someone and still find other people attractive?",
                    style = ConversationStyle.DIRECT,
                    insight = "Noticing beauty is human; feeding temptation is a choice.",
                    followUp = "Would you rather your partner be honest about noticing someone, or keep it quiet?",
                    perspectives = listOf("Attraction doesn't switch off at commitment.", "Respect is shown in boundaries and behavior, not blind eyes.")
                ),
                ConversationQuestion(
                    id = "rom_t2", topicId = "romance_trust", categoryId = "romance",
                    text = "Is jealousy a sign of love, or mostly a sign of insecurity?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "A flicker of protectiveness is normal; control, snooping, and constant accusations drain love fast.",
                    followUp = "Where is the exact line between caring and being possessive?",
                    perspectives = listOf("Mild jealousy reminds us what matters.", "Healthy trust leaves room for both people to breathe.")
                ),
                ConversationQuestion(
                    id = "rom_t3", topicId = "romance_trust", categoryId = "romance",
                    text = "Which hurts more to you: physical cheating once, or emotional cheating for months?",
                    style = ConversationStyle.DEEP,
                    insight = "Physical betrayal shocks immediately; emotional betrayal often feels like being slowly replaced inside your own relationship.",
                    followUp = "Does either one leave room for rebuilding trust?",
                    perspectives = listOf("Physical intimacy crosses an unmistakable line.", "Emotional secrecy erodes the friendship at the core.")
                ),
                ConversationQuestion(
                    id = "rom_t4", topicId = "romance_trust", categoryId = "romance",
                    text = "Would you forgive someone who cheated once if they confessed on their own?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Confession shows conscience, unlike being caught — yet forgiveness and staying together are two separate decisions.",
                    followUp = "What would real accountability actually look like to you?",
                    perspectives = listOf("People can recover from one mistake with real work.", "For some, broken trust never feels peaceful again.")
                ),
                ConversationQuestion(
                    id = "rom_t5", topicId = "romance_trust", categoryId = "romance",
                    text = "Can someone be a genuinely good person and still be a terrible romantic partner?",
                    style = ConversationStyle.DEEP,
                    insight = "Kindness in public doesn't automatically translate into emotional presence, reliability, or effort at home.",
                    followUp = "What trait makes someone great as a friend but hard to date?",
                    perspectives = listOf("Compatibility matters as much as morality.", "Sometimes timing and unhealed stress ruin good intentions.")
                ),
                ConversationQuestion(
                    id = "rom_t6", topicId = "romance_trust", categoryId = "romance",
                    text = "Would you seriously date someone who already has a child?",
                    style = ConversationStyle.DIRECT,
                    insight = "It takes maturity to respect that a child comes first — and to understand the co-parent stays in the picture.",
                    followUp = "What boundaries with the child's other parent would matter most to you?",
                    perspectives = listOf("A loving parent often brings depth and responsibility.", "Blended dynamics require patience that isn't for everyone.")
                ),
                ConversationQuestion(
                    id = "rom_t7", topicId = "romance_trust", categoryId = "romance",
                    text = "Would you date someone who earns much less than you right now?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Temporary struggle and lack of drive feel very different. Effort and shared direction usually weigh more than today's payslip.",
                    followUp = "What matters more: current income or work ethic?",
                    perspectives = listOf("Love and ambition can grow side by side.", "Lifestyle gaps can create quiet resentment if unspoken.")
                ),
                ConversationQuestion(
                    id = "rom_t8", topicId = "romance_trust", categoryId = "romance",
                    text = "How big an age gap is too big for a healthy relationship?",
                    style = ConversationStyle.CASUAL,
                    insight = "Life stage often matters more than raw numbers — wanting the same future beats sharing the same birth year.",
                    followUp = "When does an age gap create an unfair power imbalance?",
                    perspectives = listOf("Consenting adults in the same stage can thrive.", "Large gaps early in life can mean uneven experience and leverage.")
                ),
                ConversationQuestion(
                    id = "rom_t9", topicId = "romance_trust", categoryId = "romance",
                    text = "What is the hardest breakup lesson you learned the painful way?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Most heartbreaks quietly teach us what we will never silence in ourselves again.",
                    followUp = "How long did it take before you stopped blaming yourself?",
                    perspectives = listOf("Endings clarify non-negotiables.", "Closure often comes from acceptance, not another talk.")
                ),
                ConversationQuestion(
                    id = "rom_t10", topicId = "romance_trust", categoryId = "romance",
                    text = "If we had to live in two different cities for two years, would we actually make it?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Long distance survives on routine, trust, and a clear date when the distance ends.",
                    followUp = "What small daily habit would keep you feeling close?",
                    perspectives = listOf("Distance tests real commitment and builds communication.", "Without a reunion plan, loneliness wears down patience.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_rom_t1", topicId = "romance_trust", categoryId = "romance",
                    title = "Still Friends With the Ex",
                    story = "Kelvin and his ex dated for four years and ended things politely. They still wish each other happy birthday and occasionally check in when life gets tough. His new girlfriend feels uneasy even though nothing shady happens.",
                    questions = listOf(
                        "Is remaining friendly with an ex a green flag or a risk?",
                        "Should Kelvin scale back contact out of respect?",
                        "Where's the line between politeness and attachment?"
                    ),
                    perspectives = listOf(
                        "Ending a relationship maturely doesn't have to mean erasing someone.",
                        "A current partner's peace matters more than keeping loose ties with a past one."
                    ),
                    stanceOptionA = "Scale back contact",
                    stanceOptionB = "Polite check-ins are fine"
                ),
                ConversationScenario(
                    id = "scen_rom_t2", topicId = "romance_trust", categoryId = "romance",
                    title = "The Complicated Past",
                    story = "You meet someone who treats you wonderfully, communicates well, and shows real growth. Later, you learn they broke someone's heart badly three years ago and used to lie frequently before changing.",
                    questions = listOf(
                        "Should someone's old mistakes define who they are with you?",
                        "What proves someone has truly changed?",
                        "Would you stay watchful or give a clean slate?"
                    ),
                    perspectives = listOf(
                        "Judging people solely by their worst chapter ignores real growth.",
                        "Past patterns still deserve calm observation before full trust."
                    ),
                    stanceOptionA = "Trust who they are now",
                    stanceOptionB = "Stay cautious longer"
                ),
                ConversationScenario(
                    id = "scen_rom_t3", topicId = "romance_trust", categoryId = "romance",
                    title = "The Late-Night Text",
                    story = "You glance at your partner's phone as it lights up at midnight. It's a flirty message from a coworker saying 'Wish you were here instead.' Your partner says they never encouraged it.",
                    questions = listOf(
                        "Would you ask to see the rest of the chat?",
                        "How should someone shut down unwanted flirting from a coworker?",
                        "Does hiding messages feel worse than receiving them?"
                    ),
                    perspectives = listOf(
                        "You can't always control what others send — only how you respond.",
                        "Transparency and clear boundaries stop small sparks from turning into damage."
                    ),
                    stanceOptionA = "Ask to talk it through openly",
                    stanceOptionB = "Trust them unless patterns repeat"
                )
            )
        )
    )
)

internal fun categoryIntimacy(): ConversationCategory = ConversationCategory(
    id = "intimacy",
    order = 2,
    title = "Intimacy, Sex & Expectations",
    shortTitle = "Intimacy",
    subtitle = "Direct, respectful conversations about desire, compatibility, consent, health, and trust.",
    accent = CatRose,
    iconKey = "local_fire_department",
    isMature = true,
    isSensitive = true,
    sensitivityBanner = "Direct adult conversations grounded in consent, safety, privacy, and mutual respect.",
    topics = listOf(
        ConversationTopic(
            id = "intimacy_desire",
            categoryId = "intimacy",
            title = "Desire, Compatibility & Honest Needs",
            description = "Talking openly about sexual expectations, mismatched libido, confidence, and staying connected.",
            keywords = listOf("sex", "intimacy", "desire", "libido", "compatibility", "confidence", "insecurity", "marriage", "dissatisfied", "needs"),
            isMature = true,
            isSensitive = true,
            questions = listOf(
                ConversationQuestion(
                    id = "int_d1", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Should couples talk honestly about their sexual expectations before becoming intimate?",
                    style = ConversationStyle.DIRECT,
                    insight = "Avoiding the talk rarely prevents awkwardness — it just delays it until after feelings or frustration pile up.",
                    followUp = "What's one thing you wish people were more upfront about earlier?",
                    perspectives = listOf("Clear talks lower pressure and boost trust.", "Some people prefer letting chemistry unfold slowly before labeling needs."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d2", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Can a relationship survive when one partner has a much higher sexual desire than the other?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Mismatch doesn't mean one person is 'broken.' It requires honest compromise without guilt, pressure, or resentment.",
                    followUp = "What makes rejecting intimacy feel gentle instead of hurtful?",
                    perspectives = listOf("Mutual empathy and open pacing can bridge big gaps.", "If both stop listening, distance grows silently."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d3", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Is sex genuinely essential to a healthy marriage, or is its importance exaggerated?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Intimacy shapes how wanted and close many couples feel, though illness, stress, and seasons change its rhythm.",
                    followUp = "Can deep affection exist without regular physical intimacy?",
                    perspectives = listOf("Physical closeness cements a distinct bond in marriage.", "Every couple defines closeness differently across life seasons."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d4", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Would you feel comfortable telling a partner plainly what you like and what you don't?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Most people want their partner to enjoy themselves — they're just scared of saying the wrong thing.",
                    followUp = "How do you like to receive honest feedback without feeling criticized?",
                    perspectives = listOf("Kind honesty leads to far better connection.", "Shame or past judgment can make speaking up genuinely hard."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d5", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Can someone deeply love their partner and still feel sexually dissatisfied?",
                    style = ConversationStyle.DIRECT,
                    insight = "Yes — love covers character and care, while desire also responds to novelty, stress, communication, and effort.",
                    followUp = "When should dissatisfaction be raised, and how?",
                    perspectives = listOf("Dissatisfaction can often be improved once spoken kindly.", "Silence turns solvable issues into resentment."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d6", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "What non-physical moment creates the strongest desire for you?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Emotional safety, feeling appreciated, playful teasing, or seeing someone handle stress calmly often sparks desire faster than anything else.",
                    followUp = "Does stress kill your mood completely or make you seek closeness?",
                    perspectives = listOf("Desire often starts hours before the bedroom.", "Everyone responds differently to affection and attention."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d7", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Does someone's sexual history or 'body count' actually matter when choosing a life partner?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Values around intimacy vary widely — what matters most is honesty, current loyalty, sexual health, and not holding double standards.",
                    followUp = "Should past numbers be judged the same way for men and women?",
                    perspectives = listOf("Past choices can reflect values to some people.", "People grow, and fairness means avoiding double standards or shame."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d8", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "What insecurity about intimacy do people carry secretly that nobody talks about?",
                    style = ConversationStyle.DEEP,
                    insight = "Comparison to movies, social media, and exaggerated stories leaves many adults quietly anxious about being 'enough.'",
                    followUp = "What helps you feel completely at ease with someone?",
                    perspectives = listOf("Laughter and warmth erase most insecurities.", "Unrealistic media shapes expectations far more than people admit."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d9", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "Wait until marriage, or know if you're compatible first — where do you honestly stand?",
                    style = ConversationStyle.CASUAL,
                    insight = "Faith, family values, and personal comfort pull people in different directions — neither path guarantees zero effort later.",
                    followUp = "Has your view changed since you were younger?",
                    perspectives = listOf("Waiting honors faith, personal values, or emotional readiness.", "Testing compatibility reassures others before lifelong vows."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_d10", topicId = "intimacy_desire", categoryId = "intimacy",
                    text = "What's the funniest awkward interruption you could imagine during a romantic moment?",
                    style = ConversationStyle.FUNNY,
                    insight = "Real intimacy includes laughing off power cuts, loud phones, or bad timing.",
                    followUp = "Does humor kill romance for you or make it better?",
                    perspectives = listOf("Being able to laugh together lowers performance pressure.", "Some moments deserve quiet presence too."),
                    isMature = true
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_int_1", topicId = "intimacy_desire", categoryId = "intimacy",
                    title = "Different Rhythms",
                    story = "Two partners love each other deeply, but one feels close mostly through frequent physical intimacy while the other feels drained by work and stress and rarely initiates. Both are quietly starting to feel misunderstood.",
                    questions = listOf(
                        "How can they talk about this without guilt or blame?",
                        "What helps the lower-desire partner feel supported, not pressured?",
                        "Is refusing intimacy ever a reason to question a relationship's health?"
                    ),
                    perspectives = listOf(
                        "Desire thrives when both people feel emotionally heard outside the bedroom.",
                        "Persistent mismatch deserves compassion and honest conversation — never coercion."
                    ),
                    stanceOptionA = "Focus on stress & connection first",
                    stanceOptionB = "Schedule intentional time together",
                    isMature = true
                ),
                ConversationScenario(
                    id = "scen_int_2", topicId = "intimacy_desire", categoryId = "intimacy",
                    title = "The Unspoken History",
                    story = "Months into a serious relationship, one partner asks bluntly how many people the other has slept with. The other partner says their past doesn't define them and prefers not to give a number.",
                    questions = listOf(
                        "Does a partner have the right to ask for a specific number?",
                        "What actually matters more: past count, honesty, or health status?",
                        "Why do these conversations often trigger double standards?"
                    ),
                    perspectives = listOf(
                        "Some feel transparency builds trust before marriage.",
                        "Respecting privacy about past numbers avoids unhelpful comparison and shame."
                    ),
                    stanceOptionA = "Share everything openly",
                    stanceOptionB = "Focus on values & health now",
                    isMature = true
                ),
                ConversationScenario(
                    id = "scen_int_3", topicId = "intimacy_desire", categoryId = "intimacy",
                    title = "Faith Meets Desire",
                    story = "One partner strongly believes in waiting until marriage for intimacy. The other loves them but worries about committing for life without knowing if they're physically compatible.",
                    questions = listOf(
                        "How can both people respect their values without pressuring each other?",
                        "What non-physical conversations can still reveal compatibility?",
                        "If values conflict here, should they compromise or separate kindly?"
                    ),
                    perspectives = listOf(
                        "Core personal boundaries should never be worn down by guilt.",
                        "Open dialogue about expectations and desire helps even when waiting."
                    ),
                    stanceOptionA = "Respect waiting fully",
                    stanceOptionB = "Part ways if values clash",
                    isMature = true
                )
            )
        ),
        ConversationTopic(
            id = "intimacy_safety",
            categoryId = "intimacy",
            title = "Consent, Boundaries, Health & Digital Trust",
            description = "Sexual health testing, contraception, pregnancy scares, porn, sexting, privacy, and recognizing pressure.",
            keywords = listOf("consent", "boundaries", "sti", "testing", "contraception", "pregnancy", "pornography", "sexting", "privacy", "pressure"),
            contextNote = "Public health agencies emphasize that mutual consent, routine STI testing, and honest contraception planning protect both partners' well-being.",
            contextSource = "World Health Organization — Sexual health & well-being guidance",
            isMature = true,
            isSensitive = true,
            questions = listOf(
                ConversationQuestion(
                    id = "int_s1", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Should sharing STI test results before intimacy be completely normal — not insulting?",
                    style = ConversationStyle.DIRECT,
                    insight = "Asking to get tested together isn't accusing someone of lying; it's caring about two futures.",
                    followUp = "How would you bring it up kindly without killing the mood?",
                    perspectives = listOf("Testing shows maturity and mutual care.", "Stigma still makes some people react defensively."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s2", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Is watching pornography acceptable while in a committed relationship?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Couples disagree sharply: some call it private fantasy, others feel it drains real desire or crosses into betrayal.",
                    followUp = "What happens when secrecy hides it more than the habit itself?",
                    perspectives = listOf("Personal privacy matters if it causes zero harm.", "Compulsive use or secrecy often hurts real intimacy and self-esteem."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s3", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Can sexual pressure or coercion exist inside a marriage?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Yes. Consent doesn't disappear after a wedding certificate — guilt trips, threats, and ignoring 'no' hurt trust in any relationship.",
                    followUp = "Why do some people still struggle to say no to a spouse?",
                    perspectives = listOf("Mutual respect means 'no' is always safe to say.", "Cultural silence has unfairly discouraged honest talks about boundaries."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s4", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Who should carry the responsibility for contraception — one person or both equally?",
                    style = ConversationStyle.DIRECT,
                    insight = "Pregnancy prevention and side effects shouldn't quietly fall on one partner alone.",
                    followUp = "How should a couple handle a pregnancy scare together?",
                    perspectives = listOf("Shared planning shows genuine respect.", "Side effects and cost make honest follow-through essential."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s5", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Is sending intimate photos ever truly safe, even when you deeply trust someone?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Trust today doesn't control broken phones, cloud hacks, or bitter breakups later.",
                    followUp = "What should happen legally and socially to someone who leaks private pictures?",
                    perspectives = listOf("Adults have a right to trust, yet privacy risks remain real.", "Sharing private images without consent is a serious violation — never the victim's fault."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s6", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Where is the line between playful teasing and pushing someone's boundary?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Playfulness watches the other person's face and pauses immediately if they hesitate.",
                    followUp = "What's the clearest sign someone is genuinely comfortable with you?",
                    perspectives = listOf("Enthusiastic agreement keeps playfulness fun.", "Checking in builds trust instead of ruining romance."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s7", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "Why is virginity still treated like a badge for some people and a burden for others?",
                    style = ConversationStyle.DEEP,
                    insight = "Social pressure pulls young people from opposite sides — shaming both saying yes and saying no.",
                    followUp = "What advice would you give your younger self about intimacy pressure?",
                    perspectives = listOf("Personal timing should belong to the individual.", "Respecting someone's choice matters more than gossip."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s8", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "How should a man react if a woman says 'stop' or 'not tonight' after things have already started?",
                    style = ConversationStyle.DIRECT,
                    insight = "Immediately stopping, calmly, without sulking or making her feel guilty, is the baseline of safety and character.",
                    followUp = "Does knowing someone will stop instantly actually increase intimacy?",
                    perspectives = listOf("Safety and desire are closely linked.", "Consent can be withdrawn at any moment by either partner."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s9", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "If a couple faced an unexpected pregnancy tomorrow, what conversation needs to happen first?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Calm listening, checking each other's fears, and agreeing to face medical and life choices together beats panic and blame.",
                    followUp = "What support system would you want around you?",
                    perspectives = listOf("Two people share responsibility for facing reality calmly.", "Panic often pushes people to say things they later regret."),
                    isMature = true
                ),
                ConversationQuestion(
                    id = "int_s10", topicId = "intimacy_safety", categoryId = "intimacy",
                    text = "What makes you feel completely safe sharing a vulnerable side of yourself with someone?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Keeping secrets safe, never mocking insecurities, and listening gently turns physical closeness into true intimacy.",
                    followUp = "Has anyone ever broken that trust before?",
                    perspectives = listOf("Emotional safety makes every kind of closeness richer.", "Privacy builds lasting respect."),
                    isMature = true
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_int_s1", topicId = "intimacy_safety", categoryId = "intimacy",
                    title = "The offended test request",
                    story = "Before dropping condoms in a serious relationship, Linda suggests they both go for STI testing together. Her boyfriend looks hurt and says, 'So you think I'm sleeping around?'",
                    questions = listOf(
                        "Why do people confuse health checks with accusation?",
                        "Should Linda back down or stay firm?",
                        "How can couples normalize routine testing together?"
                    ),
                    perspectives = listOf(
                        "Honest care means protecting both people, even without suspicion.",
                        "Some reactions come from embarrassment or stigma rather than hiding something."
                    ),
                    stanceOptionA = "Test together before continuing",
                    stanceOptionB = "Pause and explain gently first",
                    isMature = true
                ),
                ConversationScenario(
                    id = "scen_int_s2", topicId = "intimacy_safety", categoryId = "intimacy",
                    title = "The Private Photo After a Breakup",
                    story = "A friend discovers her ex still keeps intimate photos of her on his phone after a messy breakup and refuses to confirm he deleted them, saying 'I wouldn't show anyone.'",
                    questions = listOf(
                        "Does keeping private photos after consent ends violate respect?",
                        "What should someone do to protect their safety and privacy?",
                        "Why should society stop blaming people whose trust was betrayed?"
                    ),
                    perspectives = listOf(
                        "Once a relationship ends, deleting private images is basic decency.",
                        "Accountability belongs entirely on the person who abuses trust."
                    ),
                    stanceOptionA = "Demand deletion & set boundary",
                    stanceOptionB = "Get trusted support or legal help",
                    isMature = true
                ),
                ConversationScenario(
                    id = "scen_int_s3", topicId = "intimacy_safety", categoryId = "intimacy",
                    title = "The Silent Habit",
                    story = "One partner discovers the other frequently watches pornography late at night and hides their browsing history. Intimacy between them has noticeably faded over the past year.",
                    questions = listOf(
                        "Is the secrecy or the habit itself the bigger issue?",
                        "Should the partner confront them calmly or treat it as cheating?",
                        "What does rebuilding real closeness take?"
                    ),
                    perspectives = listOf(
                        "Secrecy erodes trust even when people disagree on porn itself.",
                        "Shaming rarely solves habits; honest boundaries and support work better."
                    ),
                    stanceOptionA = "Set clear boundary together",
                    stanceOptionB = "Understand why before judging",
                    isMature = true
                )
            )
        )
    )
)

internal fun categoryMarriage(): ConversationCategory = ConversationCategory(
    id = "marriage",
    order = 3,
    title = "Marriage & Long-Term Commitment",
    shortTitle = "Marriage",
    subtitle = "Readiness, finances, dowry, in-laws, parenting, faith, chores, and staying attracted after years.",
    accent = CatForest,
    iconKey = "home",
    topics = listOf(
        ConversationTopic(
            id = "marriage_readiness",
            categoryId = "marriage",
            title = "Readiness, Weddings, Dowry & In-Laws",
            description = "Choosing a life partner, financial stability, traditional expectations, family involvement, and boundaries.",
            keywords = listOf("marriage", "wedding", "dowry", "lobola", "in-laws", "family", "readiness", "stability", "character", "parents"),
            contextNote = "Across Southern Africa and many communities globally, couples balance rising wedding/lobola costs with economic pressure and strong family expectations.",
            contextSource = "UN & regional family structure research themes",
            questions = listOf(
                ConversationQuestion(
                    id = "mar_r1", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "What matters more when choosing a spouse: love, financial stability, or character?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Love draws two people together, stability lowers pressure, and character determines how they treat you when things go wrong.",
                    followUp = "Could you stay happy if you only had two of the three?",
                    perspectives = listOf("Character keeps marriage safe through hard seasons.", "Money stress tests even deeply loving homes.")
                ),
                ConversationQuestion(
                    id = "mar_r2", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "Would you marry someone you deeply love even if you couldn't financially depend on them yet?",
                    style = ConversationStyle.DIRECT,
                    insight = "Building together works when both carry real effort — carrying everything alone breeds exhaustion.",
                    followUp = "What minimum stability feels fair to ask for before marriage?",
                    perspectives = listOf("Growing from humble beginnings builds strong loyalty.", "Financial readiness helps protect future children and peace of mind.")
                ),
                ConversationQuestion(
                    id = "mar_r3", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "How much say should parents and extended family have in choosing or judging your spouse?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Family wisdom can catch blind spots, yet the couple — not the relatives — lives inside the marriage daily.",
                    followUp = "Would you still marry someone your family genuinely disliked?",
                    perspectives = listOf("Family blessing brings support and cultural harmony.", "Independent boundaries protect a marriage from interference.")
                ),
                ConversationQuestion(
                    id = "mar_r4", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "Have traditional wedding and bride price (lobola/dowry) expectations become too expensive for young couples?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Tradition honors families and heritage, yet starting married life buried in wedding debt hurts the very union being celebrated.",
                    followUp = "Small intimate ceremony + strong savings, or a big celebration everyone remembers?",
                    perspectives = listOf("Tradition carries deep cultural meaning and respect.", "Affordability shouldn't price honest couples out of marriage.")
                ),
                ConversationQuestion(
                    id = "mar_r5", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "Would you live with your in-laws for a year to save money for your own place?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "What saves rent can quietly cost privacy, boundaries, and peace — unless expectations are crystal clear.",
                    followUp = "Which household rule would break your patience first?",
                    perspectives = listOf("Short-term sacrifice accelerates long-term stability.", "Independent space helps new couples form their own rhythm.")
                ),
                ConversationQuestion(
                    id = "mar_r6", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "Should a wedding feel like it's for the couple, or mostly for the families?",
                    style = ConversationStyle.CASUAL,
                    insight = "Finding a middle ground — honoring elders while protecting the couple's budget and joy — keeps everyone sane.",
                    followUp = "What's one wedding tradition you'd happily keep, and one you'd skip?",
                    perspectives = listOf("Weddings bring whole communities together.", "Starting life debt-free matters more than impressing guests.")
                ),
                ConversationQuestion(
                    id = "mar_r7", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "How do you actually know you're ready for marriage — not just tired of being single?",
                    style = ConversationStyle.DEEP,
                    insight = "Readiness shows in conflict habits, accountability, patience, and knowing who you are alone.",
                    followUp = "What part of yourself are you still working on before forever?",
                    perspectives = listOf("Marriage amplifies existing habits; it rarely fixes them.", "Nobody feels 100% ready — willingness to grow matters most.")
                ),
                ConversationQuestion(
                    id = "mar_r8", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "What cultural or religious difference would be hardest for you to navigate in marriage?",
                    style = ConversationStyle.DIRECT,
                    insight = "Differences feel romantic early on until parenting, holidays, money, and worship schedules collide.",
                    followUp = "How would you decide how to raise your children?",
                    perspectives = listOf("Mutual respect bridges many backgrounds.", "Shared core beliefs reduce daily friction in raising kids.")
                ),
                ConversationQuestion(
                    id = "mar_r9", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "What's a funny marriage expectation you believed when you were a kid?",
                    style = ConversationStyle.FUNNY,
                    insight = "Nobody warned kids that adulthood is mostly deciding what to cook every single night.",
                    followUp = "What daily chore would you gladly trade away forever?",
                    perspectives = listOf("Real marriage is way more ordinary — and funnier — than movies.", "Little daily teamwork creates real affection.")
                ),
                ConversationQuestion(
                    id = "mar_r10", topicId = "marriage_readiness", categoryId = "marriage",
                    text = "What's the sweetest small sign of a lasting marriage you've actually witnessed?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Lasting love often looks like inside jokes in the kitchen, quiet loyalty during grief, and speaking gently when tired.",
                    followUp = "What do you want people to notice about your home one day?",
                    perspectives = listOf("Daily kindness beats dramatic anniversaries.", "Friendship keeps marriage warm decades in.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mar_1", topicId = "marriage_readiness", categoryId = "marriage",
                    title = "The Expensive Wedding Loan",
                    story = "Thandi and Peter want to marry simply and invest in a plot of land. Both families push hard for a huge wedding, pressuring Peter to take out a personal loan that will take three years to repay.",
                    questions = listOf(
                        "Should they disappoint their families or absorb the loan?",
                        "How can couples stand united under cultural pressure?",
                        "Why do guests' expectations sometimes overshadow the marriage?"
                    ),
                    perspectives = listOf(
                        "Respecting elders feels important in many families.",
                        "Starting married life in debt adds heavy strain to the first years."
                    ),
                    stanceOptionA = "Keep it small, buy the land",
                    stanceOptionB = "Compromise with modest celebration"
                ),
                ConversationScenario(
                    id = "scen_mar_2", topicId = "marriage_readiness", categoryId = "marriage",
                    title = "Living Under One Roof",
                    story = "After marriage, a husband invites his younger brother and mother to move in indefinitely without agreeing with his wife first. He says family shouldn't need permission; she feels invisible in her own home.",
                    questions = listOf(
                        "Should major household guests always require both spouses' agreement?",
                        "How do you honor family duty without sacrificing your spouse's peace?",
                        "What boundaries make extended family stays healthy?"
                    ),
                    perspectives = listOf(
                        "Family solidarity is deeply valued and often saves relatives in hardship.",
                        "A marriage needs joint decisions so neither partner feels like a guest at home."
                    ),
                    stanceOptionA = "Both spouses must agree first",
                    stanceOptionB = "Find alternative family support"
                ),
                ConversationScenario(
                    id = "scen_mar_3", topicId = "marriage_readiness", categoryId = "marriage",
                    title = "Different Faiths, One Home",
                    story = "Two loving partners practice different religions. Both promise respect now, yet neither wants to switch — and neither has agreed which faith their future children will follow.",
                    questions = listOf(
                        "Should couples solve parenting faith choices before getting engaged?",
                        "Can children grow up confident in two traditions?",
                        "Is love enough when extended families strongly disagree?"
                    ),
                    perspectives = listOf(
                        "Respectful interfaith homes teach kids empathy and tolerance.",
                        "Clear alignment early avoids painful conflict after children arrive."
                    ),
                    stanceOptionA = "Let kids choose when older",
                    stanceOptionB = "Agree on one primary path now"
                )
            )
        ),
        ConversationTopic(
            id = "marriage_life",
            categoryId = "marriage",
            title = "Inside Marriage: Money, Roles, Kids & Longevity",
            description = "Joint accounts, final say, household labour, staying attracted, counselling, divorce, and second marriages.",
            keywords = listOf("money", "decisions", "chores", "divorce", "children", "counselling", "neglect", "attraction", "second marriage"),
            questions = listOf(
                ConversationQuestion(
                    id = "mar_l1", topicId = "marriage_life", categoryId = "marriage",
                    text = "Should couples combine all their money after marriage, or keep separate accounts plus one shared bill account?",
                    style = ConversationStyle.DIRECT,
                    insight = "Transparency matters more than the exact setup — secret spending destroys trust regardless of account structure.",
                    followUp = "Should each spouse still have personal 'no-questions-asked' money?",
                    perspectives = listOf("Joint accounts build 'one team' trust.", "Hybrid accounts protect autonomy while funding shared goals.")
                ),
                ConversationQuestion(
                    id = "mar_l2", topicId = "marriage_life", categoryId = "marriage",
                    text = "Should a husband or wife have the 'final say' in family decisions — or should neither?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Partnerships thrive on dialogue and mutual respect; pulling rank during disagreement quietly breeds resentment.",
                    followUp = "When two smart spouses genuinely deadlock, how should they break the tie?",
                    perspectives = listOf("Some households follow traditional leadership structures.", "Shared veto power ensures both people feel fully respected.")
                ),
                ConversationQuestion(
                    id = "mar_l3", topicId = "marriage_life", categoryId = "marriage",
                    text = "Should unhappily married parents stay together 'for the sake of the children'?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Kids absorb the emotional weather at home. Peace, respect, and safety shape them more than merely sharing an address.",
                    followUp = "What distinguishes a rough season worth repairing from a home that harms everyone?",
                    perspectives = listOf("Two committed parents working through hardship can heal a home.", "Chronic hostility or neglect teaches children unsafe models of love.")
                ),
                ConversationQuestion(
                    id = "mar_l4", topicId = "marriage_life", categoryId = "marriage",
                    text = "If a couple chooses or discovers they won't have children, can their marriage still feel complete?",
                    style = ConversationStyle.DEEP,
                    insight = "Society pressures couples heavily around fertility, making compassion and honest shared purpose vital.",
                    followUp = "How would you handle intrusive questions from relatives?",
                    perspectives = listOf("Marriage itself is a complete family.", "Others consider adoption, fostering, or mentoring deeply fulfilling.")
                ),
                ConversationQuestion(
                    id = "mar_l5", topicId = "marriage_life", categoryId = "marriage",
                    text = "Why do people wait until marriage is collapsing before trying counselling?",
                    style = ConversationStyle.DIRECT,
                    insight = "Counselling works like maintenance on a car — far easier before the engine locks up.",
                    followUp = "Would you feel embarrassed suggesting therapy to your partner?",
                    perspectives = listOf("Stigma still makes people keep private struggles secret.", "Neutral guidance breaks repetitive arguments fast.")
                ),
                ConversationQuestion(
                    id = "mar_l6", topicId = "marriage_life", categoryId = "marriage",
                    text = "How do you keep attraction alive ten years in, after bills, work, and tired evenings?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Long-term desire needs curiosity, dates, small surprises, and taking turns resting.",
                    followUp = "What small daily effort keeps you feeling chosen?",
                    perspectives = listOf("Intentional effort keeps romance warm.", "Ignoring emotional neglect lets roommates replace lovers.")
                ),
                ConversationQuestion(
                    id = "mar_l7", topicId = "marriage_life", categoryId = "marriage",
                    text = "When both spouses work full-time jobs, how should cooking, cleaning, and childcare be divided?",
                    style = ConversationStyle.DIRECT,
                    insight = "Unspoken expectations around chores cause more quiet bitterness than big arguments.",
                    followUp = "Which chore feels invisible until someone stops doing it?",
                    perspectives = listOf("Fairness looks like both partners having similar rest time.", "Strengths and schedules help couples divide tasks practically.")
                ),
                ConversationQuestion(
                    id = "mar_l8", topicId = "marriage_life", categoryId = "marriage",
                    text = "Can emotional neglect destroy a marriage just as badly as infidelity?",
                    style = ConversationStyle.DEEP,
                    insight = "Yes — feeling lonely right next to someone you love slowly drains warmth and loyalty.",
                    followUp = "What's the earliest sign you're drifting from someone?",
                    perspectives = listOf("Consistent presence protects marriages from outside drift.", "Busy seasons need honest check-ins before silence hardens.")
                ),
                ConversationQuestion(
                    id = "mar_l9", topicId = "marriage_life", categoryId = "marriage",
                    text = "Would you trust someone to marry again if they were divorced — and what would you ask first?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Self-reflection matters far more than marital history. Notice whether someone takes any responsibility for what ended.",
                    followUp = "Does blaming an ex for 100% of a breakup worry you?",
                    perspectives = listOf("People often become wiser, kinder spouses after growth.", "Ownership of past lessons signals readiness.")
                ),
                ConversationQuestion(
                    id = "mar_l10", topicId = "marriage_life", categoryId = "marriage",
                    text = "If we spent a whole weekend with zero phones, chores, or visitors, what would we do?",
                    style = ConversationStyle.CASUAL,
                    insight = "Rest together reminds two busy adults why they liked each other in the first place.",
                    followUp = "How long has it been since you actually felt unhurried?",
                    perspectives = listOf("Simple rest rebuilds warmth fast.", "Protecting small pockets of time is a realistic habit.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_mar_l1", topicId = "marriage_life", categoryId = "marriage",
                    title = "The Secret Bank Account",
                    story = "Five years into marriage, Mwila discovers her husband has a separate savings account she knew nothing about. He explains he wanted 'security' in case anything went wrong or his relatives needed emergency help.",
                    questions = listOf(
                        "Is keeping a secret account betrayal or smart caution?",
                        "What should happen with family emergency funds?",
                        "How can they rebuild financial honesty?"
                    ),
                    perspectives = listOf(
                        "Secrecy undermines partnership even when no money is wasted.",
                        "Fear or past family stress sometimes drives quiet saving habits."
                    ),
                    stanceOptionA = "Full transparency always",
                    stanceOptionB = "Agreed personal buffers are fine"
                ),
                ConversationScenario(
                    id = "scen_mar_l2", topicId = "marriage_life", categoryId = "marriage",
                    title = "Both Tired, One Carrying Home",
                    story = "Both spouses commute and work eight-hour jobs. Yet every evening one comes home to cook, check homework, and clean while the other relaxes watching sports. When asked for help, they say 'Just tell me what to do.'",
                    questions = listOf(
                        "Why is 'just tell me what to do' still exhausting for the other partner?",
                        "How can couples share mental load, not just chores?",
                        "Should expectations be set clearly before moving in?"
                    ),
                    perspectives = listOf(
                        "Managing the household list is real unpaid work.",
                        "Clear weekly ownership keeps nobody nagging or feeling unappreciated."
                    ),
                    stanceOptionA = "Split full ownership of chores",
                    stanceOptionB = "Adjust flexibly each week"
                ),
                ConversationScenario(
                    id = "scen_mar_l3", topicId = "marriage_life", categoryId = "marriage",
                    title = "Staying for the Kids",
                    story = "A couple hasn't slept in the same room or spoken warmly in two years. They remain cordial purely so their two children keep a two-parent home until university.",
                    questions = listOf(
                        "Are the children protected or quietly learning a cold model of love?",
                        "Should they try structured counselling with a clear deadline?",
                        "How does separation affect kids compared to constant tension?"
                    ),
                    perspectives = listOf(
                        "Stable co-parenting under one roof works only if genuine warmth and respect remain.",
                        "Children are remarkably perceptive and thrive better around peace than silent distance."
                    ),
                    stanceOptionA = "Try counselling before deciding",
                    stanceOptionB = "Separate respectfully for peace"
                )
            )
        )
    )
)
