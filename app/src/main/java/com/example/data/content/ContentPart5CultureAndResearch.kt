package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.data.model.ResearchContextCard
import com.example.data.model.TalkAudience
import com.example.ui.theme.CatAmber
import com.example.ui.theme.CatEspresso

internal fun categoryFunny(): ConversationCategory = ConversationCategory(
    id = "entertainment",
    order = 13,
    title = "Entertainment & Funny Talks",
    shortTitle = "Laughs",
    subtitle = "Embarrassing moments, awkward dates, childhood mischief, weird dreams, and wild hypotheticals.",
    accent = CatAmber,
    iconKey = "sentiment_very_satisfied",
    topics = listOf(
        ConversationTopic(
            id = "fun_stories",
            categoryId = "entertainment",
            title = "Embarrassing Moments, Awkward Dates & Mischief",
            description = "Unforgettable public blunders, childhood lies, romantic disasters, weird habits, and funny excuses.",
            keywords = listOf("funny", "embarrassing", "awkward date", "childhood", "habits", "mischief", "excuse", "dreams", "disaster"),
            questions = listOf(
                ConversationQuestion(
                    id = "fun_s1", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What is the single most embarrassing thing you have ever done in public?",
                    style = ConversationStyle.FUNNY,
                    insight = "The stories that haunt us at 2 AM are almost always the ones that make two people laugh until their ribs ache.",
                    followUp = "Did you pretend it didn't happen or laugh immediately?",
                    perspectives = listOf("Self-deprecating humor puts everyone at ease instantly.", "Everybody trips, waves back at the wrong person, or mishears a greeting.")
                ),
                ConversationQuestion(
                    id = "fun_s2", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What is one ridiculous lie you told as a child that you still remember vividly?",
                    style = ConversationStyle.CASUAL,
                    insight = "Child logic is fearless — blaming the cat, invisible ghosts, or gravity.",
                    followUp = "Did your parents actually buy it or just stare silently?",
                    perspectives = listOf("Nostalgic honesty builds fast warmth.", "Kids invent wild stories faster than screenwriters.")
                ),
                ConversationQuestion(
                    id = "fun_s3", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What is the funniest, most unbelievable excuse someone has ever given you?",
                    style = ConversationStyle.FUNNY,
                    insight = "When excuses get overly detailed, you know the truth is way simpler.",
                    followUp = "Did you call them out or nod politely?",
                    perspectives = listOf("Honest 'I overslept' always beats a five-paragraph movie script.", "Timing tells everything.")
                ),
                ConversationQuestion(
                    id = "fun_s4", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What is your worst awkward date disaster — bad food, weird topic, or wrong vibe?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Bad dates turn into great stories the moment you stop taking them seriously.",
                    followUp = "How fast did you realize you wanted to go home?",
                    perspectives = listOf("Weird dates clarify what you actually enjoy.", "Kindness still gets you through an awkward dinner.")
                ),
                ConversationQuestion(
                    id = "fun_s5", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What completely harmless weird habit do you only do when nobody is watching?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Talking to yourself in the mirror, dramatic fake concerts, or eating cereal at midnight.",
                    followUp = "Wait — would you still do it if I walked in?",
                    perspectives = listOf("Real quirks are way more endearing than curated polish.", "Everyone is secretly a little strange at home.")
                ),
                ConversationQuestion(
                    id = "fun_s6", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What is the weirdest food combination you secretly defend with your whole heart?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Food loyalty starts fiercer debates than politics at dinner tables.",
                    followUp = "Would you actually dare me to try it right now?",
                    perspectives = listOf("Taste is wildly personal.", "Trying someone's favorite snack is a tiny adventure.")
                ),
                ConversationQuestion(
                    id = "fun_s7", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What's the strangest dream you still remember like it was a real movie?",
                    style = ConversationStyle.CASUAL,
                    insight = "Half the plot makes zero sense and yet we wake up genuinely offended.",
                    followUp = "Have you ever been mad at someone all morning because of a dream?",
                    perspectives = listOf("Brains remix random memories creatively overnight.", "Dream stories spark ridiculous tangents.")
                ),
                ConversationQuestion(
                    id = "fun_s8", topicId = "fun_stories", categoryId = "entertainment",
                    text = "If you accidentally sent a bold romantic message to your boss or family group chat, what's your survival plan?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Blame the phone, pretend you were hacked, or leave the country gracefully.",
                    followUp = "How fast could you tap 'Delete for Everyone'?",
                    perspectives = listOf("Instant panic burns more calories than running.", "Most people forget awkward blunders faster than we think.")
                ),
                ConversationQuestion(
                    id = "fun_s9", topicId = "fun_stories", categoryId = "entertainment",
                    text = "What's one random public encounter with a stranger that still makes you smile?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "A laughing market vendor, a kind driver, or a shared glance over absurd traffic.",
                    followUp = "When did a stranger accidentally brighten a rough day?",
                    perspectives = listOf("Warmth hides in unexpected ordinary places.", "Playful stories soften heavy evenings.")
                ),
                ConversationQuestion(
                    id = "fun_s10", topicId = "fun_stories", categoryId = "entertainment",
                    text = "Behind your funniest jokes, do you ever use humor to hide when you're actually stressed?",
                    style = ConversationStyle.DEEP,
                    insight = "The funniest person in the room sometimes carries the heaviest quiet day.",
                    followUp = "How do people know when you're joking for fun vs. coping?",
                    perspectives = listOf("Laughter protects sanity briefly.", "Safe company lets you stop performing too.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fun_1", topicId = "fun_stories", categoryId = "entertainment",
                    title = "The Wrong-Chat Confession",
                    story = "Right before midnight, you type a super flirty text meant for your crush — and accidentally drop it into the family WhatsApp group where grandma replies first with a squinting emoji.",
                    questions = listOf(
                        "Do you own it boldly, blame a typo, or blame a friend borrowing your phone?",
                        "Which relative would screenshot it fastest?",
                        "Could you show up to Sunday lunch normally?"
                    ),
                    perspectives = listOf(
                        "Laughing at yourself defuses teasing in five minutes.",
                        "Hiding usually keeps the joke alive for five years."
                    ),
                    stanceOptionA = "Laugh & own it boldly",
                    stanceOptionB = "Mute phone & move cities"
                ),
                ConversationScenario(
                    id = "scen_fun_2", topicId = "fun_stories", categoryId = "entertainment",
                    title = "The Restaurant Bill Surprise",
                    story = "You take someone out somewhere fancy thinking your salary cleared — and your card declines loudly right beside the waiter while your date watches politely.",
                    questions = listOf(
                        "What's the smoothest, most honest way to handle it?",
                        "Would that moment ruin the vibe for you or make you like someone more for handling it calmly?",
                        "What's the funniest recovery move?"
                    ),
                    perspectives = listOf(
                        "Grace under awkward moments is genuinely attractive.",
                        "Honesty beats pretending the machine is broken."
                    ),
                    stanceOptionA = "Laugh, explain & swap cards",
                    stanceOptionB = "Split casually & laugh forever"
                ),
                ConversationScenario(
                    id = "scen_fun_3", topicId = "fun_stories", categoryId = "entertainment",
                    title = "The Terrible Gift Test",
                    story = "Your partner eagerly gifts you an outrageously ugly outfit or perfume you genuinely hate, beaming proudly and asking 'Try it on right now!'",
                    questions = listOf(
                        "Should you wear it once out of love or tell them gently?",
                        "How honest is too honest about gifts?",
                        "Have you ever secretly regifted something?"
                    ),
                    perspectives = listOf(
                        "Effort and thoughtfulness count huge — gentle honesty saves future misses.",
                        "Humor keeps gift misses cute instead of hurtful."
                    ),
                    stanceOptionA = "Wear it smiling once, hint later",
                    stanceOptionB = "Say thanks & joke gently honestly"
                )
            )
        ),
        ConversationTopic(
            id = "fun_hypotheticals",
            categoryId = "entertainment",
            title = "Crazy What-Ifs, Travel & Unusual Fears",
            description = "Deserted islands, sudden superpowers, road trips, bizarre phobias, and playful debates.",
            keywords = listOf("what if", "hypothetical", "travel", "fears", "stranded", "superpower", "playful", "adventure"),
            questions = listOf(
                ConversationQuestion(
                    id = "fun_h1", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "If we were stranded somewhere together with low battery and one snack, who would panic first?",
                    style = ConversationStyle.FUNNY,
                    insight = "One person immediately builds shelter and schedules rations; the other eats the snack at minute four.",
                    followUp = "What role would each of us actually survive on?",
                    perspectives = listOf("Knowing your stress style early saves road trips.", "Opposites make unexpectedly capable teams.")
                ),
                ConversationQuestion(
                    id = "fun_h2", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "What is the most irrational fear you still refuse to apologize for?",
                    style = ConversationStyle.CASUAL,
                    insight = "Cockroaches that fly, deep dark water, frogs, heights, or unexpected phone calls.",
                    followUp = "Would you heroically save me or sprint away first?",
                    perspectives = listOf("Flying insects temporarily cancel all bravery.", "Everyone has one silly weakness.")
                ),
                ConversationQuestion(
                    id = "fun_h3", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "If we booked a surprise weekend trip tonight with zero itinerary, mountains, beach, or buzzing city?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Travel reveals pace fast — rest-seekers vs. 6 AM checklist explorers.",
                    followUp = "Window seat, aisle, or passenger-seat DJ?",
                    perspectives = listOf("Shared spontaneity builds vivid memories.", "Matching travel energy keeps holidays fun.")
                ),
                ConversationQuestion(
                    id = "fun_h4", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "Would you rather read everyone's minds for a day or disappear completely invisible for a day?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Mind reading sounds fun until you realize unfiltered thoughts would humble everyone in ten minutes.",
                    followUp = "Whose mind would you be scaredest to hear?",
                    perspectives = listOf("Some thoughts are best left unheard.", "Peace outweighs total honesty.")
                ),
                ConversationQuestion(
                    id = "fun_h5", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "If I dared you to sing karaoke completely sober tonight, what song are you grabbing the mic for?",
                    style = ConversationStyle.FLIRTY,
                    insight = "The go-to karaoke anthem says more than a personality quiz.",
                    followUp = "Are we doing a duet or solo drama?",
                    perspectives = listOf("Confidence beats hitting every note.", "Playfulness turns ordinary nights electric.")
                ),
                ConversationQuestion(
                    id = "fun_h6", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "What's the worst travel mishap you've ever endured — missed bus, lost bag, or chaotic border?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Hours stuck waiting weirdly turn strangers into temporary comedy writers.",
                    followUp = "What rule do you never break when traveling now?",
                    perspectives = listOf("Patience and snacks survive most delays.", "Disasters age into great stories.")
                ),
                ConversationQuestion(
                    id = "fun_h7", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "Hot take: is breakfast for dinner genius or deeply wrong?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Light silly debates keep tension zero and personality loud.",
                    followUp = "What meal could you happily eat four days straight?",
                    perspectives = listOf("Rules around meal clocks are totally made up.", "Comfort food beats perfection.")
                ),
                ConversationQuestion(
                    id = "fun_h8", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "If you won a mystery prize giving you one free month anywhere on earth — zero emails — where are you flying?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Notice whether you crave total quiet, culture, food, family, or adventure.",
                    followUp = "Who would you bring along?",
                    perspectives = listOf("Dream trips expose what you're genuinely missing right now.", "Rest tastes sweeter with good company.")
                ),
                ConversationQuestion(
                    id = "fun_h9", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "What's a movie, series, or song that makes you embarrassingly emotional every single time?",
                    style = ConversationStyle.DEEP,
                    insight = "Art often touches quiet grief, nostalgia, or longing we rarely say aloud.",
                    followUp = "Why do you think that one scene always gets you?",
                    perspectives = listOf("Being moved easily signals warmth.", "Shared favorites create instant inside references.")
                ),
                ConversationQuestion(
                    id = "fun_h10", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    text = "If someone made a documentary about our life right now, what hilarious title would it get?",
                    style = ConversationStyle.FUNNY,
                    insight = "Bonus points for brutal honesty and terrible subtitles.",
                    followUp = "Which actor would play you?",
                    perspectives = listOf("Humor puts current stress in proportion.", "Good storytelling spots magic inside messy seasons.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fun_h1", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    title = "The 6 AM Tourist vs. The Napper",
                    story = "You finally save up for a dream holiday together. One partner prints an hourly itinerary starting at 6:30 AM; the other wants zero alarms and slow coffee in bed till noon.",
                    questions = listOf(
                        "How do two opposite travel styles share a trip happily?",
                        "Should mornings be solo and evenings together?",
                        "Which one are you honestly?"
                    ),
                    perspectives = listOf(
                        "Mixing anchor plans with lazy breaks keeps both smiling.",
                        "Neither style is 'right' — rest looks different for everyone."
                    ),
                    stanceOptionA = "Split half-active, half-lazy days",
                    stanceOptionB = "One chooses odd days, one even"
                ),
                ConversationScenario(
                    id = "scen_fun_h2", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    title = "The Brutally Honest Friend",
                    story = "Before a big night out, your date asks 'Does this look weird on me?' — and it genuinely looks like a science experiment.",
                    questions = listOf(
                        "Tell the kind truth before walking out, or hype them up blindly?",
                        "What tone makes honest feedback feel loving instead of rude?",
                        "Does real loyalty let someone walk out looking wild?"
                    ),
                    perspectives = listOf(
                        "Gentle honesty before leaving is true kindness.",
                        "Confidence still rocks bold outfits when they genuinely love it."
                    ),
                    stanceOptionA = "Give a kind alternative suggestion",
                    stanceOptionB = "Let them shine if they love it"
                ),
                ConversationScenario(
                    id = "scen_fun_h3", topicId = "fun_hypotheticals", categoryId = "entertainment",
                    title = "One Million With a Catch",
                    story = "Someone hands you life-changing money right now — on one condition: you must leave your phone off and stay offline for an entire year with zero exceptions.",
                    questions = listOf(
                        "Would you take the deal instantly?",
                        "What part of offline life would feel hardest — banking, family, or boredom?",
                        "How would your mind change after twelve quiet months?"
                    ),
                    perspectives = listOf(
                        "Financial freedom paired with deep focus sounds unexpectedly peaceful.",
                        "Modern logistics rely heavily on staying reachable."
                    ),
                    stanceOptionA = "Take it & unplug completely",
                    stanceOptionB = "Too disruptive — decline"
                )
            )
        )
    )
)

internal fun categoryEverydaySociety(): ConversationCategory = ConversationCategory(
    id = "society",
    order = 14,
    title = "Everyday Life & Society",
    shortTitle = "Real Life",
    subtitle = "Life in Zambia, Africa & globally: cost of living, power outages, housing, youth, tradition, and safety.",
    accent = CatEspresso,
    iconKey = "public",
    topics = listOf(
        ConversationTopic(
            id = "soc_zambia_daily",
            categoryId = "society",
            title = "Life in Zambia & Africa: Costs, Power & Housing",
            description = "Cost of living, load-shedding/power cuts, rent, transport, youth unemployment, urban vs rural life, and hope.",
            keywords = listOf("zambia", "africa", "lusaka", "cost of living", "power outages", "load shedding", "rent", "transport", "unemployment", "urban", "rural"),
            contextNote = "Afrobarometer, World Bank, and ILO research consistently spotlight cost of living, energy reliability, transport, and youth employment as top daily realities across Zambia and Sub-Saharan Africa.",
            contextSource = "Afrobarometer, World Bank & ILO regional observations",
            questions = listOf(
                ConversationQuestion(
                    id = "soc_z1", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "How has the rising cost of food, fuel, and rent changed the way young people date and plan marriage?",
                    style = ConversationStyle.DIRECT,
                    insight = "Simple home dates, delayed weddings, and honest budget talks are replacing flashy spending out of sheer necessity.",
                    followUp = "What everyday cost shocks you most compared to three years ago?",
                    perspectives = listOf("Tough economies push couples toward realism early.", "Financial strain tests patience in households everywhere.")
                ),
                ConversationQuestion(
                    id = "soc_z2", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "During long power outages, what changes most inside a home — besides charging phones and cooking?",
                    style = ConversationStyle.CASUAL,
                    insight = "Small businesses lose stock, sleep suffers, solar becomes a lifeline — yet weirdly, families sometimes talk more by candlelight.",
                    followUp = "What's your best survival tip when electricity disappears right before dinner?",
                    perspectives = listOf("Energy reliability affects livelihoods far more than convenience.", "Unplugged evenings accidentally revive real conversation.")
                ),
                ConversationQuestion(
                    id = "soc_z3", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "Is it getting realistically harder for honest young people to afford land or a decent home without help?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Rent eats a huge share of starting salaries across cities from Lusaka to Nairobi, Lagos, and London.",
                    followUp = "Would you build slowly outside the city or keep renting centrally?",
                    perspectives = listOf("Patient small land plots often beat expensive city leases.", "Long commutes drain time and transport budgets too.")
                ),
                ConversationQuestion(
                    id = "soc_z4", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "Why do so many young people still feel torn between staying to build Zambia/home and migrating abroad?",
                    style = ConversationStyle.DEEP,
                    insight = "Love for home, family, and warmth pulls one way; predictable salaries, infrastructure, and global exposure pull the other.",
                    followUp = "What single change would convince most talented youth to stay?",
                    perspectives = listOf("Diaspora remittances lift families while brain drain leaves gaps.", "Wanting stability for your kids is universally human.")
                ),
                ConversationQuestion(
                    id = "soc_z5", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "What's one beautiful thing about Zambian or African community life that you never want modern city living to lose?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Showing up immediately at funerals, sharing food with neighbors, greeting elders warmly, and laughing loudly even in hard weeks.",
                    followUp = "Do apartment walls make neighbors feel like strangers now?",
                    perspectives = listOf("Warm community heals isolation that wealthier cities battle.", "Balancing community with personal privacy makes city life gentler.")
                ),
                ConversationQuestion(
                    id = "soc_z6", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "What's the funniest daily traffic, minibus, or commute moment everyone around here immediately relates to?",
                    style = ConversationStyle.FUNNY,
                    insight = "Sudden rain turning every road into a parking lot, creative shortcuts, and dramatic passenger commentary.",
                    followUp = "How many hours a week disappear on the road?",
                    perspectives = listOf("Shared daily absurdity builds instant camaraderie.", "Reliable public transport saves whole economies time.")
                ),
                ConversationQuestion(
                    id = "soc_z7", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "Could you happily live a slower, calmer rural life — growing food and breathing clean air — instead of city hustle?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Rural peace saves money and lowers noise; cities concentrate hospitals, schools, and income opportunities.",
                    followUp = "What city convenience would you miss in week one?",
                    perspectives = listOf("Remote work and solar make calmer towns more realistic.", "Access to quality clinics and jobs still anchors cities.")
                ),
                ConversationQuestion(
                    id = "soc_z8", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "How are housing and transport safety concerns quietly affecting where women and families choose to live?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Street lighting, reliable rides, and responsive policing change freedom daily — not just headlines.",
                    followUp = "What simple neighborhood fix improves everyday safety fastest?",
                    perspectives = listOf("Safe streets unlock opportunity and evening businesses.", "Looking out for neighbors strengthens everyone.")
                ),
                ConversationQuestion(
                    id = "soc_z9", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "What piece of local culture, food, or music instantly makes you feel grounded and proud?",
                    style = ConversationStyle.PERSONAL,
                    insight = "A warm pot of nshima and relish with family, classic songs, or hearing home accents after travel.",
                    followUp = "What would you serve a visitor first to show them home?",
                    perspectives = listOf("Rooted identity steadies people in a globalized world.", "Every culture holds treasures worth keeping alive.")
                ),
                ConversationQuestion(
                    id = "soc_z10", topicId = "soc_zambia_daily", categoryId = "society",
                    text = "Are young people today less patient than older generations — or just facing a tougher economy?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Blaming youth 'laziness' ignores stagnant entry wages, global inflation, and shifting digital markets — yet patience and grit still count.",
                    followUp = "Which critique of our generation feels fair, and which feels lazy?",
                    perspectives = listOf("Every generation misjudges the pressures facing the next.", "Honest effort matters even when odds feel steep.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_soc_z1", topicId = "soc_zambia_daily", categoryId = "society",
                    title = "Stay Home or Try Abroad",
                    story = "A skilled young nurse loves her family and community in Lusaka, yet constant inflation leaves her struggling to save. A recruitment agency offers a much higher salary overseas — requiring a three-year contract away from her aging mom.",
                    questions = listOf(
                        "Should she leave to secure her family's future?",
                        "What emotional costs rarely show up on the payslip?",
                        "How can home countries retain talented professionals better?"
                    ),
                    perspectives = listOf(
                        "Taking a global chance can lift an entire household.",
                        "Being far during family milestones carries quiet grief."
                    ),
                    stanceOptionA = "Go abroad & save purposefully",
                    stanceOptionB = "Stay close & build local options"
                ),
                ConversationScenario(
                    id = "scen_soc_z2", topicId = "soc_zambia_daily", categoryId = "society",
                    title = "The Blackout Business Hit",
                    story = "A small barber and salon owner loses half his daily customers during extended power outages. Investing in solar and batteries wipes out his savings right before rent is due.",
                    questions = listOf(
                        "Should he take the risk on solar power or scale down temporarily?",
                        "How do small entrepreneurs survive infrastructure shocks?",
                        "How can customers and communities support struggling local shops?"
                    ),
                    perspectives = listOf(
                        "Reliable backup power protects long-term livelihood.",
                        "Short-term debt requires careful payback math."
                    ),
                    stanceOptionA = "Invest in solar & stay reliable",
                    stanceOptionB = "Cut costs until savings rebuild"
                ),
                ConversationScenario(
                    id = "scen_soc_z3", topicId = "soc_zambia_daily", categoryId = "society",
                    title = "Renting Central vs. Building Far",
                    story = "One spouse wants to stop paying city rent and move far outside town to their unfinished plot to build slowly. The other dreads four-hour daily commutes, muddy roads, and distance from schools.",
                    questions = listOf(
                        "When is owning far out worth losing hours every day in traffic?",
                        "Should they build steadily while still renting closer for now?",
                        "What hidden costs show up when moving far out?"
                    ),
                    perspectives = listOf(
                        "Owning beats perpetual rent long-term.",
                        "Time, safety, and transport fuel matter just as much as plot deeds."
                    ),
                    stanceOptionA = "Build slowly while renting central",
                    stanceOptionB = "Move out now & save all rent"
                )
            )
        ),
        ConversationTopic(
            id = "soc_values_global",
            categoryId = "society",
            title = "Tradition, Faith, Inequality & Modern Change",
            description = "Religion, shifting gender roles, substance abuse, peer pressure, inequality, and climate/environment realities.",
            keywords = listOf("religion", "tradition", "gender roles", "substance abuse", "peer pressure", "inequality", "environment", "climate", "crime"),
            contextNote = "Global UN and WHO reports highlight rising substance misuse risks among stressed youth, climate/drought pressures on food and power, and shifting generational views on tradition.",
            contextSource = "UN, WHO & Afrobarometer social trends",
            questions = listOf(
                ConversationQuestion(
                    id = "soc_v1", topicId = "soc_values_global", categoryId = "society",
                    text = "Which traditional belief from our grandparents still brings deep wisdom today — and which one harms people now?",
                    style = ConversationStyle.DEEP,
                    insight = "Respecting roots doesn't mean keeping every rule untouched when times and empathy grow.",
                    followUp = "Who decides which traditions evolve?",
                    perspectives = listOf("Culture stays alive by adapting wisely.", "Elders preserve identity and grounding.")
                ),
                ConversationQuestion(
                    id = "soc_v2", topicId = "soc_values_global", categoryId = "society",
                    text = "Why do honest conversations about alcohol, vaping, and substance abuse matter so early among young adults?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Heavy drinking often starts as weekend fun or stress numbing before quietly taking over savings, health, and relationships.",
                    followUp = "Where is the line between socializing and escaping reality?",
                    perspectives = listOf("Peer pressure normalizes heavy habits too easily.", "Recovery thrives on support, never pure shame.")
                ),
                ConversationQuestion(
                    id = "soc_v3", topicId = "soc_values_global", categoryId = "society",
                    text = "Are shifting gender roles making modern relationships stronger — or just confusing people?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Temporary confusion happens when old scripts fade before new fair ones settle — yet partnership lets couples write what fits them.",
                    followUp = "What part of traditional roles do you still appreciate?",
                    perspectives = listOf("Flexibility allows both partners to thrive.", "Clarity around shared expectations beats unspoken assumptions.")
                ),
                ConversationQuestion(
                    id = "soc_v4", topicId = "soc_values_global", categoryId = "society",
                    text = "How big a role should religion or spirituality play in how a couple raises children and handles conflict?",
                    style = ConversationStyle.DIRECT,
                    insight = "Faith offers comfort, morals, and community for billions — while honest empathy matters whether inside or outside church.",
                    followUp = "Does differing faith passion ever feel like a dealbreaker to you?",
                    perspectives = listOf("Shared faith aligns weekly rhythms and core values.", "Respectful character stands strong across belief levels.")
                ),
                ConversationQuestion(
                    id = "soc_v5", topicId = "soc_values_global", categoryId = "society",
                    text = "Do you notice widening inequality in everyday life — private schools, clinics, and neighborhoods feeling like different worlds?",
                    style = ConversationStyle.DEEP,
                    insight = "Unequal starting lines make judging people's outcomes purely on 'effort' wildly unfair.",
                    followUp = "What responsibility do fortunate citizens owe their wider community?",
                    perspectives = listOf("Equal dignity matters regardless of postcode.", "Mentoring and fair opportunity lift communities steadily.")
                ),
                ConversationQuestion(
                    id = "soc_v6", topicId = "soc_values_global", categoryId = "society",
                    text = "With hotter seasons, droughts, and unpredictable rain affecting crops and electricity, do everyday habits even matter?",
                    style = ConversationStyle.CASUAL,
                    insight = "Big policies carry the heaviest weight — yet littering, tree cutting, wasted water, and local clean-ups shape the streets we live on right now.",
                    followUp = "What environmental change have you noticed personally since childhood?",
                    perspectives = listOf("Local stewardship keeps neighborhoods healthier.", "Systemic clean energy investments matter alongside daily habits.")
                ),
                ConversationQuestion(
                    id = "soc_v7", topicId = "soc_values_global", categoryId = "society",
                    text = "Why do people sometimes laugh off peer pressure as a teenage thing when adults feel it just as hard?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Cars, weddings, bottle service, and neighborhood gossip are just adult versions of fitting in.",
                    followUp = "When did you last say 'no, I'm good' and feel genuinely proud?",
                    perspectives = listOf("Quiet self-assurance frees budgets and peace.", "Real friends respect 'no' instantly.")
                ),
                ConversationQuestion(
                    id = "soc_v8", topicId = "soc_values_global", categoryId = "society",
                    text = "If you were leader of your city for one single year with real budget, what's the very first problem you'd fix?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Water, reliable power, streetlights, drainage, youth centers, or transit — answers expose what hurts daily.",
                    followUp = "What would citizens immediately feel in week one?",
                    perspectives = listOf("Practical basics transform dignity fast.", "Trust grows when promises stay visible.")
                ),
                ConversationQuestion(
                    id = "soc_v9", topicId = "soc_values_global", categoryId = "society",
                    text = "What's a hilarious modern etiquette rule nobody officially wrote down, yet everyone judges you for breaking?",
                    style = ConversationStyle.FUNNY,
                    insight = "Sending a 7-minute voice note unwarned, calling without texting first, or watching loud reels in a quiet room.",
                    followUp = "Which one instantly tests your patience?",
                    perspectives = listOf("Shared manners keep crowded spaces bearable.", "Calling still beats 40 rapid-fire text pings.")
                ),
                ConversationQuestion(
                    id = "soc_v10", topicId = "soc_values_global", categoryId = "society",
                    text = "Despite everything noisy happening in the world, what gives you genuine quiet hope about our generation?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "More openness about mental health, fierce creativity, kinder parenting, and questioning unfair old silences.",
                    followUp = "How do you want to contribute to a gentler world right where you stand?",
                    perspectives = listOf("Small daily kindness compounds further than headlines show.", "Cynicism feels smart; building hope takes courage.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_soc_v1", topicId = "soc_values_global", categoryId = "society",
                    title = "The Friend Who Drinks Too Much",
                    story = "Your weekend crew used to drink lightly and laugh. Lately one close friend drinks to blackout every Friday, drives recklessly, and gets angry whenever anyone gently suggests slowing down.",
                    questions = listOf(
                        "When does 'minding your business' turn into abandoning a friend?",
                        "How can friends intervene firmly without sounding preachy?",
                        "Would you take their car keys even if it ruins the night?"
                    ),
                    perspectives = listOf(
                        "Taking keys immediately protects innocent lives and your friend.",
                        "Real care handles uncomfortable anger calmly."
                    ),
                    stanceOptionA = "Take keys & speak firmly tomorrow",
                    stanceOptionB = "Involve family if pattern persists"
                ),
                ConversationScenario(
                    id = "scen_soc_v2", topicId = "soc_values_global", categoryId = "society",
                    title = "Respecting Elders vs. Modern Ethics",
                    story = "At a community meeting, a respected elder proposes handling a serious accusation quietly 'inside the family' so nobody embarrasses the neighborhood. Younger relatives insist it belongs with authorities.",
                    questions = listOf(
                        "When should tradition step back so justice and safety lead?",
                        "Why does reputation sometimes get protected over vulnerable people?",
                        "How can younger generations speak respectfully while standing firm?"
                    ),
                    perspectives = listOf(
                        "Safety and fairness must always outweigh family image.",
                        "Cultural respect never requires hiding harm."
                    ),
                    stanceOptionA = "Involve proper authorities firmly",
                    stanceOptionB = "Ensure victim safety first always"
                ),
                ConversationScenario(
                    id = "scen_soc_v3", topicId = "soc_values_global", categoryId = "society",
                    title = "Choosing Your Crowd",
                    story = "A bright young adult gets invited into a flashy circle that lives on loud nights, risky cash, and bragging — while a quieter group focuses on learning skills and steady side businesses.",
                    questions = listOf(
                        "How loudly do your five closest friends steer your next five years?",
                        "Why does the quieter circle sometimes feel 'boring' early on?",
                        "How do you shift circles without burning bridges nastily?"
                    ),
                    perspectives = listOf(
                        "Environments shape daily choices almost effortlessly.",
                        "Polite boundaries keep peace without looking arrogant."
                    ),
                    stanceOptionA = "Protect peace & outgrow loud circles",
                    stanceOptionB = "Keep casual warmth, limit exposure"
                )
            )
        )
    )
)

object ConversationLibrary {
    private val audienceByCategoryId: Map<String, Set<TalkAudience>> = mapOf(
        "romance" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.MALE_FRIEND),
        "intimacy" to setOf(TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.HUSBAND, TalkAudience.WIFE),
        "marriage" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.HUSBAND, TalkAudience.WIFE),
        "friendships" to setOf(TalkAudience.GENERAL, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.NEW_FRIEND),
        "men_challenges" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.HUSBAND, TalkAudience.MALE_FRIEND),
        "women_challenges" to setOf(TalkAudience.GENERAL, TalkAudience.GIRLFRIEND, TalkAudience.WIFE, TalkAudience.FEMALE_FRIEND),
        "family" to setOf(TalkAudience.GENERAL, TalkAudience.HUSBAND, TalkAudience.WIFE, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND),
        "education" to setOf(TalkAudience.GENERAL, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.NEW_FRIEND),
        "career" to setOf(TalkAudience.GENERAL, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND),
        "money" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.HUSBAND, TalkAudience.WIFE, TalkAudience.MALE_FRIEND),
        "social_media" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.MALE_FRIEND, TalkAudience.NEW_FRIEND),
        "mental_health" to setOf(TalkAudience.GENERAL, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.HUSBAND, TalkAudience.WIFE, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND),
        "entertainment" to setOf(TalkAudience.GENERAL, TalkAudience.NEW_FRIEND, TalkAudience.BOYFRIEND, TalkAudience.GIRLFRIEND, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND),
        "society" to setOf(TalkAudience.GENERAL, TalkAudience.MALE_FRIEND, TalkAudience.FEMALE_FRIEND, TalkAudience.NEW_FRIEND, TalkAudience.HUSBAND, TalkAudience.WIFE),
        "husband_affairs" to setOf(TalkAudience.HUSBAND),
        "wife_affairs" to setOf(TalkAudience.WIFE)
    )

    val categories: List<ConversationCategory> by lazy {
        val raw = listOf(
            categoryHusbandAffairs(),
            categoryWifeAffairs(),
            categoryRomance(),
            categoryIntimacy(),
            categoryMarriage(),
            categoryFriendships(),
            categoryMenChallenges(),
            categoryWomenChallenges(),
            categoryFamily(),
            categoryEducation(),
            categoryCareer(),
            categoryMoney(),
            categorySocialMedia(),
            categoryMentalHealth(),
            categoryFunny(),
            categoryEverydaySociety()
        )
        raw.map { cat ->
            val mappedAudiences = audienceByCategoryId[cat.id] ?: cat.audiences
            val mappedTopics = cat.topics.map { t ->
                val tAud = if (cat.id == "husband_affairs" || cat.id == "wife_affairs") mappedAudiences else mappedAudiences
                t.copy(
                    audiences = tAud,
                    questions = t.questions.map { it.copy(audiences = tAud) },
                    scenarios = t.scenarios.map { it.copy(audiences = tAud) }
                )
            }
            cat.copy(audiences = mappedAudiences, topics = mappedTopics)
        }.sortedBy { it.order }
    }

    val allTopics: List<ConversationTopic> by lazy {
        categories.flatMap { it.topics }
    }

    val allQuestions: List<ConversationQuestion> by lazy {
        allTopics.flatMap { it.questions }
    }

    val allScenarios: List<ConversationScenario> by lazy {
        allTopics.flatMap { it.scenarios }
    }

    val researchContextCards: List<ResearchContextCard> by lazy {
        listOf(
            ResearchContextCard(
                id = "ctx_youth_jobs",
                source = "ILO & World Bank",
                theme = "Youth Employment & Graduates",
                takeaway = "Young adults across Zambia and Sub-Saharan Africa face intense competition for formal entry-level jobs, reshaping marriage timelines, financial pressure, and practical skill choices.",
                linkedCategoryId = "education",
                prompt = "Is a degree still enough, or what skills truly protect someone today?"
            ),
            ResearchContextCard(
                id = "ctx_cost_power",
                source = "Afrobarometer",
                theme = "Cost of Living & Daily Infrastructure",
                takeaway = "Public opinion surveys consistently highlight inflation, housing, electricity reliability, and job creation among the everyday pressures weighing hardest on households.",
                linkedCategoryId = "society",
                prompt = "How do daily economic pressures reshape love, trust, and patience at home?"
            ),
            ResearchContextCard(
                id = "ctx_mental",
                source = "World Health Organization",
                theme = "Mental Health & Stigma",
                takeaway = "Depression, anxiety, and chronic stress affect millions of young adults globally, yet stigma and fear of appearing weak still keep many — especially men — from asking for help.",
                linkedCategoryId = "mental_health",
                prompt = "What makes it genuinely safe to say 'I am not okay' out loud?"
            ),
            ResearchContextCard(
                id = "ctx_parenting",
                source = "UNICEF",
                theme = "Modern Parenting & Digital Life",
                takeaway = "Rapid smartphone adoption changes how children and teenagers navigate comparison, privacy, and peer pressure, highlighting warm, non-violent communication at home.",
                linkedCategoryId = "family",
                prompt = "How would you protect a teenager online without losing their trust?"
            ),
            ResearchContextCard(
                id = "ctx_gender",
                source = "United Nations",
                theme = "Gender Expectations & AI Shifts",
                takeaway = "Unpaid care responsibilities, uneven safety realities, and fast-moving AI tools—including deepfakes and workplace automation—are redrawing expectations for both men and women.",
                linkedCategoryId = "women_challenges",
                prompt = "Which old gender expectation should our generation retire kindly?"
            )
        )
    }

    fun categoryById(id: String): ConversationCategory? = categories.find { it.id == id }
    fun topicById(id: String): ConversationTopic? = allTopics.find { it.id == id }
    fun questionById(id: String): ConversationQuestion? = allQuestions.find { it.id == id }
    fun scenarioById(id: String): ConversationScenario? = allScenarios.find { it.id == id }
}
