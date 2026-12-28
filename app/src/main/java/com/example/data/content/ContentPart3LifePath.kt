package com.example.data.content

import com.example.data.model.ConversationCategory
import com.example.data.model.ConversationQuestion
import com.example.data.model.ConversationScenario
import com.example.data.model.ConversationStyle
import com.example.data.model.ConversationTopic
import com.example.ui.theme.CatCopper
import com.example.ui.theme.CatOlive
import com.example.ui.theme.CatTeal

internal fun categoryFamily(): ConversationCategory = ConversationCategory(
    id = "family",
    order = 7,
    title = "Family & Parenting",
    shortTitle = "Family",
    subtitle = "Black tax, aging parents, sibling rivalry, discipline, step-parenting, secrets, and inheritance.",
    accent = CatOlive,
    iconKey = "family_restroom",
    topics = listOf(
        ConversationTopic(
            id = "family_duty",
            categoryId = "family",
            title = "Supporting Parents, Siblings & Family Boundaries",
            description = "Financial expectations, 'black tax', caring for sick relatives, family secrets, and inheritance tensions.",
            keywords = listOf("family", "parents", "black tax", "siblings", "secrets", "inheritance", "ageing", "relatives", "duty"),
            contextNote = "Across Africa and many tight-knit societies, young earners often balance personal goals with supporting parents, siblings' tuition, and extended relatives.",
            contextSource = "Afrobarometer & World Bank household dynamics themes",
            questions = listOf(
                ConversationQuestion(
                    id = "fam_d1", topicId = "family_duty", categoryId = "family",
                    text = "Where is the healthy line between gratefully supporting your parents and sacrificing your own future?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Loving your family deeply and setting a realistic monthly budget can exist side by side.",
                    followUp = "Have you ever felt guilty saying 'not this month' to someone you love?",
                    perspectives = listOf("Supporting elders honors sacrifices they made.", "Ignoring savings keeps the whole family vulnerable across generations.")
                ),
                ConversationQuestion(
                    id = "fam_d2", topicId = "family_duty", categoryId = "family",
                    text = "Is it wrong to refuse financial help to an able-bodied relative who refuses to budget or work?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Helping during genuine emergencies differs sharply from funding chronic irresponsibility.",
                    followUp = "When does 'helping' quietly turn into enabling?",
                    perspectives = listOf("Family unity matters during real crises.", "Firm boundaries push adults toward self-reliance.")
                ),
                ConversationQuestion(
                    id = "fam_d3", topicId = "family_duty", categoryId = "family",
                    text = "Why do sibling rivalries that started at age ten still linger quietly into adulthood?",
                    style = ConversationStyle.DEEP,
                    insight = "Unspoken comparisons over grades, money, or 'the favorite child' often echo for decades.",
                    followUp = "What role did you play in your family growing up — the fixer, rebel, or quiet one?",
                    perspectives = listOf("Naming old hurts lets adult siblings start fresh.", "Different paths don't have to mean competing.")
                ),
                ConversationQuestion(
                    id = "fam_d4", topicId = "family_duty", categoryId = "family",
                    text = "Should parents always tell adult children the truth about painful family secrets?",
                    style = ConversationStyle.DIRECT,
                    insight = "Secrets kept to 'protect' often do bigger damage when discovered by accident during grief or legal matters.",
                    followUp = "Would you rather know a hard truth early or keep a comfortable illusion?",
                    perspectives = listOf("Truth helps adults process their identity honestly.", "Timing and gentleness still matter.")
                ),
                ConversationQuestion(
                    id = "fam_d5", topicId = "family_duty", categoryId = "family",
                    text = "Why do inheritance conversations turn loving families into enemies the day someone passes away?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Unwritten wills leave room for old resentments, fear, and cultural disputes to collide right inside grief.",
                    followUp = "Should every adult write a clear will while young and healthy?",
                    perspectives = listOf("Clear planning protects surviving spouses and children.", "Talking about mortality feels uncomfortable until silence causes chaos.")
                ),
                ConversationQuestion(
                    id = "fam_d6", topicId = "family_duty", categoryId = "family",
                    text = "If a parent grew too sick to live alone, would you move them in or share paid care with siblings?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Caregiving takes immense patience and teamwork — one sibling shouldn't quietly absorb the whole burden.",
                    followUp = "What happens when the closest sibling does all the work while others send advice?",
                    perspectives = listOf("Home care honors dignity and family closeness.", "Shared funding and respite prevent caregiver burnout.")
                ),
                ConversationQuestion(
                    id = "fam_d7", topicId = "family_duty", categoryId = "family",
                    text = "How much personal ambition is fair to delay when your family needs you right now?",
                    style = ConversationStyle.DEEP,
                    insight = "Sometimes stepping up for a season builds character; losing your whole path permanently breeds resentment.",
                    followUp = "How do you honor family without disappearing inside their expectations?",
                    perspectives = listOf("Mutual sacrifice holds families together.", "Thriving yourself also lifts your family higher long-term.")
                ),
                ConversationQuestion(
                    id = "fam_d8", topicId = "family_duty", categoryId = "family",
                    text = "What's a funny unspoken rule that existed in your childhood home?",
                    style = ConversationStyle.FUNNY,
                    insight = "The fancy plates nobody could touch, turning off the TV when guests arrived, or silent mom stares.",
                    followUp = "Have you accidentally caught yourself repeating it as an adult?",
                    perspectives = listOf("Shared nostalgia warms up deep talks.", "Childhood quirks shape how we run our own homes.")
                ),
                ConversationQuestion(
                    id = "fam_d9", topicId = "family_duty", categoryId = "family",
                    text = "What family disagreement taught you the most about who you really are?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Standing firm respectfully teaches adulthood faster than almost anything else.",
                    followUp = "Were you able to stay loving while disagreeing?",
                    perspectives = listOf("Healthy boundaries allow real affection.", "Walking away briefly beats saying cruel things.")
                ),
                ConversationQuestion(
                    id = "fam_d10", topicId = "family_duty", categoryId = "family",
                    text = "What tradition from your family would you definitely pass on to your own home?",
                    style = ConversationStyle.CASUAL,
                    insight = "Sunday meals, checking on grandparents, loud storytelling, or keeping the door open to neighbors.",
                    followUp = "And what habit stops with your generation?",
                    perspectives = listOf("We get to choose what to carry forward.", "Honoring roots leaves room for healthier habits.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fam_1", topicId = "family_duty", categoryId = "family",
                    title = "The Sibling Tuition Request",
                    story = "Chipo just started her first steady job and wants to save for her own deposit. Her parents ask her to pay her younger brother's full private university fees, even though her older brother earns more and refuses.",
                    questions = listOf(
                        "Should Chipo shoulder the burden alone out of guilt?",
                        "How can siblings divide family responsibilities fairly?",
                        "Does birth order unfairly load eldest or agreeable children?"
                    ),
                    perspectives = listOf(
                        "Helping family succeed feels deeply meaningful.",
                        "Fair contribution protects the giver from quiet burnout."
                    ),
                    stanceOptionA = "Split proportionally among siblings",
                    stanceOptionB = "Offer only what budget allows"
                ),
                ConversationScenario(
                    id = "scen_fam_2", topicId = "family_duty", categoryId = "family",
                    title = "The Unwritten Will",
                    story = "After a father passes suddenly without a will, relatives claim part of the house he built with his wife, arguing traditional inheritance rules while his widow and children fear losing their home.",
                    questions = listOf(
                        "Whose security should come first when a spouse passes?",
                        "How do families blend cultural respect with legal fairness?",
                        "Why do couples avoid writing wills early?"
                    ),
                    perspectives = listOf(
                        "Surviving spouses and dependent children deserve primary protection.",
                        "Written wills eliminate painful disputes during grief."
                    ),
                    stanceOptionA = "Prioritize widow & kids always",
                    stanceOptionB = "Honor clear documented wishes"
                ),
                ConversationScenario(
                    id = "scen_fam_3", topicId = "family_duty", categoryId = "family",
                    title = "The Interfering Relative",
                    story = "An aunt constantly criticizes your partner's cooking, income, and background every time you visit — and gets offended whenever you defend your partner, saying you've become 'disrespectful.'",
                    questions = listOf(
                        "Is defending your partner calmly disrespectful to elders?",
                        "Should you confront the aunt privately or limit visits?",
                        "What tone earns respect while keeping boundaries firm?"
                    ),
                    perspectives = listOf(
                        "Respecting elders doesn't require tolerating cruelty to a partner.",
                        "Calm, private honesty works better than public arguments."
                    ),
                    stanceOptionA = "Address privately & firmly",
                    stanceOptionB = "Limit visits to protect peace"
                )
            )
        ),
        ConversationTopic(
            id = "family_parenting",
            categoryId = "family",
            title = "Raising Children, Discipline & Screens",
            description = "Parenting values, modern discipline, teenagers, phones, single parenting, step-parenting, and divorce impact.",
            keywords = listOf("parenting", "children", "discipline", "teenagers", "technology", "single parent", "step-parent", "divorce"),
            contextNote = "UNICEF emphasizes that supportive, non-violent parenting and safe digital habits strongly shape children's emotional health and confidence.",
            contextSource = "UNICEF — Parenting & child well-being themes",
            questions = listOf(
                ConversationQuestion(
                    id = "fam_p1", topicId = "family_parenting", categoryId = "family",
                    text = "Do you believe physical punishment works, or does talking and clear consequences raise wiser kids?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Fear often produces quick obedience in front of parents and hiding behind their backs.",
                    followUp = "What discipline from your childhood taught you the most — and which just made you scared?",
                    perspectives = listOf("Structure and firm boundaries help kids feel secure.", "Non-violent guidance builds trust and self-control.")
                ),
                ConversationQuestion(
                    id = "fam_p2", topicId = "family_parenting", categoryId = "family",
                    text = "At what age should a child get their own smartphone and social media?",
                    style = ConversationStyle.CASUAL,
                    insight = "Kids gain knowledge and connection online, yet comparison, strangers, and sleep loss come early too.",
                    followUp = "Would you check your teenager's messages for safety, or respect privacy?",
                    perspectives = listOf("Delayed access protects early confidence and focus.", "Teaching digital wisdom matters more than pure bans.")
                ),
                ConversationQuestion(
                    id = "fam_p3", topicId = "family_parenting", categoryId = "family",
                    text = "What's the hardest thing about being a single parent that couples often underestimate?",
                    style = ConversationStyle.DEEP,
                    insight = "Never having a second adult to tap in during fever nights, school fees, or quiet burnout.",
                    followUp = "How can communities genuinely support single parents without judgment?",
                    perspectives = listOf("Single parents carry double roles quietly.", "Respect beats pity or stereotypes.")
                ),
                ConversationQuestion(
                    id = "fam_p4", topicId = "family_parenting", categoryId = "family",
                    text = "How should a step-parent earn respect without trying to replace the biological parent?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Patience, consistency, kindness, and backing the biological parent calmly win kids far faster than demanding authority.",
                    followUp = "Should step-parents discipline directly or let the biological parent lead early on?",
                    perspectives = listOf("Respect grows from warmth and reliability over time.", "Clear co-parenting alignment protects kids from loyalty guilt.")
                ),
                ConversationQuestion(
                    id = "fam_p5", topicId = "family_parenting", categoryId = "family",
                    text = "What's one thing parents often apologize for far too rarely to their own children?",
                    style = ConversationStyle.DEEP,
                    insight = "Losing their temper unfairly, breaking a promise, or blaming a child for adult stress.",
                    followUp = "Does apologizing weaken authority or teach humility?",
                    perspectives = listOf("Kids learn accountability fastest from watching parents own mistakes.", "Honest apologies strengthen lifelong closeness.")
                ),
                ConversationQuestion(
                    id = "fam_p6", topicId = "family_parenting", categoryId = "family",
                    text = "What's one belief about raising kids you swear you'll never copy from the previous generation?",
                    style = ConversationStyle.DIRECT,
                    insight = "'Because I said so', ignoring mental health, or comparing children loudly to cousins.",
                    followUp = "And what strict rule from your parents do you now secretly respect?",
                    perspectives = listOf("Every generation refines what worked.", "Understanding our parents softens bitterness without excusing hurt.")
                ),
                ConversationQuestion(
                    id = "fam_p7", topicId = "family_parenting", categoryId = "family",
                    text = "If we raised a teenager who lied about where they went on Friday night, how would you react first?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Checking safety first, then asking why they hid it — calm curiosity keeps them honest next time.",
                    followUp = "How do you balance strict rules with letting teens learn independence?",
                    perspectives = listOf("Consequences teach responsibility.", "Safety comes before punishment when teens make risky choices.")
                ),
                ConversationQuestion(
                    id = "fam_p8", topicId = "family_parenting", categoryId = "family",
                    text = "What's the funniest trouble you ever got into as a kid that your parents still mention?",
                    style = ConversationStyle.FUNNY,
                    insight = "Broken windows, forged notes, terrible cooking experiments, or blaming the youngest sibling.",
                    followUp = "Did you admit it right away or invent a wild story?",
                    perspectives = listOf("Mischief makes the best family stories years later.", "Kids are surprisingly creative under pressure.")
                ),
                ConversationQuestion(
                    id = "fam_p9", topicId = "family_parenting", categoryId = "family",
                    text = "If your child grew up choosing a completely different career or life from your dream, how would you handle it?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Children flourish when guided with love rather than pushed to live a parent's unlived ambitions.",
                    followUp = "How much did your parents shape your current path?",
                    perspectives = listOf("Parents want stability out of love.", "Children deserve ownership of their adult purpose.")
                ),
                ConversationQuestion(
                    id = "fam_p10", topicId = "family_parenting", categoryId = "family",
                    text = "What quality would make you proudest to see in your own future child?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Kindness when nobody's watching, quiet courage, curiosity, and knowing they are always loved home.",
                    followUp = "What do you think we'd be surprisingly good at teaching a kid?",
                    perspectives = listOf("Character outlasts trophies or exam scores.", "Home warmth anchors children through a noisy world.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_fam_p1", topicId = "family_parenting", categoryId = "family",
                    title = "Good Cop, Strict Cop",
                    story = "One parent believes kids learn from freedom and warm talks; the other believes strict rules and sharp discipline prepare them for a tough world. They argue openly in front of their ten-year-old.",
                    questions = listOf(
                        "Why does disagreeing in front of kids confuse them?",
                        "How can parents blend warmth and firmness?",
                        "Who should adjust first?"
                    ),
                    perspectives = listOf(
                        "Warmth without boundaries causes drift; firmness without warmth causes fear.",
                        "Presenting a united front calmly builds trust."
                    ),
                    stanceOptionA = "Debate privately, unite in front",
                    stanceOptionB = "Let each lead on agreed rules"
                ),
                ConversationScenario(
                    id = "scen_fam_p2", topicId = "family_parenting", categoryId = "family",
                    title = "The Secret Phone",
                    story = "You discover your 14-year-old has a second hidden social media account talking to older strangers who send compliments and money gifts.",
                    questions = listOf(
                        "Should you confiscate the phone immediately or talk calmly first?",
                        "Why do teens crave validation online?",
                        "How do you keep safety open without driving them deeper into hiding?"
                    ),
                    perspectives = listOf(
                        "Online grooming is a real danger requiring swift protection.",
                        "Understanding their emotional need helps prevent repeat risks."
                    ),
                    stanceOptionA = "Remove access & investigate safely",
                    stanceOptionB = "Talk calmly before setting limits"
                ),
                ConversationScenario(
                    id = "scen_fam_p3", topicId = "family_parenting", categoryId = "family",
                    title = "Stepping Into Step-Parenting",
                    story = "A stepfather buys uniforms and pays fees for his partner's son, yet during an argument the teenager yells 'You're not even my real dad!'",
                    questions = listOf(
                        "How should the mother respond in that moment?",
                        "How can the stepfather react with maturity without shutting down?",
                        "What helps blended families build real belonging?"
                    ),
                    perspectives = listOf(
                        "Kids often test safety during grief or change.",
                        "Consistent respect and mom's backing heal loyalty tension over time."
                    ),
                    stanceOptionA = "Mom sets clear respect boundary",
                    stanceOptionB = "Step back & give space calmly"
                )
            )
        )
    )
)

internal fun categoryEducation(): ConversationCategory = ConversationCategory(
    id = "education",
    order = 8,
    title = "Education & University Life",
    shortTitle = "Education",
    subtitle = "Degrees vs practical skills, campus relationships, cheating, exam pressure, and post-grad reality.",
    accent = CatCopper,
    iconKey = "school",
    topics = listOf(
        ConversationTopic(
            id = "edu_value",
            categoryId = "education",
            title = "Degrees, Skills & Life After Graduation",
            description = "Is university still worth it, unemployment after graduating, grades vs intelligence, and choosing a career.",
            keywords = listOf("university", "degree", "skills", "graduation", "unemployment", "career", "intelligence", "parents", "pressure"),
            contextNote = "International Labour Organization and regional education reports note a widening gap between rising graduate numbers and formal entry-level jobs, spotlighting practical skills.",
            contextSource = "ILO & World Bank youth employment themes",
            questions = listOf(
                ConversationQuestion(
                    id = "edu_v1", topicId = "edu_value", categoryId = "education",
                    text = "Is a university degree still worth the money and years — or are practical skills winning?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Degrees still open regulated careers like medicine and law, while coding, trades, sales, and entrepreneurship often earn faster.",
                    followUp = "If you started over at 18, would you pick the same path?",
                    perspectives = listOf("Formal education builds networks and structured thinking.", "Skills + hustle often outpace certificates alone.")
                ),
                ConversationQuestion(
                    id = "edu_v2", topicId = "edu_value", categoryId = "education",
                    text = "Would you happily marry someone who never went to university if they're smart, driven, and kind?",
                    style = ConversationStyle.DIRECT,
                    insight = "Emotional maturity, curiosity, and work ethic don't require a graduation gown.",
                    followUp = "Do families still quietly judge partners by academic titles?",
                    perspectives = listOf("Character and shared vision outweigh certificates.", "Some still value shared academic backgrounds.")
                ),
                ConversationQuestion(
                    id = "edu_v3", topicId = "edu_value", categoryId = "education",
                    text = "Why do so many hardworking graduates still struggle to land their first proper job?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Slow job creation, 'experience required' traps, limited internships, and theory-heavy courses collide right at graduation.",
                    followUp = "What should universities teach that they completely miss?",
                    perspectives = listOf("Job markets need stronger internships and industry links.", "Building real side projects sets applicants apart early.")
                ),
                ConversationQuestion(
                    id = "edu_v4", topicId = "edu_value", categoryId = "education",
                    text = "Is academic performance actually a good measure of real-world intelligence?",
                    style = ConversationStyle.DEEP,
                    insight = "Exams reward memory under a clock — not wisdom, creativity, empathy, street smarts, or leadership.",
                    followUp = "Who's the smartest person you know who struggled in school?",
                    perspectives = listOf("Strong study discipline signals reliability.", "Intelligence comes in far more forms than test papers.")
                ),
                ConversationQuestion(
                    id = "edu_v5", topicId = "edu_value", categoryId = "education",
                    text = "Should friends ever report each other for exam cheating or buying fake papers?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Loyalty pulls one way; fairness — and future doctors, engineers, or accountants holding fake skills — pulls the other.",
                    followUp = "Does cheating hurt everyone else or just the cheater later?",
                    perspectives = listOf("Integrity matters most in professions affecting public safety.", "Snitching on a close friend feels wrenching; direct confrontation comes first.")
                ),
                ConversationQuestion(
                    id = "edu_v6", topicId = "edu_value", categoryId = "education",
                    text = "What career did your parents push you toward — and did you actually want it?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Parents often equate medicine, law, or accounting with safety, sometimes missing a child's real gift.",
                    followUp = "How do you tell loving parents you want a different road?",
                    perspectives = listOf("Parents fear hardship for their children.", "Long-term excellence favors genuine aptitude and interest.")
                ),
                ConversationQuestion(
                    id = "edu_v7", topicId = "edu_value", categoryId = "education",
                    text = "What's the funniest nightmare about group assignments you actually survived?",
                    style = ConversationStyle.FUNNY,
                    insight = "Five names on the cover, one person doing slides at 3 AM, and the silent member presenting boldly.",
                    followUp = "Were you the carrier, editor, or the moral-support snack buyer?",
                    perspectives = listOf("Group projects accidentally prepare everyone for office politics.", "Clear deadlines save friendships.")
                ),
                ConversationQuestion(
                    id = "edu_v8", topicId = "edu_value", categoryId = "education",
                    text = "If you got one free year to study anything purely for joy — zero exams — what would it be?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Pure curiosity reveals passions buried under bill-paying pragmatism.",
                    followUp = "What stops you from dabbling in it now?",
                    perspectives = listOf("Lifelong learning keeps minds sharp.", "Not every interest needs to turn into a side hustle.")
                ),
                ConversationQuestion(
                    id = "edu_v9", topicId = "edu_value", categoryId = "education",
                    text = "How badly does exam anxiety really hurt bright students?",
                    style = ConversationStyle.DEEP,
                    insight = "Freeze response, sleepless nights, and family pressure make capable minds blank out when it counts.",
                    followUp = "What helped you breathe through high-stakes deadlines?",
                    perspectives = listOf("Continuous assessment measures learning far more fairly.", "Steady preparation and rest calm panic better than cramming.")
                ),
                ConversationQuestion(
                    id = "edu_v10", topicId = "edu_value", categoryId = "education",
                    text = "What's one random campus or school memory that still makes you grin?",
                    style = ConversationStyle.CASUAL,
                    insight = "Late hostel chats, shared instant noodles, sudden rain sprints, and friendships born during exams.",
                    followUp = "Do you still talk to those friends?",
                    perspectives = listOf("Shared struggle bonds students quickly.", "School memories remind us how far we've come.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_edu_1", topicId = "edu_value", categoryId = "education",
                    title = "The Degree vs. The Business",
                    story = "A student realizes their degree isn't inspiring them and wants to pause their final year to scale a profitable small business. Their parents paid dearly and threaten to withdraw all support if they quit.",
                    questions = listOf(
                        "Should they finish the last year as insurance or leap immediately?",
                        "How can parents judge entrepreneurship fairly?",
                        "Is finishing something you started always wiser?"
                    ),
                    perspectives = listOf(
                        "Finishing one final year preserves a permanent backup credential.",
                        "Momentum in a real business can be rare and worth seizing."
                    ),
                    stanceOptionA = "Finish the final year first",
                    stanceOptionB = "Test business aggressively now"
                ),
                ConversationScenario(
                    id = "scen_edu_2", topicId = "edu_value", categoryId = "education",
                    title = "The Free Rider in the Group",
                    story = "Your close friend contributes zero paragraphs to a major graded project yet expects their name listed alongside yours because they're stressed with personal drama.",
                    questions = listOf(
                        "Should compassion excuse zero contribution?",
                        "Is removing their name harsh or fair?",
                        "How do you support a friend without risking your own grade?"
                    ),
                    perspectives = listOf(
                        "Honesty about personal limits beats silently dumping work on friends.",
                        "Real emergencies deserve empathy once, not repeated habits."
                    ),
                    stanceOptionA = "Give them one fair small task",
                    stanceOptionB = "Be honest with lecturer/leave off"
                ),
                ConversationScenario(
                    id = "scen_edu_3", topicId = "edu_value", categoryId = "education",
                    title = "Campus Financial Pressure",
                    story = "A struggling student watches roommates afford outings, gadgets, and nice clothes easily, and feels tempted by shortcuts or risky money schemes just to fit in.",
                    questions = listOf(
                        "Why does campus peer pressure hit finances so hard?",
                        "What helps students accept humble student seasons without shame?",
                        "How do real friendships handle unequal student budgets?"
                    ),
                    perspectives = listOf(
                        "Student life is meant for building, not pretending to be wealthy.",
                        "Honest friends adjust plans to match everyone's pocket."
                    ),
                    stanceOptionA = "Live humble & protect future",
                    stanceOptionB = "Take honest part-time work"
                )
            )
        ),
        ConversationTopic(
            id = "edu_campus",
            categoryId = "education",
            title = "Campus Dating, Power Boundaries & Living With Peers",
            description = "University romances, hostel drama, student-lecturer power lines, and balancing study with love.",
            keywords = listOf("campus", "lecturer", "boundaries", "accommodation", "roommates", "university dating", "relationships"),
            questions = listOf(
                ConversationQuestion(
                    id = "edu_c1", topicId = "edu_campus", categoryId = "education",
                    text = "Are campus relationships usually practice for adulthood — or do some genuinely last?",
                    style = ConversationStyle.CASUAL,
                    insight = "Growing together shapes values deeply, yet post-grad cities and jobs test who adapts together.",
                    followUp = "Do you know a couple who survived right from campus?",
                    perspectives = listOf("Shared seasons build great memories.", "Changing rapidly in your early 20s can pull couples apart.")
                ),
                ConversationQuestion(
                    id = "edu_c2", topicId = "edu_campus", categoryId = "education",
                    text = "Can a romantic relationship between a lecturer and their own student ever truly be fair or consensual?",
                    style = ConversationStyle.SERIOUS,
                    insight = "When one person controls grades, progression, and references, power is severely unequal — risking favoritism and coercion.",
                    followUp = "Why do strict professional boundaries protect both students and staff?",
                    perspectives = listOf("Power imbalances undermine free consent.", "Fair institutions ban grading-authority relationships strictly.")
                ),
                ConversationQuestion(
                    id = "edu_c3", topicId = "edu_campus", categoryId = "education",
                    text = "What's the quickest way a roommate ruins everyone's peace in student accommodation?",
                    style = ConversationStyle.FUNNY,
                    insight = "Unwashed dishes multiplying life forms, 2 AM loud phone calls, and mysterious disappearing groceries.",
                    followUp = "Were you the neat freak or the relaxed one?",
                    perspectives = listOf("Living with strangers builds patience fast.", "Clear house rules prevent loud fights.")
                ),
                ConversationQuestion(
                    id = "edu_c4", topicId = "edu_campus", categoryId = "education",
                    text = "Did watching older students handle heartbreak teach you anything you still remember?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Failing an exam over a breakup or bouncing back stronger leaves quiet lessons.",
                    followUp = "Would you tell younger students to focus on books, love, or balance?",
                    perspectives = listOf("Love shouldn't derail future independence.", "Learning emotional maturity early prevents harsher mistakes later.")
                ),
                ConversationQuestion(
                    id = "edu_c5", topicId = "edu_campus", categoryId = "education",
                    text = "How much does choosing the wrong friend group in university actually change your future?",
                    style = ConversationStyle.DEEP,
                    insight = "Your inner circle quietly normalizes your study habits, spending, ambition, and standards.",
                    followUp = "Who pushed you to aim higher without lecturing?",
                    perspectives = listOf("Good peers multiply opportunity.", "Curiosity and drive still steer your own choices.")
                ),
                ConversationQuestion(
                    id = "edu_c6", topicId = "edu_campus", categoryId = "education",
                    text = "Is dating someone in the exact same class romantic or asking for chaos after a breakup?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Cute during study dates; intensely awkward sitting across from them during final exams if it ends.",
                    followUp = "Would you still risk it for crazy chemistry?",
                    perspectives = listOf("Proximity sparks genuine connections.", "Boundaries help if things shift.")
                ),
                ConversationQuestion(
                    id = "edu_c7", topicId = "edu_campus", categoryId = "education",
                    text = "Why do students who shine at campus suddenly feel totally lost the week after graduation?",
                    style = ConversationStyle.DEEP,
                    insight = "For sixteen years life handed a syllabus and timetable — suddenly there's no next grade assigned.",
                    followUp = "What helped you navigate that quiet transition?",
                    perspectives = listOf("Uncertainty after graduation is completely normal.", "Small daily routines restore confidence.")
                ),
                ConversationQuestion(
                    id = "edu_c8", topicId = "edu_campus", categoryId = "education",
                    text = "Should students report abuse of power by a lecturer even if they fear failing a course?",
                    style = ConversationStyle.DIRECT,
                    insight = "Safe anonymous reporting channels exist specifically so students aren't forced to choose between grades and dignity.",
                    followUp = "How can classmates stand together safely?",
                    perspectives = listOf("Documenting facts and reporting collectively adds protection.", "Institutions owe students safe learning spaces.")
                ),
                ConversationQuestion(
                    id = "edu_c9", topicId = "edu_campus", categoryId = "education",
                    text = "If you could redo one campus weekend knowing what you know now, what would you do?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Less stress over petty gossip, more laughs, deeper conversations, and taking one brave shot.",
                    followUp = "What risk would you finally take?",
                    perspectives = listOf("Presence turns ordinary years into treasured memories.", "Small regrets point toward how to live now.")
                ),
                ConversationQuestion(
                    id = "edu_c10", topicId = "edu_campus", categoryId = "education",
                    text = "What does campus life quietly teach you about people that no textbook ever could?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Who stays humble, who keeps secrets, how to cook on a tiny budget, and who shows up when you're sick.",
                    followUp = "What's one human lesson you learned the funny way?",
                    perspectives = listOf("Real character shows in shared daily life.", "Community shapes resilience.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_edu_c1", topicId = "edu_campus", categoryId = "education",
                    title = "Grades for Favors",
                    story = "A bright student suddenly gets called to a lecturer's office late in the afternoon with hints that 'passing this tough course can be easy if you're cooperative.'",
                    questions = listOf(
                        "Why should institutions enforce zero-tolerance rules here?",
                        "How can friends support someone facing academic coercion safely?",
                        "What evidence or reporting channels help protect students?"
                    ),
                    perspectives = listOf(
                        "Academic exploitation is never the student's fault.",
                        "Collective reporting and trusted mentors lower fear of retaliation."
                    ),
                    stanceOptionA = "Document & report through channels",
                    stanceOptionB = "Involve trusted faculty ally first"
                ),
                ConversationScenario(
                    id = "scen_edu_c2", topicId = "edu_campus", categoryId = "education",
                    title = "The Campus Couple After Graduation",
                    story = "Two university sweethearts graduate — one lands a strong job in a new city, the other struggles back home. Resentment and distance slowly creep into their calls.",
                    questions = listOf(
                        "Should one delay their opportunity to stay nearby?",
                        "How do couples survive uneven starting speeds?",
                        "When is letting go kinder than dragging things out?"
                    ),
                    perspectives = listOf(
                        "Growing career gaps require patience and honest plans.",
                        "Sacrificing a rare early job can breed regret later."
                    ),
                    stanceOptionA = "Take the job & plan long distance",
                    stanceOptionB = "Re-evaluate commitment honestly"
                ),
                ConversationScenario(
                    id = "scen_edu_c3", topicId = "edu_campus", categoryId = "education",
                    title = "The Roommate Who Borrows Everything",
                    story = "Your hostel roommate regularly wears your clothes, eats your groceries without asking, and brings overnight guests right before your biggest exam.",
                    questions = listOf(
                        "Should you set strict locks or confront calmly first?",
                        "Why do nice people wait until they explode?",
                        "What early agreement keeps shared living peaceful?"
                    ),
                    perspectives = listOf(
                        "Early calm boundaries keep minor friction from turning ugly.",
                        "Respecting shared space matters even between close friends."
                    ),
                    stanceOptionA = "Lay firm rules calmly today",
                    stanceOptionB = "Plan to move rooms next term"
                )
            )
        )
    )
)

internal fun categoryCareer(): ConversationCategory = ConversationCategory(
    id = "career",
    order = 9,
    title = "Employment, Career & Business",
    shortTitle = "Work & Business",
    subtitle = "Office politics, favouritism, workplace romance, side hustles, partnerships, and working abroad.",
    accent = CatTeal,
    iconKey = "work",
    topics = listOf(
        ConversationTopic(
            id = "career_workplace",
            categoryId = "career",
            title = "Office Politics, Bosses & Workplace Boundaries",
            description = "Job hunting, favouritism, discrimination, difficult managers, workplace romance, and work-life balance.",
            keywords = listOf("career", "job", "office politics", "favouritism", "boss", "salary", "workplace romance", "harassment", "balance"),
            questions = listOf(
                ConversationQuestion(
                    id = "car_w1", topicId = "career_workplace", categoryId = "career",
                    text = "Is dating someone you work closely with exciting — or a career disaster waiting to happen?",
                    style = ConversationStyle.FLIRTY,
                    insight = "Daily collaboration sparks real chemistry; breakups and reporting lines turn awkward fast.",
                    followUp = "Would it matter if one of you was the other's manager?",
                    perspectives = listOf("Many happy couples met at work.", "Clear boundaries and HR transparency reduce risk.")
                ),
                ConversationQuestion(
                    id = "car_w2", topicId = "career_workplace", categoryId = "career",
                    text = "Why do hard workers often get handed extra work while louder self-promoters get the promotion?",
                    style = ConversationStyle.DIRECT,
                    insight = "Visibility and communication matter almost as much as competence inside large organizations.",
                    followUp = "Do you struggle to speak proudly about your own achievements?",
                    perspectives = listOf("Quiet excellence deserves fairer evaluation.", "Sharing your wins calmly helps leaders see your impact.")
                ),
                ConversationQuestion(
                    id = "car_w3", topicId = "career_workplace", categoryId = "career",
                    text = "Should you ever tell coworkers your real salary — or keep payslips strictly private?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Pay transparency exposes unfair gaps, yet envy and office drama spike quickly in close teams.",
                    followUp = "How would you react finding out a peer doing less earns way more?",
                    perspectives = listOf("Openness helps employees negotiate fairly.", "Privacy protects personal peace from gossip.")
                ),
                ConversationQuestion(
                    id = "car_w4", topicId = "career_workplace", categoryId = "career",
                    text = "How soon can you tell a workplace is genuinely toxic instead of just having a busy week?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Constant dread on Sunday night, public shaming, broken promises, and zero respect after hours are loud signals.",
                    followUp = "Have you ever stayed too long in a job purely for security?",
                    perspectives = listOf("Saving an exit cushion helps people leave safely.", "Health suffers when stress never switches off.")
                ),
                ConversationQuestion(
                    id = "car_w5", topicId = "career_workplace", categoryId = "career",
                    text = "Would you move abroad for a great career opportunity if it meant leaving aging parents and friends behind?",
                    style = ConversationStyle.DEEP,
                    insight = "Migration brings income, growth, and wider horizons — alongside homesickness, distance, and starting from scratch.",
                    followUp = "What would pull you back home even after success abroad?",
                    perspectives = listOf("Global exposure can transform a family's future.", "Roots, belonging, and family closeness aren't easily replaced.")
                ),
                ConversationQuestion(
                    id = "car_w6", topicId = "career_workplace", categoryId = "career",
                    text = "What's the funniest awkward moment that happened to you during a job interview or work call?",
                    style = ConversationStyle.FUNNY,
                    insight = "Unmuted mics, freezing mid-sentence, wrong names, or answering 'biggest weakness' way too honestly.",
                    followUp = "Did you still get the job?",
                    perspectives = listOf("Humor softens brutal job-hunt pressure.", "Most interviewers remember warmth over robotic polish.")
                ),
                ConversationQuestion(
                    id = "car_w7", topicId = "career_workplace", categoryId = "career",
                    text = "When do you unplug completely from work messages — or are you guilty of answering at 10 PM?",
                    style = ConversationStyle.CASUAL,
                    insight = "Constant availability trains everyone to treat your rest time as optional.",
                    followUp = "What's your ideal work-life balance honestly?",
                    perspectives = listOf("Protecting evenings boosts sharper focus next morning.", "Urgent seasons happen, yet shouldn't become permanent.")
                ),
                ConversationQuestion(
                    id = "car_w8", topicId = "career_workplace", categoryId = "career",
                    text = "Would you take a calm job you enjoy for decent pay, or a brutal stressful role for double the money?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Your answer often shifts sharply between your twenties, thirties, and raising a family.",
                    followUp = "What's the lowest price you'd accept for giving up your peace of mind?",
                    perspectives = listOf("High pay briefly can build real financial runway.", "Peace and health buy back more happiness than extra gadgets.")
                ),
                ConversationQuestion(
                    id = "car_w9", topicId = "career_workplace", categoryId = "career",
                    text = "Have you ever been passed over unfairly for someone connected to the boss?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Favouritism breaks morale faster than almost any bad policy.",
                    followUp = "How do you keep your drive intact without growing cynical?",
                    perspectives = listOf("Building portable skills gives freedom to walk away.", "Fair cultures reward merit visibly.")
                ),
                ConversationQuestion(
                    id = "car_w10", topicId = "career_workplace", categoryId = "career",
                    text = "What does a truly great boss do in the first month that makes people actually want to stay?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Credit publicly, coach privately, keep promises, and treat juniors like full human beings.",
                    followUp = "Who was the best mentor you've worked under?",
                    perspectives = listOf("People rarely leave great leaders hastily.", "Kind accountability builds loyalty.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_car_1", topicId = "career_workplace", categoryId = "career",
                    title = "The Connected Hire",
                    story = "You spend two years exceeding targets and apply for a supervisor opening. The role goes to the director's nephew who started four months ago — and you're asked to train him.",
                    questions = listOf(
                        "Should you train him professionally while quietly job-hunting?",
                        "Would refusing hurt your reputation more than staying?",
                        "How do you handle favouritism without losing integrity?"
                    ),
                    perspectives = listOf(
                        "Staying dignified preserves references while planning an exit.",
                        "Honest feedback calmly matters — yet safety comes first."
                    ),
                    stanceOptionA = "Train politely & apply elsewhere",
                    stanceOptionB = "Request honest feedback & raise concern"
                ),
                ConversationScenario(
                    id = "scen_car_2", topicId = "career_workplace", categoryId = "career",
                    title = "The Move Abroad Offer",
                    story = "A married person gets a life-changing job offer overseas. Their spouse loves their career locally, has aging parents nearby, and isn't sure about starting over.",
                    questions = listOf(
                        "Should a couple follow the higher career opportunity?",
                        "Can living in different countries briefly actually work?",
                        "What compromises protect both dreams?"
                    ),
                    perspectives = listOf(
                        "Supporting a big break can elevate the whole family.",
                        "One spouse feeling isolated abroad can strain marriage deeply."
                    ),
                    stanceOptionA = "Move together on a clear timeline",
                    stanceOptionB = "Stay local & keep searching"
                ),
                ConversationScenario(
                    id = "scen_car_3", topicId = "career_workplace", categoryId = "career",
                    title = "The Workplace Credit Thief",
                    story = "During an executive review, a colleague presents your research idea as their own without mentioning your name — and everyone praises them loudly.",
                    questions = listOf(
                        "Do you speak up right in the meeting or privately afterward?",
                        "Why does staying quiet often repeat the pattern?",
                        "How do you protect your work without sounding petty?"
                    ),
                    perspectives = listOf(
                        "Sharing calm ownership builds credibility quickly.",
                        "Documenting progress in shared channels deters credit theft."
                    ),
                    stanceOptionA = "Clarify calmly right in the room",
                    stanceOptionB = "Address privately + copy boss on updates"
                )
            )
        ),
        ConversationTopic(
            id = "career_business",
            categoryId = "career",
            title = "Starting Businesses, Side Hustles & Failure",
            description = "Entrepreneurship realities, partnering with friends or spouses, starting over after failure, and burnout.",
            keywords = listOf("business", "side hustle", "entrepreneurship", "partnership", "failure", "risk", "startup"),
            questions = listOf(
                ConversationQuestion(
                    id = "car_b1", topicId = "career_business", categoryId = "career",
                    text = "Is starting a business with a close friend or romantic partner brilliant or dangerous?",
                    style = ConversationStyle.CONTROVERSIAL,
                    insight = "Trust accelerates early days; unwritten roles, profit splits, and disagreements ruin both the business and the bond.",
                    followUp = "Would you still write a formal contract with someone you love?",
                    perspectives = listOf("Shared vision creates unstoppable teams.", "Clear agreements protect the friendship if money shifts.")
                ),
                ConversationQuestion(
                    id = "car_b2", topicId = "career_business", categoryId = "career",
                    text = "What's the biggest lie social media sells about quitting your 9-to-5 for entrepreneurship?",
                    style = ConversationStyle.DIRECT,
                    insight = "Trading one boss for twenty demanding clients, unpredictable cashflow, and midnight stress isn't instant freedom.",
                    followUp = "Is a steady salary secretly underrated today?",
                    perspectives = listOf("Keeping a job while testing a side hustle lowers risk.", "Entrepreneurship rewards grit far more than glamour.")
                ),
                ConversationQuestion(
                    id = "car_b3", topicId = "career_business", categoryId = "career",
                    text = "Have you ever tried a side hustle that flopped miserably — and what did it teach you?",
                    style = ConversationStyle.PERSONAL,
                    insight = "Small early failures are affordable tuition compared to risking life savings later.",
                    followUp = "What would you never repeat again?",
                    perspectives = listOf("Failing fast builds business instincts.", "Ego hides lessons; humility turns them into profit.")
                ),
                ConversationQuestion(
                    id = "car_b4", topicId = "career_business", categoryId = "career",
                    text = "Should friends always pay full price at your small business — or expect a 'friend discount'?",
                    style = ConversationStyle.CASUAL,
                    insight = "True supporters love seeing your business profit; demanding discounts squeezes tiny margins.",
                    followUp = "How do you politely remind someone to pay without awkwardness?",
                    perspectives = listOf("Real friends pay full price and refer others.", "Occasional gifts should be the owner's choice, never expected.")
                ),
                ConversationQuestion(
                    id = "car_b5", topicId = "career_business", categoryId = "career",
                    text = "Why do people hide business failures out of shame instead of sharing honest warnings?",
                    style = ConversationStyle.DEEP,
                    insight = "Everyone celebrates grand openings online; almost nobody posts the rent arrears or bad supplier lesson.",
                    followUp = "What honest mistake would save someone else money?",
                    perspectives = listOf("Open conversations strengthen local business communities.", "Starting over takes real courage.")
                ),
                ConversationQuestion(
                    id = "car_b6", topicId = "career_business", categoryId = "career",
                    text = "If we launched a tiny weekend business together tomorrow with modest cash, what would we sell?",
                    style = ConversationStyle.HYPOTHETICAL,
                    insight = "Pairing complementary strengths — one organized, one creative — makes ideas surprisingly fun.",
                    followUp = "Who would handle customers and who would guard the cashbook?",
                    perspectives = listOf("Small tests reveal real demand cheaply.", "Fun experiments build teamwork.")
                ),
                ConversationQuestion(
                    id = "car_b7", topicId = "career_business", categoryId = "career",
                    text = "What's the funniest unrealistic business pitch a friend ever tried to convince you to fund?",
                    style = ConversationStyle.FUNNY,
                    insight = "'Bro, trust me, we just need five people to recruit five people' wins the trophy every year.",
                    followUp = "Did you let them down gently or laugh straight away?",
                    perspectives = listOf("If returns sound guaranteed, caution is free.", "Good humor diffuses pushy pitches.")
                ),
                ConversationQuestion(
                    id = "car_b8", topicId = "career_business", categoryId = "career",
                    text = "When is it smarter to shut down a struggling business and cut losses instead of pushing harder?",
                    style = ConversationStyle.SERIOUS,
                    insight = "Knowing when a problem is timing versus a broken model saves years of debt.",
                    followUp = "What metric tells you to pivot?",
                    perspectives = listOf("Grit builds success, yet stubbornness deepens debt.", "Resting and trying smarter beats sinking everything.")
                ),
                ConversationQuestion(
                    id = "car_b9", topicId = "career_business", categoryId = "career",
                    text = "How does building something side-by-side with a supportive partner feel different from doing it alone?",
                    style = ConversationStyle.ROMANTIC,
                    insight = "Having someone who brings calm dinner during late inventory nights turns hustle into shared legacy.",
                    followUp = "How do you appreciate someone who believes in you before proof shows up?",
                    perspectives = listOf("Shared sacrifice bonds partners deeply.", "Keeping business talk out of every date preserves romance.")
                ),
                ConversationQuestion(
                    id = "car_b10", topicId = "career_business", categoryId = "career",
                    text = "Do you think hustle culture is helping young people thrive or burning them out quietly?",
                    style = ConversationStyle.DEEP,
                    insight = "Working hard builds options; treating rest as laziness breaks health and relationships.",
                    followUp = "What does genuine rest look like for you?",
                    perspectives = listOf("Ambition matters in tough economies.", "Sustainable pacing wins the long marathon.")
                )
            ),
            scenarios = listOf(
                ConversationScenario(
                    id = "scen_car_b1", topicId = "career_business", categoryId = "career",
                    title = "The Informal Partnership",
                    story = "Two best friends put equal cash into a small shop on a handshake with no contract. One works daily while the other barely shows up — yet expects half the profit.",
                    questions = listOf(
                        "Should profit follow initial cash, daily sweat, or both?",
                        "How can they renegotiate fairly without wrecking the friendship?",
                        "Why do handshakes fail under money pressure?"
                    ),
                    perspectives = listOf(
                        "Labor and capital are both real contributions needing written splits.",
                        "Honest renegotiation saves both business and bond."
                    ),
                    stanceOptionA = "Rewrite split based on effort",
                    stanceOptionB = "Buy one partner out cleanly"
                ),
                ConversationScenario(
                    id = "scen_car_b2", topicId = "career_business", categoryId = "career",
                    title = "The Friend Discount",
                    story = "A cousin runs a growing catering business. Whenever family hosts events, relatives expect huge discounts or delayed payments that leave her unable to restock.",
                    questions = listOf(
                        "Why do families sometimes support strangers better than relatives?",
                        "How should she state clear pricing respectfully?",
                        "Is charging family full price fair?"
                    ),
                    perspectives = listOf(
                        "Small businesses survive on cashflow, not favors.",
                        "Clear upfront invoices keep everyone friendly."
                    ),
                    stanceOptionA = "Charge full price & deposit",
                    stanceOptionB = "Offer one small capped perk"
                ),
                ConversationScenario(
                    id = "scen_car_b3", topicId = "career_business", categoryId = "career",
                    title = "All Savings Into One Idea",
                    story = "A spouse wants to empty the family's entire emergency savings to start an untested venture right after watching inspiring videos online, promising it will double fast.",
                    questions = listOf(
                        "Should spouses have veto power over family emergency funds?",
                        "How do you test a big dream safely on a small budget first?",
                        "What separates bold courage from reckless gambling?"
                    ),
                    perspectives = listOf(
                        "Emergency savings exist to protect a family during storms.",
                        "Testing small proves demand before risking security."
                    ),
                    stanceOptionA = "Keep emergency fund untouched",
                    stanceOptionB = "Allow a small capped test budget"
                )
            )
        )
    )
)
