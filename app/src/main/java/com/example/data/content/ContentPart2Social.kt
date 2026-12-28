package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.ui.theme.CatOchre
import com.example.ui.theme.CatPlum
import com.example.ui.theme.CatSlateBlue

internal fun categoryFriendships(): ConversationCategory = ConversationCategory(
    id = "friendships",
    order = 4,
    title = "Male & Female Friendships",
    shortTitle = "Friendships",
    subtitle = "Blurred boundaries, hidden crushes, jealousy, money lent, loyalty, and adult friendships.",
    accent = CatOchre,
    iconKey = "group",
    topics = listOf(
        ConversationTopic(
            id = "friends_opposite",
            categoryId = "friendships",
            title = "Can Men & Women Really Just Be Friends?",
            description = "Hidden romantic feelings, late-night closeness, partner jealousy, and opposite-gender friendships after marriage.",
            keywords = listOf("friendship", "best friend", "opposite sex", "feelings", "boundaries", "emotional cheating", "jealousy", "marriage"),
            questions = listOf(
                ConversationQuestion(
                    id = "fr_o1", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Can a man and woman genuinely spend time alone with zero romantic intention?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Plenty do — yet it works best when neither person secretly hopes the door will open later.",
                    followUp = "Have you ever had an opposite-sex friendship that was completely platonic?",
                    perspectives = listOf("Mature boundaries make genuine friendship normal.", "Unspoken attraction makes 'just friends' fragile for many.")
                ),
                ConversationQuestion(
                    id = "fr_o2", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Would you be completely comfortable with your partner having a best friend of the opposite sex?",
                    style = ConversationStyle.DIRECT,
                    insight = "Comfort grows when the friend respects the relationship and nothing feels hidden.",
                    followUp = "What boundary would turn your comfort into real concern?",
                    perspectives = listOf("Healthy trust allows diverse friendships.", "Transparency makes closeness with others feel safe.")
                ),
                ConversationQuestion(
                    id = "fr_o3", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Is it actually possible to hide romantic feelings for a close friend for years?",
                    style = ConversationStyle.DEEP,
                    insight = "People do it all the time out of fear of losing the friendship — often watching them date someone else quietly.",
                    followUp = "Should someone confess feelings or protect the friendship?",
                    perspectives = listOf("Honesty gives both people clarity to move forward.", "Unrequited feelings can make staying close painful.")
                ),
                ConversationQuestion(
                    id = "fr_o4", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Can a deep friendship ever feel more meaningful than romance?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Romantic sparks fade and surge; true friendship steadies you through grief, boring Tuesdays, and change.",
                    followUp = "What separates a soulmate friend from a life partner?",
                    perspectives = listOf("Long-term romance is usually friendship plus desire.", "Platonic bonds carry unique freedom without expectation.")
                ),
                ConversationQuestion(
                    id = "fr_o5", topicId = "friends_opposite", categoryId = "friendships",
                    text = "When does venting to a close friend about your partner cross into emotional cheating?",
                    style = ConversationStyle.SERIOUS,
                    insight = "The danger zone starts when a friend receives your deepest secrets while your partner gets only your irritation.",
                    followUp = "Which relationship problems should never be shared with outsiders?",
                    perspectives = listOf("Trusted counsel keeps perspective healthy.", "Frequent complaining erodes loyalty and invites blurred lines.")
                ),
                ConversationQuestion(
                    id = "fr_o6", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Should single friendships naturally change once one or both friends get married?",
                    style = ConversationStyle.CASUAL,
                    insight = "Closeness doesn't have to disappear, though late-night calls and one-on-one routines usually adapt out of respect.",
                    followUp = "Do married friends ever drift unintentionally?",
                    perspectives = listOf("Adjusting rhythms respects a spouse's place.", "Abandoning loyal friends completely leaves couples isolated.")
                ),
                ConversationQuestion(
                    id = "fr_o7", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Have you ever suspected a partner's 'just a friend' was quietly waiting for their chance?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Intuition often picks up small tone shifts, jokes, or timing before concrete proof shows up.",
                    followUp = "How do you raise that suspicion calmly without sounding paranoid?",
                    perspectives = listOf("Observing respect for boundaries matters more than guessing motives.", "Honest partners shut down subtle disrespect gently.")
                ),
                ConversationQuestion(
                    id = "fr_o8", topicId = "friends_opposite", categoryId = "friendships",
                    text = "If your closest friend confessed they loved you tonight, what would you actually say?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "A respectful answer honors their courage without stringing them along.",
                    followUp = "Could things genuinely go back to normal after that?",
                    perspectives = listOf("Some great marriages began as honest friendships.", "Distance often helps unreturned feelings heal.")
                ),
                ConversationQuestion(
                    id = "fr_o9", topicId = "friends_opposite", categoryId = "friendships",
                    text = "What's the funniest sign that two 'just friends' are obviously flirting?",
                    style = ConversationStyle.FUNNY,
                    insight = "Excessive play-fighting, knowing every café order, and roasting each other while everyone stares awkwardly.",
                    followUp = "Do you ever notice it before they admit it?",
                    perspectives = listOf("Outsiders spot chemistry surprisingly fast.", "Sometimes warm humor really is just sibling energy.")
                ),
                ConversationQuestion(
                    id = "fr_o10", topicId = "friends_opposite", categoryId = "friendships",
                    text = "Do you think flirting slightly with a friend is harmless fun or unfair to a partner?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Intent and context decide — if you'd tone it down the second your partner walked in, it's worth pausing.",
                    followUp = "What's your personal rule for keeping things respectful?",
                    perspectives = listOf("Transparency is the simplest test of fairness.", "Light banter means different things to different personalities.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fr_1", topicId = "friends_opposite", categoryId = "friendships",
                    title = "The Secret Friendship",
                    story = "A woman is in a committed relationship but has a male friend she calls and texts every single night. Her boyfriend feels uncomfortable, but she insists nothing romantic is happening and refuses to change anything.",
                    questions = listOf(
                        "Is the boyfriend being insecure or noticing a real boundary issue?",
                        "Should she adjust how often they talk late at night?",
                        "Where should the boundaries be in opposite-gender friendships?"
                    ),
                    perspectives = listOf(
                        "Close emotional routines can compete with a romantic partnership.",
                        "Mutual trust means listening to discomfort without demanding total isolation."
                    ),
                    stanceOptionA = "Adjust late-night contact",
                    stanceOptionB = "Build trust without cutting back"
                ),
                ConversationScenario(
                    id = "scen_fr_2", topicId = "friends_opposite", categoryId = "friendships",
                    title = "The Friend Who Waited",
                    story = "Every time your partner hits a rough patch, their close opposite-sex friend takes their side instantly and subtly hints that 'you deserve someone who appreciates you more.'",
                    questions = listOf(
                        "Is that friend genuinely protective or quietly sabotaging?",
                        "How should your partner respond to comments like that?",
                        "When should interference end a friendship?"
                    ),
                    perspectives = listOf(
                        "Real friends defend dignity while avoiding stirring breakups for personal interest.",
                        "Clear boundaries protect both the relationship and honest friendship."
                    ),
                    stanceOptionA = "Confront and set boundary",
                    stanceOptionB = "End the friendship"
                ),
                ConversationScenario(
                    id = "scen_fr_3", topicId = "friends_opposite", categoryId = "friendships",
                    title = "The Five-Year Secret Crush",
                    story = "Two friends have been inseparable since university. One finally admits they've been quietly in love for years — right as the other gets engaged.",
                    questions = listOf(
                        "Was it brave to speak up or unfair timing?",
                        "Should the engaged friend tell their fiancé?",
                        "Can they remain in each other's lives peacefully?"
                    ),
                    perspectives = listOf(
                        "Holding silence forever hurts everyone — even when timing is painful.",
                        "Respecting someone's engagement sometimes means stepping away quietly."
                    ),
                    stanceOptionA = "Step back with kindness",
                    stanceOptionB = "Talk openly with fiancé"
                )
            )
        ),
        ConversationTopic(
            id = "friends_loyalty",
            categoryId = "friendships",
            title = "Loyalty, Money, Envy & Outgrowing Friends",
            description = "One-sided effort, betrayals, friends who secretly compete, lending money, and maintaining real friendships as adults.",
            keywords = listOf("loyalty", "betrayal", "borrowing", "competition", "one-sided", "adult friendship", "outgrowing", "envy"),
            questions = listOf(
                ConversationQuestion(
                    id = "fr_l1", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "How do you quietly realize a friend is secretly competing with you instead of cheering for you?",
                    style = ConversationStyle.DIRECT,
                    insight = "Backhanded compliments, sudden silence on good news, and rushing to top every win tell you plenty.",
                    followUp = "Do you pull back quietly or confront them directly?",
                    perspectives = listOf("Real friends celebrate wins without shrinking themselves.", "Sometimes insecurity, not malice, fuels awkward reactions.")
                ),
                ConversationQuestion(
                    id = "fr_l2", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "Why is making and keeping close friends so much harder after school ends?",
                    style = ConversationStyle.CASUAL,
                    insight = "Work, commutes, bills, and family eat the effortless daily proximity that school once handed us.",
                    followUp = "When did you last make a brand-new genuine friend?",
                    perspectives = listOf("Adult friendships require deliberate scheduling.", "Smaller circles often hold deeper trust than huge crowds.")
                ),
                ConversationQuestion(
                    id = "fr_l3", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "What is your rule for lending money to friends who always promise to pay 'month end'?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Many people only lend amounts they could afford to treat as a gift — otherwise unpaid loans quietly ruin trust.",
                    followUp = "Have you ever lost a good friendship over borrowed money?",
                    perspectives = listOf("Clear written terms prevent resentment.", "Helping genuinely matters when friends hit real crises.")
                ),
                ConversationQuestion(
                    id = "fr_l4", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "If you feel like you're always texting first, how many times do you stop trying?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Life gets busy — yet consistently one-sided effort slowly reveals who still values the bond.",
                    followUp = "Could a friend be going through something quiet instead of ignoring you?",
                    perspectives = listOf("Grace leaves room for hard seasons.", "Reciprocity keeps friendships fair and energized.")
                ),
                ConversationQuestion(
                    id = "fr_l5", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "Do you owe a long-time friend an explanation when you outgrow them, or is drifting kinder?",
                    style = ConversationStyle.DEEP,
                    insight = "Harmful betrayals deserve clear boundaries; gentle seasons simply fading sometimes hurt less than a formal breakup speech.",
                    followUp = "What's the healthiest friendship ending you've seen?",
                    perspectives = listOf("Closure respects years of shared history.", "Not every faded connection needs confrontation.")
                ),
                ConversationQuestion(
                    id = "fr_l6", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "Should a loyal friend always back you up — even when you're clearly wrong?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Backing you in public while telling you the hard truth in private is one of the rarest gifts in life.",
                    followUp = "Who in your life tells you the truth even when it stings?",
                    perspectives = listOf("Yes-people flatter you right into bad decisions.", "Timing and tone separate loving correction from public shame.")
                ),
                ConversationQuestion(
                    id = "fr_l7", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "What's the pettiest betrayal that still makes you shake your head when you think of it?",
                    style = ConversationStyle.FUNNY,
                    insight = "Shared outfits never returned, group chat screenshots leaked, or mysterious sudden 'busy' weekends.",
                    followUp = "Can you laugh about it now or is it still unforgivable?",
                    perspectives = listOf("Small betrayals reveal habits early.", "Time makes ridiculous drama oddly funny.")
                ),
                ConversationQuestion(
                    id = "fr_l8", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "If a close friend shared your secret with just their spouse, did they betray your trust?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Couples often share almost everything — meaning friends should be crystal clear when something is strictly private.",
                    followUp = "Do you automatically assume married friends share secrets at home?",
                    perspectives = listOf("Spouses share daily life, so expectations need stating upfront.", "Real confidence means keeping a friend's pain strictly between you.")
                ),
                ConversationQuestion(
                    id = "fr_l9", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "Have you ever felt quietly jealous of a friend who reached a milestone before you?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Envy doesn't make you evil — it's human, especially when you're working just as hard. Naming it shrinks it.",
                    followUp = "How do you cheer sincerely while still wrestling with impatience?",
                    perspectives = listOf("Someone else's win doesn't reduce your future.", "Honesty with yourself keeps jealousy from turning bitter.")
                ),
                ConversationQuestion(
                    id = "fr_l10", topicId = "friends_loyalty", categoryId = "friendships",
                    text = "What makes you feel instantly grateful for the people in your corner?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "The friend who drops off soup, remembers an interview, or sits quietly when you have no words.",
                    followUp = "Have you told them lately how much that meant?",
                    perspectives = listOf("Loyalty shows up in small unglamorous moments.", "Saying gratitude out loud deepens good bonds.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fr_l1", topicId = "friends_loyalty", categoryId = "friendships",
                    title = "The Friend Who Never Repays",
                    story = "Your longtime friend borrows money every few months for genuine emergencies, pays back half once in a while, and then posts photos eating out at expensive spots.",
                    questions = listOf(
                        "Should you confront them or just stop lending?",
                        "How can you say no without sounding cruel?",
                        "Does money reveal character faster than words?"
                    ),
                    perspectives = listOf(
                        "Generosity without boundaries breeds silent resentment.",
                        "Saying no cleanly preserves dignity on both sides."
                    ),
                    stanceOptionA = "Stop lending completely",
                    stanceOptionB = "Have one honest talk first"
                ),
                ConversationScenario(
                    id = "scen_fr_l2", topicId = "friends_loyalty", categoryId = "friendships",
                    title = "The Leaked Voice Note",
                    story = "You sent a trusted friend a frustrated voice note venting about your boss. Days later, you discover they forwarded it to another colleague as gossip — and now your workplace feels icy.",
                    questions = listOf(
                        "Is that an automatic end to the friendship?",
                        "How much responsibility rests on you for venting in audio?",
                        "Can trust survive carelessness once?"
                    ),
                    perspectives = listOf(
                        "Spreading private trust at work puts someone's livelihood at risk.",
                        "Digital messages live forever, so caution always pays."
                    ),
                    stanceOptionA = "End the friendship",
                    stanceOptionB = "Keep them at a distance"
                ),
                ConversationScenario(
                    id = "scen_fr_l3", topicId = "friends_loyalty", categoryId = "friendships",
                    title = "The Silent Promotion",
                    story = "You announce exciting career news to your tight group of friends. Two celebrate loudly, while your closest friend changes the subject and disappears from the chat for a week.",
                    questions = listOf(
                        "Should you check if they're quietly struggling?",
                        "Why does success sometimes strain old friendships?",
                        "How do you handle friendships at different life speeds?"
                    ),
                    perspectives = listOf(
                        "Sometimes silence comes from private overwhelm, not hatred.",
                        "Healthy friendships have room for both grief and celebration."
                    ),
                    stanceOptionA = "Check in with warmth",
                    stanceOptionB = "Match their distance"
                )
            )
        )
    )
)

internal fun categoryMenChallenges(): ConversationCategory = ConversationCategory(
    id = "men_challenges",
    order = 5,
    title = "Challenges Faced by Men",
    shortTitle = "Men's Pressures",
    subtitle = "Providing financially, loneliness, emotional silence, fatherhood, rejection, and quiet vulnerability.",
    accent = CatSlateBlue,
    iconKey = "shield",
    topics = listOf(
        ConversationTopic(
            id = "men_pressure",
            categoryId = "men_challenges",
            title = "Providing, Unemployment & Being Judged by Money",
            description = "The weight to solve every problem, always pay on dates, appear successful, and stay steady during job loss.",
            keywords = listOf("men", "provider", "unemployment", "money", "pay", "pressure", "success", "income", "rejection"),
            contextNote = "Labor organizations note that persistent youth unemployment and informal work put intense financial pressure on young men expected to provide early.",
            contextSource = "International Labour Organization & Afrobarometer themes",
            questions = listOf(
                ConversationQuestion(
                    id = "men_p1", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "Why are men still expected to solve everyone's problems — even when they're falling apart themselves?",
                    style = ConversationStyle.DEEP,
                    insight = "Many boys grow up praised for being useful rather than cared for as human beings with limits.",
                    followUp = "Who checks on the strongest man in your family?",
                    perspectives = listOf("Tradition taught men endurance and protection.", "Expecting invincibility isolates men quietly.")
                ),
                ConversationQuestion(
                    id = "men_p2", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "Is a man's value judged too harshly by his income, car, and possessions?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Dating and social status often tie manhood to cash — making broke seasons feel like total personal failure.",
                    followUp = "When do you think ambition stops being healthy and starts becoming pressure?",
                    perspectives = listOf("Financial stability is a practical concern for future families.", "Reducing human worth to a payslip overlooks loyalty and character.")
                ),
                ConversationQuestion(
                    id = "men_p3", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "Can a man be financially struggling right now and still be a genuinely good partner?",
                    style = ConversationStyle.DIRECT,
                    insight = "Effort, honesty, emotional care, and reliability aren't bought with money — though long-term planning still matters.",
                    followUp = "What makes someone 'struggling but building' instead of 'complacent'?",
                    perspectives = listOf("Many strong couples grew from tight budgets.", "Consistent action matters more than big promises.")
                ),
                ConversationQuestion(
                    id = "men_p4", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "Should a man always be expected to pay when dating — even when his partner earns more?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Chivalry feels nice, yet automatic financial rules strain men who are honestly trying to build.",
                    followUp = "How does a couple share date costs without making it awkward?",
                    perspectives = listOf("Taking turns feels fairer in modern economies.", "Some couples enjoy traditional gestures when budgets allow.")
                ),
                ConversationQuestion(
                    id = "men_p5", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "What quietly happens inside a man's head when he loses his job while supporting a family?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Unemployment attacks identity, sleep, and dignity — not just the household budget.",
                    followUp = "How can a partner genuinely support him without making him feel small?",
                    perspectives = listOf("Respect and teamwork preserve dignity during job loss.", "Silence and shame make searching for work even harder.")
                ),
                ConversationQuestion(
                    id = "men_p6", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "How much quiet competition happens between men around jobs, women, and status?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Comparison pushes some men forward while leaving others stressed, indebted, or pretending online.",
                    followUp = "When did you stop trying to impress other guys?",
                    perspectives = listOf("Healthy ambition inspires growth.", "Constant rivalry prevents genuine brotherhood.")
                ),
                ConversationQuestion(
                    id = "men_p7", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "Why does romantic rejection sting differently when men are expected to always make the first move?",
                    style = ConversationStyle.CASUAL,
                    insight = "Putting yourself out there takes courage; handling a polite 'no' calmly takes emotional maturity.",
                    followUp = "What's the kindest way to reject someone clearly?",
                    perspectives = listOf("Direct kindness spares false hope.", "Respecting 'no' gracefully says everything about a man.")
                ),
                ConversationQuestion(
                    id = "men_p8", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "If a man lost half his income overnight, what would he fear losing first — comfort or respect?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Many men admit they can survive eating simpler food; losing respect at home cuts far deeper.",
                    followUp = "How do you show someone respect beyond what they provide?",
                    perspectives = listOf("True love honors character above payslips.", "Open money talks calm fear faster than hiding bills.")
                ),
                ConversationQuestion(
                    id = "men_p9", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "What's a funny unrealistic expectation men sometimes put on themselves to look 'cool'?",
                    style = ConversationStyle.FUNNY,
                    insight = "Refusing to ask for directions, pretending the suitcase isn't heavy, or acting calm while totally lost.",
                    followUp = "What small habit makes you instantly drop the tough act?",
                    perspectives = listOf("Laughing at ego makes life lighter.", "Confidence doesn't need constant performance.")
                ),
                ConversationQuestion(
                    id = "men_p10", topicId = "men_pressure", categoryId = "men_challenges",
                    text = "What's one sentence a man rarely hears that would mean the world to him?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "'You don't have to carry everything alone — I'm proud of how hard you try.'",
                    followUp = "When was the last time you felt truly appreciated without earning it?",
                    perspectives = listOf("Specific appreciation lifts hidden exhaustion.", "Warm words matter just as much to men as anyone.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_men_1", topicId = "men_pressure", categoryId = "men_challenges",
                    title = "The Unemployed Graduate",
                    story = "A young man graduates from university but spends over a year job-hunting and doing small gigs. His girlfriend begins complaining that he isn't financially responsible enough to talk about marriage.",
                    questions = listOf(
                        "Is her concern reasonable or unfair?",
                        "How long should someone wait for a partner who is genuinely trying?",
                        "Can love survive long financial struggles?"
                    ),
                    perspectives = listOf(
                        "Wanting financial stability before marriage is practical, not selfish.",
                        "Job markets are tough, and effort shouldn't be confused with laziness."
                    ),
                    stanceOptionA = "Wait if effort is real",
                    stanceOptionB = "Pause marriage plans for now"
                ),
                ConversationScenario(
                    id = "scen_men_2", topicId = "men_pressure", categoryId = "men_challenges",
                    title = "The Financial Provider",
                    story = "A man covers rent, dates, and transport for most of the relationship. The moment his business hits a rough patch and he cuts back spending, his partner suddenly grows distant and irritable.",
                    questions = listOf(
                        "Was the relationship built mainly on financial support?",
                        "Should dating involve carrying another adult's full expenses?",
                        "What does real partnership look like during lean months?"
                    ),
                    perspectives = listOf(
                        "Sudden distance during hardship reveals shallow commitment.",
                        "Sometimes fear and poor communication about money trigger tension."
                    ),
                    stanceOptionA = "Have a blunt loyalty talk",
                    stanceOptionB = "Walk away and protect peace"
                ),
                ConversationScenario(
                    id = "scen_men_3", topicId = "men_pressure", categoryId = "men_challenges",
                    title = "The Hidden Layoff",
                    story = "Fearing shame, a father loses his job and leaves home dressed for work every morning for a month while borrowing quietly to cover bills — instead of telling his wife.",
                    questions = listOf(
                        "Why do men feel so ashamed to admit financial failure to their partner?",
                        "How should his wife react when she discovers the truth?",
                        "How does silence make a crisis twice as hard?"
                    ),
                    perspectives = listOf(
                        "Empathy opens honest teamwork; anger drives deeper hiding.",
                        "Marriage requires facing bad news together early."
                    ),
                    stanceOptionA = "Lead with empathy first",
                    stanceOptionB = "Address the dishonesty firmly"
                )
            )
        ),
        ConversationTopic(
            id = "men_emotions",
            categoryId = "men_challenges",
            title = "Loneliness, Vulnerability, Fatherhood & Mental Health",
            description = "Why men suppress emotions, opening up safely, male friendships, raising kids, and asking for help.",
            keywords = listOf("loneliness", "vulnerability", "emotions", "masculinity", "fatherhood", "mental health", "silence", "therapy"),
            questions = listOf(
                ConversationQuestion(
                    id = "men_e1", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "Why do so many men struggle to express hurt, fear, or sadness in plain words?",
                    style = ConversationStyle.DEEP,
                    insight = "From childhood, boys often learn anger is acceptable while tears get mocked — leaving stress trapped inside.",
                    followUp = "Were you taught how to name what you're feeling growing up?",
                    perspectives = listOf("Vulnerability feels risky if it was mocked before.", "Naming feelings helps prevent silent burnout.")
                ),
                ConversationQuestion(
                    id = "men_e2", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "Do men actually experience loneliness just as deeply as women — just more quietly?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Many adult men have buddies for football and laughs, yet nobody to call when grief or panic hits.",
                    followUp = "Who would you genuinely call at 2 AM if life fell apart?",
                    perspectives = listOf("Deeper male friendships save lives and lower isolation.", "Asking 'how are you really doing?' opens closed doors.")
                ),
                ConversationQuestion(
                    id = "men_e3", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "Have you ever opened up emotionally to someone and later had it used against you in an argument?",
                    style = ConversationStyle.DIRECT,
                    insight = "Nothing makes a person shut down faster than watching a painful secret get thrown back during a fight.",
                    followUp = "What restores trust after that happens?",
                    perspectives = listOf("Safe vulnerability requires mutual protection.", "Holding back forever keeps love shallow too.")
                ),
                ConversationQuestion(
                    id = "men_e4", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "What does being a great father look like today beyond simply paying school fees?",
                    style = ConversationStyle.DEEP,
                    insight = "Presence, patience, listening, apologizing when wrong, and showing love to their mother shape kids for life.",
                    followUp = "What's one thing your own father did right — or one thing you'd do differently?",
                    perspectives = listOf("Financial provision matters, yet emotional absence leaves gaps.", "Present fathers build lasting confidence in children.")
                ),
                ConversationQuestion(
                    id = "men_e5", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "Why do some people still treat men seeking counselling as 'weak'?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Facing hard truths with professional help takes more courage than numbing pain with silence or substances.",
                    followUp = "What helps normalize asking for help among brothers and friends?",
                    perspectives = listOf("Old norms equated silence with strength.", "Mental fitness deserves the same care as physical fitness.")
                ),
                ConversationQuestion(
                    id = "men_e6", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "What's the biggest misconception women sometimes have about what men actually think or feel?",
                    style = ConversationStyle.CASUAL,
                    insight = "Men overthink, replay conversations, remember compliments for years, and worry about failing far more than they show.",
                    followUp = "And what's one thing men often misunderstand about women?",
                    perspectives = listOf("Honest curiosity beats sweeping stereotypes.", "Both sides carry unspoken fears.")
                ),
                ConversationQuestion(
                    id = "men_e7", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "Do men get complimented rarely enough that one sincere compliment sticks for years?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Yes — many men remember a genuine compliment about their smile, effort, or kindness years later.",
                    followUp = "What's a compliment you still remember?",
                    perspectives = listOf("Appreciation softens guardedness.", "Kindness costs nothing and lingers.")
                ),
                ConversationQuestion(
                    id = "men_e8", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "When do you find it easiest to talk honestly — face to face, walking, or driving side by side?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Many people open up twice as fast without intense eye contact during a calm walk or drive.",
                    followUp = "What makes you shut down in a serious talk?",
                    perspectives = listOf("Environment shapes honesty.", "Low-pressure timing invites real answers.")
                ),
                ConversationQuestion(
                    id = "men_e9", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "If you could trade lives with a woman for one week, what would surprise you most?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Walking home at dusk, social scrutiny over looks and age, and juggling invisible daily tasks.",
                    followUp = "And what do you think would surprise her most about being a man?",
                    perspectives = listOf("Empathy deepens fast when we imagine daily realities.", "Both genders carry unique, heavy expectations.")
                ),
                ConversationQuestion(
                    id = "men_e10", topicId = "men_emotions", categoryId = "men_challenges",
                    text = "What's the funniest way guys show affection without ever saying 'I care about you'?",
                    style = ConversationStyle.FUNNY,
                    insight = "Insulting each other, fixing a broken tire silently, sending a single meme, or paying for lunch without mentioning it.",
                    followUp = "Could you ever imagine saying 'I appreciate you, bro' completely straight-faced?",
                    perspectives = listOf("Action often speaks where words feel shy.", "Saying warmth directly feels surprisingly freeing.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_men_e1", topicId = "men_emotions", categoryId = "men_challenges",
                    title = "The Friend Who Stopped Laughing",
                    story = "One of your normally loud, funny male friends has quietly gone missing from group plans, drinks more alone, and laughs off questions saying 'I'm fine, just busy.'",
                    questions = listOf(
                        "Should friends respect his privacy or insist on checking in personally?",
                        "What's the best way to ask someone struggling if they're okay?",
                        "Why do men hide behind jokes when overwhelmed?"
                    ),
                    perspectives = listOf(
                        "Gentle persistence shows someone they aren't alone.",
                        "Listening without immediately lecturing invites real honesty."
                    ),
                    stanceOptionA = "Show up in person calmly",
                    stanceOptionB = "Send honest, low-pressure message"
                ),
                ConversationScenario(
                    id = "scen_men_e2", topicId = "men_emotions", categoryId = "men_challenges",
                    title = "Crying in Front of Your Partner",
                    story = "After losing his father, a man breaks down crying in front of his girlfriend. Later he worries he looked 'weak' and starts pulling back to act tough again.",
                    questions = listOf(
                        "Why do men fear vulnerability lowers attraction?",
                        "How does genuine emotional openness affect respect?",
                        "What response helps someone feel safe grieving?"
                    ),
                    perspectives = listOf(
                        "Grief and honesty reflect strength and humanity, not weakness.",
                        "Partners who protect safe space deepen lifelong loyalty."
                    ),
                    stanceOptionA = "Reassure & hold him close",
                    stanceOptionB = "Talk openly about vulnerability"
                ),
                ConversationScenario(
                    id = "scen_men_e3", topicId = "men_emotions", categoryId = "men_challenges",
                    title = "The Pressure to Marry Now",
                    story = "At 28, a hardworking man is saving steadily for stability, yet elders keep teasing him about still being single and questioning why he hasn't settled down yet.",
                    questions = listOf(
                        "Is marriage timing a personal choice or a community milestone?",
                        "How do men resist rushing into wrong marriages from pressure?",
                        "What matters more: age or readiness?"
                    ),
                    perspectives = listOf(
                        "Elders often mean well and worry about loneliness.",
                        "Rushing lifelong vows to satisfy talk usually ends painfully."
                    ),
                    stanceOptionA = "Wait until genuinely ready",
                    stanceOptionB = "Be open to starting sooner"
                )
            )
        )
    )
)

internal fun categoryWomenChallenges(): ConversationCategory = ConversationCategory(
    id = "women_challenges",
    order = 6,
    title = "Challenges Faced by Women",
    shortTitle = "Women's Pressures",
    subtitle = "Double standards, marriage timelines, safety, emotional labour, career balance, and financial independence.",
    accent = CatPlum,
    iconKey = "auto_awesome",
    topics = listOf(
        ConversationTopic(
            id = "women_society",
            categoryId = "women_challenges",
            title = "Double Standards, Beauty & Marriage Timelines",
            description = "Social judgement around age, appearance, past relationships, safety, and blaming women for mistreatment.",
            keywords = listOf("women", "pressure to marry", "beauty standards", "double standards", "safety", "harassment", "social media", "age"),
            contextNote = "UN Women and Afrobarometer surveys consistently highlight how social expectations, unpaid care work, and safety concerns affect women unevenly across regions.",
            contextSource = "UN & Afrobarometer gender equality research themes",
            questions = listOf(
                ConversationQuestion(
                    id = "wom_s1", topicId = "women_society", categoryId = "women_challenges",
                    text = "Why are women still judged far more harshly than men for their dating or sexual history?",
                    style = ConversationStyle.DIRECT,
                    insight = "Double standards survive when communities praise boldness in men while shaming the exact same humanity in women.",
                    followUp = "Have you ever caught yourself thinking differently depending on gender?",
                    perspectives = listOf("Unfair norms take conscious unlearning.", "Respect and fairness should apply identically to everyone.")
                ),
                ConversationQuestion(
                    id = "wom_s2", topicId = "women_society", categoryId = "women_challenges",
                    text = "Why do families put a ticking countdown on women's age and marriage?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Concern about biology blends with loud gossip — leaving many women rushed toward wrong partners.",
                    followUp = "What's the worst piece of unsolicited marriage advice you've heard?",
                    perspectives = listOf("Wishing someone family joy is loving until it turns into pressure.", "Better married late and peaceful than early and miserable.")
                ),
                ConversationQuestion(
                    id = "wom_s3", topicId = "women_society", categoryId = "women_challenges",
                    text = "Why are women sometimes blamed when a man mistreats or cheats on them?",
                    style = ConversationStyle.SERIOUS,
                    insight = "'What did you do to push him away?' shifts responsibility away from the adult who chose to cause harm.",
                    followUp = "What needs to change in how families counsel women after betrayal?",
                    perspectives = listOf("Every adult is accountable for their own choices.", "Support and safety should always come before blame.")
                ),
                ConversationQuestion(
                    id = "wom_s4", topicId = "women_society", categoryId = "women_challenges",
                    text = "What everyday safety precautions do women take that men almost never have to think about?",
                    style = ConversationStyle.DEEP,
                    insight = "Sharing live locations, checking locks, carrying keys defensively, choosing lit streets, and reading moods carefully.",
                    followUp = "What small action from a man immediately makes a space feel safer?",
                    perspectives = listOf("Listening closely builds real empathy.", "Everyone deserves freedom to move safely.")
                ),
                ConversationQuestion(
                    id = "wom_s5", topicId = "women_society", categoryId = "women_challenges",
                    text = "How much pressure does social media put on women's bodies, skin, and lifestyles today?",
                    style = ConversationStyle.CASUAL,
                    insight = "Filtered perfection makes ordinary real bodies and normal budgets feel suddenly 'not enough.'",
                    followUp = "What helps you feel genuinely confident offline?",
                    perspectives = listOf("Real presence outshines edited images.", "Curating who you follow protects self-esteem.")
                ),
                ConversationQuestion(
                    id = "wom_s6", topicId = "women_society", categoryId = "women_challenges",
                    text = "What pressure do women carry every day that men usually miss completely?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Balancing warmth without looking weak, remembering every family detail, and being judged on appearance before competence.",
                    followUp = "Which expectation exhausts you most?",
                    perspectives = listOf("Asking open questions uncovers invisible weight.", "Sharing emotional labor frees up real energy.")
                ),
                ConversationQuestion(
                    id = "wom_s7", topicId = "women_society", categoryId = "women_challenges",
                    text = "If women could ban one annoying question asked at family gatherings forever, what should it be?",
                    style = ConversationStyle.FUNNY,
                    insight = "'When are you bringing someone home?' or 'Have you gained weight?' top nearly every list.",
                    followUp = "What witty reply actually shuts it down politely?",
                    perspectives = listOf("Humor protects peace during intrusive conversations.", "Kindness means asking people about their joys, not just milestones.")
                ),
                ConversationQuestion(
                    id = "wom_s8", topicId = "women_society", categoryId = "women_challenges",
                    text = "When a woman speaks firmly at work, why is she called 'difficult' while a man is called 'decisive'?",
                    style = ConversationStyle.DIRECT,
                    insight = "Double standards show up in language long before policy.",
                    followUp = "Have you seen that play out in school or an office?",
                    perspectives = listOf("Competence deserves equal respect regardless of tone bias.", "Fair teams judge actions, not gender stereotypes.")
                ),
                ConversationQuestion(
                    id = "wom_s9", topicId = "women_society", categoryId = "women_challenges",
                    text = "How should a friend respond when a woman says she's experiencing harassment at work or on transport?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Believe her calmly, ask how she wants to be supported, and avoid minimizing or blaming her clothes.",
                    followUp = "Why do people stay silent when they witness harassment?",
                    perspectives = listOf("Active bystander support changes culture fast.", "Harassment is never provoked by politeness or style.")
                ),
                ConversationQuestion(
                    id = "wom_s10", topicId = "women_society", categoryId = "women_challenges",
                    text = "What makes you feel most deeply admired — beyond compliments about appearance?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Noticing someone's mind, humor, resilience, kindness, and calm judgment lingers longer than comments about looks.",
                    followUp = "Which compliment makes you light up immediately?",
                    perspectives = listOf("Seeing the whole person deepens romance.", "Physical attraction feels richer alongside true respect.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_wom_1", topicId = "women_society", categoryId = "women_challenges",
                    title = "The 'Keep the Peace' Family Talk",
                    story = "After discovering her husband has been repeatedly disrespectful and unfaithful, Grace confides in her elders. Instead of addressing his behavior, they advise her to 'be more patient, pray harder, and keep your home.'",
                    questions = listOf(
                        "Why do families sometimes silence women to protect appearances?",
                        "How can elders offer wisdom without excusing harm?",
                        "What does real accountability look like in a family?"
                    ),
                    perspectives = listOf(
                        "Family mediation works only when both people are held to the same standard.",
                        "Dignity and emotional safety should never be sacrificed for gossip."
                    ),
                    stanceOptionA = "Demand equal accountability",
                    stanceOptionB = "Seek neutral counselling"
                ),
                ConversationScenario(
                    id = "scen_wom_2", topicId = "women_society", categoryId = "women_challenges",
                    title = "Turning 30 Unmarried",
                    story = "A thriving, kind 30-year-old woman loves her career and wants a healthy partner — not just anyone. At every wedding, relatives whisper that she's 'too picky' and running out of time.",
                    questions = listOf(
                        "Is knowing your standards 'being picky' or self-respect?",
                        "How does fear of missing out lead people into unhappy marriages?",
                        "How do you handle family pressure gracefully?"
                    ),
                    perspectives = listOf(
                        "Reasonable standards protect a lifetime of peace.",
                        "Unrealistic checklists exist too — clarity separates core values from fluff."
                    ),
                    stanceOptionA = "Hold out for real compatibility",
                    stanceOptionB = "Stay open to surprising matches"
                ),
                ConversationScenario(
                    id = "scen_wom_3", topicId = "women_society", categoryId = "women_challenges",
                    title = "The Office Comment",
                    story = "During a meeting, a senior manager makes an inappropriate joke about a female colleague's outfit. Everyone laughs nervously to keep things smooth, leaving her embarrassed and unsure whether to report it.",
                    questions = listOf(
                        "Why is silence in the room just as harmful as the joke?",
                        "What's the safest way for a coworker to step in?",
                        "How can workplaces build genuine respect?"
                    ),
                    perspectives = listOf(
                        "Speaking up early prevents harassment from escalating.",
                        "Support from peers lowers the fear of retaliation."
                    ),
                    stanceOptionA = "Back her publicly / report it",
                    stanceOptionB = "Support her privately on next steps"
                )
            )
        ),
        ConversationTopic(
            id = "women_independence",
            categoryId = "women_challenges",
            title = "Financial Independence, Career & Motherhood",
            description = "Earning more than a partner, sacrificing careers, unpaid household labour, and balancing ambition with family.",
            keywords = listOf("independence", "career", "motherhood", "salary", "unpaid labour", "household", "sacrifice", "dependence"),
            questions = listOf(
                ConversationQuestion(
                    id = "wom_i1", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Is financial independence essential for women — even inside a happy marriage?",
                    style = ConversationStyle.DIRECT,
                    insight = "Having your own earning power protects dignity in crises, lowers pressure on a husband, and keeps marriage a choice rather than a trap.",
                    followUp = "Does earning your own money change how safe you feel in love?",
                    perspectives = listOf("Independence gives security and partnership balance.", "Some couples freely choose one primary earner when mutual respect and access to finances are guaranteed.")
                ),
                ConversationQuestion(
                    id = "wom_i2", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Can a woman earn significantly more than her husband without creating tension?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "It thrives when both treat the income as 'ours' and value character above ego — tension starts when money becomes a weapon or insecurity.",
                    followUp = "Would it bother you honestly if your partner out-earned you?",
                    perspectives = listOf("Secure partners cheer every raise in the home.", "Unspoken pride can sour uneven incomes fast.")
                ),
                ConversationQuestion(
                    id = "wom_i3", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Should women ever be expected to give up their careers automatically after marriage or kids?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Stepping back works beautifully when chosen freely and protected fairly — never when forced by expectation.",
                    followUp = "What safeguards should a stay-at-home parent always have?",
                    perspectives = listOf("Parenting full-time is priceless work deserving respect and shared savings.", "Supporting both partners' dreams keeps marriages resilient.")
                ),
                ConversationQuestion(
                    id = "wom_i4", topicId = "women_independence", categoryId = "women_challenges",
                    text = "How much unpaid emotional labour goes into keeping a home running smoothly?",
                    style = ConversationStyle.DEEP,
                    insight = "Tracking birthdays, groceries, doctor visits, school forms, and family tensions takes mental space even before chores begin.",
                    followUp = "Which invisible task could you take off someone's plate this week?",
                    perspectives = listOf("Sharing mental load brings instant relief.", "Invisible care often goes unnoticed until someone is exhausted.")
                ),
                ConversationQuestion(
                    id = "wom_i5", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Is 'having it all' — thriving career, present mother, calm home — a realistic goal or an exhausting myth?",
                    style = ConversationStyle.DEEP,
                    insight = "Most people thrive in seasons with real help — not by doing everything alone flawlessly.",
                    followUp = "What support makes balancing work and family genuinely possible?",
                    perspectives = listOf("Teamwork and village support make ambition sustainable.", "Dropping perfection lowers mom guilt.")
                ),
                ConversationQuestion(
                    id = "wom_i6", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Why is a woman with ambition sometimes told she'll 'intimidate men'?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "The right partner feels inspired by drive, not threatened by it.",
                    followUp = "Does shrinking yourself to fit someone's comfort ever end well?",
                    perspectives = listOf("Confidence attracts secure people.", "Ambition still pairs well with warmth and humility for everyone.")
                ),
                ConversationQuestion(
                    id = "wom_i7", topicId = "women_independence", categoryId = "women_challenges",
                    text = "Why do pregnancy and early childcare responsibilities still fall so heavily on women?",
                    style = ConversationStyle.DIRECT,
                    insight = "Biology explains pregnancy, not changing every diaper or missing every career opportunity for years afterward.",
                    followUp = "How can fathers step in actively from day one?",
                    perspectives = listOf("Shared parenting bonds kids with both parents.", "Fair workplace leave helps families thrive.")
                ),
                ConversationQuestion(
                    id = "wom_i8", topicId = "women_independence", categoryId = "women_challenges",
                    text = "What's the funniest advice someone ever gave you about 'keeping a partner happy'?",
                    style = ConversationStyle.FUNNY,
                    insight = "Old tips can range from genuinely sweet to wildly outdated.",
                    followUp = "What simple thing actually keeps *you* happy in a relationship?",
                    perspectives = listOf("Respect and laughter beat outdated rulebooks.", "Real love listens to the actual person.")
                ),
                ConversationQuestion(
                    id = "wom_i9", topicId = "women_independence", categoryId = "women_challenges",
                    text = "If you won enough money to never work again, would you still pursue a passion or project?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Purpose keeps the mind alive long after bills stop being stressful.",
                    followUp = "What project would you start first?",
                    perspectives = listOf("Financial freedom unlocks creativity.", "Rest matters too before jumping into the next goal.")
                ),
                ConversationQuestion(
                    id = "wom_i10", topicId = "women_independence", categoryId = "women_challenges",
                    text = "How has watching your mother or sisters shaped what you want from love and work?",
                    style = ConversationStyle.PERSONAL,
                    insight = "We inherit both strengths we cherish and sacrifices we vow to handle differently.",
                    followUp = "What strength from the women in your life do you admire most?",
                    perspectives = listOf("Honoring past generations doesn't mean repeating their hardships.", "Gratitude and growth sit side by side.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_wom_i1", topicId = "women_independence", categoryId = "women_challenges",
                    title = "The Promotion Dilemma",
                    story = "A married mother receives a dream promotion that pays more but requires occasional travel. Her husband feels uncomfortable and says she should prioritize being home with their young children.",
                    questions = listOf(
                        "Would the reaction be the same if the father received that offer?",
                        "How can couples creatively share travel and childcare?",
                        "Should one spouse always put career second?"
                    ),
                    perspectives = listOf(
                        "Both parents' ambitions deserve equal seriousness and planning.",
                        "Temporary trade-offs can work when both choose them freely."
                    ),
                    stanceOptionA = "Take the role & co-plan home",
                    stanceOptionB = "Pause until kids are older"
                ),
                ConversationScenario(
                    id = "scen_wom_i2", topicId = "women_independence", categoryId = "women_challenges",
                    title = "Out-Earning the Husband",
                    story = "When Ruth gets promoted above her husband's salary, he stops letting her contribute visibly to bills and becomes prickly whenever money is mentioned in front of friends.",
                    questions = listOf(
                        "Is his discomfort rooted in pride, culture, or fear of feeling unneeded?",
                        "How should Ruth reassure him without shrinking her success?",
                        "How should money be discussed respectfully?"
                    ),
                    perspectives = listOf(
                        "Insecurity softens with reassurance and open teamwork.",
                        "Neither partner should feel pressured to hide hard-earned achievements."
                    ),
                    stanceOptionA = "Talk openly & treat money as ours",
                    stanceOptionB = "Give each other clear bill roles"
                ),
                ConversationScenario(
                    id = "scen_wom_i3", topicId = "women_independence", categoryId = "women_challenges",
                    title = "The Stay-at-Home Vulnerability",
                    story = "After ten years raising children full-time with zero personal income, a wife realizes she can't leave an unhappy home easily because she has no savings, resume, or safety net.",
                    questions = listOf(
                        "Why should homemakers always have access to personal savings and skills?",
                        "How can couples financially protect the partner who steps back?",
                        "Does society undervalue caregiving work?"
                    ),
                    perspectives = listOf(
                        "Caregiving is economic value that deserves formal protection.",
                        "Keeping skills alive benefits the whole family."
                    ),
                    stanceOptionA = "Share savings & career cushion",
                    stanceOptionB = "Maintain part-time skills too"
                )
            )
        )
    )
)
