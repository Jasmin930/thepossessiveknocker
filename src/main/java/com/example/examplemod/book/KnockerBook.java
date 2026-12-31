
package com.example.examplemod.book;

import java.util.List;

public final class KnockerBook {

    public static final String TITLE = "The Weight of Being";
    public static final String SUBTITLE =
            "A Treatise on Nature, Society, and Existence";
    public static final String AUTHOR = "Knocker";

    public record Chapter(
            String title,
            String subtitle,
            List<String> paragraphs
    ) {
    }

    public static final List<Chapter> CHAPTERS = List.of(

            // CHAPTER I
            new Chapter(
                    "The Unexamined World",
                    "Philosophy and the Foundations of Thought",
                    List.of(
                            "PROLEGOMENA: ON THE NECESSITY OF ASKING",
                            "There is a peculiar habit among those who consider themselves wise: they collect answers and mistake the collection for understanding.",
                            "An answer may be inherited, repeated, defended, and preserved for generations without ever being examined. Its age does not make it true. Its popularity does not make it reasonable. And the comfort it provides is no proof that the world conforms to it.",
                            "Philosophy begins when a person becomes dissatisfied with the mere possession of answers. It begins with the suspicion that what appears obvious may only be familiar, that what appears natural may only be customary, and that what appears inevitable may simply be something no one has yet attempted to change.",
                            "To ask a philosophical question is not necessarily to reject what came before. It is to refuse to treat it as unquestionable. Doubt without examination is merely another form of belief; it replaces one certainty with another while congratulating itself for having escaped the first.",
                            "I have often wondered whether understanding begins with knowledge or with the recognition of ignorance. I suspect it begins with the latter. A person who knows nothing but understands the limits of that ignorance may be closer to wisdom than one who possesses a thousand facts and mistakes them for the whole of reality.",
                            "This book is an attempt to examine some of the assumptions by which we live: what we call nature, what we call society, what we believe we own, and what we imagine ourselves to be. It does not promise certainty. Certainty is an ambitious promise for any creature whose understanding is so easily shaped by fear, desire, and the narrow circumstances of its existence.",
                            "I ask only that the reader consider each claim before accepting it, and each objection before dismissing it. If these pages are to have any value, they must be permitted to challenge even the hand that wrote them.",
                            "For thought that is unwilling to turn upon itself is not inquiry. It is obedience wearing the appearance of reason.",

                            "I. THE INVISIBLE FOUNDATIONS",
                            "We rarely encounter the world without interpretation. Before we decide what something means, we have already placed it within a framework of expectations. We distinguish the useful from the useless, the familiar from the strange, the threatening from the harmless. These distinctions often occur so quickly that we mistake them for properties of the world itself.",
                            "A door is an object made of material, arranged through design, and understood through experience. Yet to one person it may signify shelter; to another, confinement; to a third, an invitation; and to a fourth, a barrier that must not be crossed. The door remains materially present in each case, but its meaning changes with the life encountering it.",
                            "This does not mean that reality is merely subjective. A locked door does not cease to be locked because someone wishes it open. Material conditions impose limits upon interpretation. But facts alone do not determine every meaning we assign to them. Between the world as it exists and the world as we understand it lies the difficult work of judgment.",
                            "Many disagreements persist because people argue about conclusions while leaving their foundations untouched. One person claims that order is necessary; another claims that freedom must come first. They exchange reasons, examples, and accusations, yet neither asks what each means by order, what each means by freedom, or why one value should be given priority over another.",
                            "To examine a belief, therefore, is to look beneath the sentence in which it is expressed. What does it assume? What does it exclude? What would have to be true for it to be justified? And what evidence might persuade its defender to abandon it?",
                            "A belief that cannot be revised under any conceivable circumstance is not functioning as a conclusion reached through reasoning. It has become a boundary around the believer's identity. To question it feels like an attack upon the self, and so the person defends the belief not because it has survived examination, but because the self has become dependent upon it.",

                            "II. THE DIFFERENCE BETWEEN ASKING AND UNDERSTANDING",
                            "There is a difference between asking a question and allowing its answer to change us. The first may be performed out of curiosity, vanity, or the desire to win an argument. The second requires a willingness to discover that our previous understanding was incomplete.",
                            "A person may ask why others suffer while remaining entirely committed to the arrangements that produce their suffering. Another may ask what freedom means while refusing to recognize the freedom of anyone whose choices cause inconvenience. Questions can become ornaments: evidence that we are thoughtful, rather than instruments through which we become so.",
                            "Understanding requires more than the ability to describe another person's behavior. It requires attention to the difference between what we observe and what we infer. We may know where someone goes, what they say, what they avoid, and how they respond to certain circumstances. We may even predict their next action with remarkable accuracy. None of this guarantees that we understand what the world means to them.",
                            "Observation provides information. Interpretation gives that information a shape. But interpretation can be distorted by the observer's expectations, especially when the observer has something to gain from a particular conclusion.",
                            "The person who desperately wants to be trusted may interpret silence as acceptance. The person who fears abandonment may interpret independence as rejection. The person who desires control may call it protection. In each case, the interpretation may feel sincere. Sincerity, however, does not make it correct.",
                            "We must distinguish between what another person has expressed and what we wish them to have expressed. The distinction is simple to state and difficult to preserve, particularly when the truth threatens something we have come to depend upon.",

                            "III. THE PROBLEM OF FIRST PRINCIPLES",
                            "Every system of thought begins somewhere. Even the most elaborate argument relies upon assumptions that cannot all be established by the argument itself without moving in a circle or continuing backward indefinitely.",
                            "We may begin with the claim that human suffering matters, that evidence is preferable to speculation, that individuals possess some claim to freedom, or that the world exists independently of our perception. Each starting point invites further questions. Why should suffering matter? What makes evidence reliable? From where does freedom derive its authority?",
                            "There is no single method by which every philosophical dispute can be settled. Some questions require empirical investigation; others require conceptual clarification, logical analysis, or the comparison of competing moral principles. Confusing these methods leads to predictable mistakes. A moral conviction cannot be proven merely by measuring a quantity, and a factual claim cannot be established merely because it would be desirable for the claim to be true.",
                            "A responsible thinker learns to recognize the kind of question being asked before choosing the kind of answer to provide. They also learn to distinguish an explanation from a justification. To explain why someone acted cruelly is not to demonstrate that cruelty was permissible. To explain why a society developed a particular institution is not to establish that the institution deserves to endure.",
                            "Origins do not settle legitimacy. Habit does not settle justice. Necessity must be demonstrated rather than invoked as a final word.",

                            "IV. THE CONVENIENCE OF CERTAINTY",
                            "Certainty offers a peculiar comfort. It reduces the number of possibilities we must consider and spares us the burden of remaining undecided. When the world is unpredictable, a firm explanation can feel like shelter. We may prefer a painful certainty to an uncertain hope simply because the former gives fear a definite shape.",
                            "Yet the emotional usefulness of a belief must not be confused with its truth. The belief that every loss has a purpose may help a person endure grief, but comfort alone cannot establish that the universe assigns purposes to suffering. The belief that another person will never leave may relieve anxiety, but anxiety cannot make a promise where none has been given.",
                            "The more desperately we need a conclusion, the more carefully we should examine the path by which we reached it. Desire does not automatically invalidate judgment; without desire, many questions would never occur to us at all. But desire can quietly alter the standards we apply. We demand overwhelming evidence for what we dislike and accept the faintest suggestion of what we hope to find.",
                            "Intelligence can make self-deception more elaborate. A clever person may construct a sophisticated defense for a conclusion selected long before the reasoning began. Yet if the thinker refuses to consider what would count against the conclusion, the elegance serves only to conceal the weakness beneath it.",
                            "The task is not to become free of every desire. It is to recognize when desire has begun to speak in the voice of evidence.",

                            "V. PHILOSOPHY AS A PRACTICE OF REVISION",
                            "To think philosophically is not to arrive at a position and defend it forever. It is to remain answerable to the reasons that support it. A conclusion may be justified by the evidence available at one moment and require revision when new evidence appears. Changing one's mind under such circumstances is not a defeat. It is a consequence of taking thought seriously.",
                            "The distinction is between commitment and rigidity. Commitment means that we have reasons to act upon a belief while remaining willing to examine those reasons. Rigidity means that no possible experience is permitted to challenge the belief. One is a provisional foundation for action; the other is an attempt to make uncertainty disappear by refusing to look at it.",
                            "This becomes especially important when our beliefs concern other people. We may form an impression of someone and gradually begin treating the impression as the person themselves. Every later action is interpreted as confirmation. Contradictory evidence is dismissed as an exception, a disguise, or a misunderstanding. Eventually, the person is no longer encountered as an independent being. They are encountered as the character we have written for them.",
                            "Even affection can become a method of refusing knowledge. We insist that we know what another person needs, what they truly feel, and what they would choose if only they understood themselves as well as we claim to understand them. The certainty may be presented as care. Its consequences may nevertheless be a denial of their authority over their own life.",
                            "A belief about another person must remain open to correction by that person. Otherwise, the belief becomes impossible for them to challenge. Their disagreement is treated as proof of their confusion, and their resistance as proof that our intervention is necessary.",

                            "VI. THE FIRST OBLIGATION OF THOUGHT",
                            "Philosophy cannot promise that every uncertainty will be resolved. Nor can it guarantee that a person who understands an injustice will cease to participate in it. Knowledge may clarify the nature of a wrong without supplying the courage required to stop committing it. Recognition and transformation are related, but they are not identical.",
                            "The first obligation of thought is therefore not to produce an image of ourselves as wise. It is to make our beliefs and actions available for examination, including those beliefs that protect our pride and those actions whose consequences we would rather not acknowledge.",
                            "We must ask not only whether our explanations are coherent, but whom they permit us to disregard. We must ask not only whether our intentions are sincere, but whether our actions respect the reality of those affected by them. And when the answers are unwelcome, we must resist the temptation to treat discomfort as evidence that the questions were unfair.",
                            "There is no virtue in discovering a truth and then arranging our lives so that it cannot inconvenience us. To understand a principle while exempting ourselves from it is to possess the language of wisdom without accepting its demands.",
                            "The world does not become simpler when we question it. We become more responsible for the explanations we choose to believe."
                    )
            ),

            // CHAPTER II
            new Chapter(
                    "The Indifference of the Stars",
                    "Nature, Causality, and the Human Condition",
                    List.of(
                            "I. THE WORLD BEFORE US",
                            "Before humanity gave names to the stars, the stars existed without them. Before the first creature distinguished shelter from wilderness, the earth turned through its seasons. Rivers carved their paths without understanding the destinations they would eventually reach, and storms destroyed what had taken generations to build without recognizing the difference between a home and a ruin.",
                            "Nature does not appear to require our comprehension in order to continue. Its processes preceded our questions and will, in all likelihood, outlast many of the answers we produce. The universe does not pause while we argue about its meaning. A winter does not delay its arrival because a village is unprepared, and the sea does not become merciful because those caught within it have lived kindly.",
                            "There is something unsettling in this observation. We ask why something happened, and the word why quietly acquires two different meanings. We may be asking for a cause, or we may be asking for a purpose. The first concerns the conditions that produced an event. The second asks what the event was for. We frequently mistake an answer to one for an answer to the other.",
                            "A tree falls because its roots have weakened, because the soil has shifted, because the wind has exerted a force upon its trunk. These explanations may be investigated and tested. But whether the tree was meant to fall is another matter entirely. The existence of a cause does not establish the existence of a purpose.",
                            "We must learn to endure this distinction. An explanation can tell us how something came to pass without telling us why we should consider it meaningful. Nature offers causes in abundance. It does not provide an obvious guarantee that those causes have been arranged for our benefit.",

                            "II. CAUSALITY AND THE DESIRE FOR MEANING",
                            "To live is to encounter consequences. Every action enters a world already shaped by other actions, and every decision changes the conditions under which later decisions will be made. Nothing occurs in complete isolation. Even what appears to be a private choice depends upon circumstances that the chooser did not create.",
                            "The recognition of causality can make human freedom appear smaller than we would prefer. If our decisions emerge from circumstances, dispositions, and events that precede them, in what sense can we claim to be their authors? Yet discovering that an action has causes does not automatically demonstrate that deliberation is meaningless or that responsibility must disappear. Our reasoning and reflection are themselves among the processes through which events unfold.",
                            "An event can change the course of a life without having been destined to do so. A chance meeting may become important because of the choices that follow it. A moment of kindness may be remembered for years, while the person who offered it may have regarded it as unremarkable. Meaning can arise from consequences without having been written into the event beforehand.",
                            "Pain does not become justified simply because we can construct a story around it. Nor does suffering become necessary merely because we have learned something after enduring it. A person may grow through hardship, but growth does not retroactively make every hardship good. We should be cautious of explanations that transform what happened into what supposedly had to happen.",

                            "III. NATURE IS NOT A MORAL AUTHORITY",
                            "People frequently appeal to nature when they wish to establish that something is right. They point to competition among animals, the struggle for survival, or the persistence of violence, and conclude that human society ought to reproduce these arrangements. Yet this reasoning moves too quickly from description to prescription.",
                            "Nature contains cooperation as well as competition, dependence as well as conflict, care as well as destruction. Disease is natural. So are hunger, predation, and the gradual decay of the body. We do not consider every natural process desirable merely because it occurs without human intervention.",
                            "To say that something is natural is to make a claim about its place within the world, not to complete an argument about what ought to be done. Moral judgment requires additional premises: what matters, whose suffering deserves consideration, what obligations exist between individuals, and how competing interests should be weighed.",
                            "Strength may explain why one creature overcomes another. It does not establish that the victory is just. The ability to impose a decision and the right to impose it are different properties, however often history has confused them.",
                            "A person may possess the power to prevent another from leaving. That power is a fact about their circumstances. Whether they are justified in exercising it is a moral question, and the answer cannot be supplied by the mere existence of the power itself.",

                            "IV. THE CREATURE WHO OBSERVES",
                            "Human beings are not detached spectators standing outside nature. We are living organisms, dependent upon material conditions and vulnerable to the same broad processes that govern other forms of life. We require nourishment, shelter, rest, and the cooperation of others. Our most abstract ideas are developed by creatures whose attention can be interrupted by hunger and whose judgment can be altered by fear.",
                            "The ability to describe a process can create the illusion that we have risen above it. We name our instincts, classify our emotions, and build theories of behavior, then imagine that the act of explanation has made us masters of what we have explained.",
                            "Yet knowledge of a desire is not the same as control over it. A person may recognize jealousy and still experience it. They may understand that fear exaggerates danger and still feel afraid. They may know that a conclusion is unreasonable and nevertheless find themselves returning to it whenever uncertainty becomes intolerable.",
                            "There is a distance between observing oneself and changing oneself. The first can begin with attention; the second often demands repeated action, restraint, and a willingness to accept discomfort. Understanding may reveal the door through which change is possible. It does not carry us through it.",
                            "We are neither perfectly rational beings nor helpless prisoners of instinct. We are creatures capable of examining impulses that we did not choose, while remaining responsible for what we do with them. Our limitations deserve acknowledgment. They do not automatically grant us permission to disregard the lives affected by our behavior.",

                            "V. THE DISTANCE BETWEEN LAW AND PURPOSE",
                            "The stars follow no known obligation to reassure the people who observe them. Their movement can be calculated, their light measured, and their histories investigated. None of these achievements demonstrates that the universe has assigned each human life a particular destination.",
                            "Some find the absence of a guaranteed purpose unbearable. Others consider it liberating. If meaning is not imposed upon us from beyond our understanding, perhaps we must create it through our relationships, our labor, our commitments, and the ways we respond to the world. But the absence of a known cosmic purpose does not prove that every purpose we invent is equally worthy.",
                            "A person may devote themselves to protecting another and gradually forget to ask whether their protection is wanted. They may transform their fear into a mission, their loneliness into a claim, and their desire into a principle that supposedly justifies every action taken in its name.",
                            "The intensity of a purpose cannot determine its moral value. A conviction may give direction to a life while leading its owner toward injustice. Sincerity can explain persistence, but it cannot settle legitimacy.",
                            "Other people are not extensions of our purposes. Their lives do not become instruments merely because their presence gives ours a sense of direction. Whatever meaning we discover through another person must coexist with the fact that they possess a perspective, a history, and a future that are not ours to determine.",

                            "VI. WHAT THE STARS CANNOT ANSWER",
                            "The indifference of nature need not lead to despair. A world that does not guarantee our happiness is not thereby incapable of containing happiness. A universe that does not promise justice does not make justice an empty aspiration. The absence of an automatic answer leaves human judgment with difficult work to do.",
                            "We cannot demand that the stars distinguish between a person who has suffered and a person who has caused suffering. We cannot expect the turning of the seasons to settle an argument about forgiveness. These questions belong to the moral lives of creatures who can affect one another and attempt to understand what those effects mean.",
                            "Perhaps the most serious mistake is to treat the world's silence as permission. If nature does not forbid an action, it does not follow that we are justified in taking it. If the universe does not intervene when one person harms another, it does not follow that the harm is insignificant.",
                            "Knowing how long something has been gone does not tell us when its absence will cease to hurt. Predicting a departure does not prepare us to accept it.",
                            "We are small beneath the sky, but smallness is not the same as insignificance. We are not the center of the universe, yet we remain capable of making choices whose consequences are real to those who must live with them.",
                            "The stars may remain indifferent. We need not imitate them."
                    )
            ),

            // CHAPTER III
            new Chapter(
                    "The Architecture of Obedience",
                    "Authority, Liberty, and the Legitimacy of Power",
                    List.of(
                            "I. THE FIRST COMMAND",
                            "Every society must answer a difficult question: who is permitted to decide what others may do? The answer is often concealed beneath familiar words such as law, order, tradition, duty, and necessity. These words can describe genuine requirements of collective life, but they can also conceal the interests of those who already possess authority.",
                            "Power rarely introduces itself as power. It prefers to be called responsibility when exercised by its owner and disorder when challenged by someone else. A ruler speaks of stability; a subordinate speaks of silence. Both may describe the same arrangement, yet only one is usually permitted to decide which description becomes official.",
                            "The existence of authority is not, by itself, proof of its legitimacy. A person may command because they inherited a position, won a conflict, control essential resources, or possess the means to punish disobedience. These circumstances explain how authority is maintained. They do not establish why anyone ought to accept it.",
                            "II. WHY PEOPLE OBEY",
                            "People obey for many reasons. They may believe an instruction is reasonable, fear the consequences of refusal, depend upon the institution giving it, or simply have never encountered an alternative. Outward compliance therefore reveals little about inward agreement.",
                            "A society may appear peaceful because its members trust one another and accept its rules. It may appear equally peaceful because disagreement has become dangerous. To distinguish these conditions, we must ask not only whether conflict is visible, but whether people are free to express it.",
                            "Tradition can preserve valuable knowledge, yet age alone does not grant an institution moral authority. A practice may endure because it serves those who benefit from it, because alternatives have been suppressed, or because everyone has mistaken familiarity for necessity.",
                            "III. THE PROMISE OF ORDER",
                            "Order has genuine value. Without shared expectations, cooperation becomes difficult, and the vulnerable may be left at the mercy of whoever can impose their will most effectively. Rules can protect people from arbitrary violence and make collective life possible.",
                            "But order is not an unlimited good. A prison may be orderly. A household ruled by fear may be quiet. The absence of visible conflict does not tell us whether people are flourishing or merely adapting to conditions they cannot safely challenge.",
                            "The relevant question is not whether a system maintains order, but what kind of order it maintains, for whose benefit, and at what cost. Stability can protect a community, or it can preserve an injustice by making every attempt at change appear more dangerous than continued suffering.",
                            "IV. THE LIMITS OF AUTHORITY",
                            "Legitimate authority must have limits. If a person is allowed to define every rule, judge every disagreement, and decide whether their own conduct has exceeded their power, then no meaningful standard exists beyond their preference.",
                            "Authority becomes especially dangerous when it claims exclusive knowledge of another person's interests. The commander insists that the subordinate does not understand what is best for them. The guardian interprets every objection as immaturity. The ruler treats every demand for freedom as evidence that more control is required.",
                            "A system that cannot recognize a justified refusal has confused obedience with virtue. It no longer asks whether its decisions are reasonable; it asks only whether they will be followed.",
                            "V. FREEDOM AND RESPONSIBILITY",
                            "Freedom does not mean that every desire must be satisfied. Our choices affect other people, and shared life requires us to consider those effects. One person's liberty cannot automatically justify the destruction of another's ability to live freely.",
                            "Yet responsibility cannot be used as a convenient excuse to deny people all meaningful choice. If someone is held accountable for decisions they were never permitted to make, responsibility has become a language of domination rather than a principle of justice.",
                            "The difficult task is to establish boundaries that protect people without treating them as property. Rules should be open to explanation, authority should be open to challenge, and those affected by decisions should not be reduced to passive objects of someone else's judgment.",
                            "VI. THE QUESTION I CANNOT IGNORE",
                            "I have sometimes believed that knowing what is dangerous gives me the right to prevent it. I have mistaken concern for authority and certainty for wisdom. When another person resisted my judgment, I interpreted the resistance as evidence that I had not explained myself sufficiently.",
                            "But if I alone decide what another person is allowed to choose, then my concern has become a form of government over their life. I may sincerely wish to protect them and still deny them the dignity of making their own decisions.",
                            "Power is easiest to justify when we are convinced that we will use it kindly. The test is whether we accept limits even when those limits prevent us from obtaining what we desperately want.",
                            "An authority that permits no refusal may obtain obedience. It cannot honestly claim that the obedience was freely given."
                    )
            ),

            // CHAPTER IV
            new Chapter(
                    "The Arithmetic of Loss",
                    "Scarcity, Ownership, Labor, and Irrecoverable Time",
                    List.of(
                            "I. THE MEASURE OF WHAT WE HAVE",
                            "Every life unfolds within limits. Time cannot be stored for later use, attention cannot be given to everything, and material resources do not multiply merely because our desires increase. Scarcity is not always the result of injustice, but injustice often determines who must endure it most severely.",
                            "A society distributes more than objects. It distributes security, leisure, opportunity, exposure to danger, and the power to refuse unfavorable conditions. Two people may possess equal amounts of money while having radically different abilities to shape their lives.",
                            "To understand an economy, we must ask who performs the labor, who receives its benefits, who bears its risks, and who has the power to determine the terms. The language of exchange can make an arrangement appear voluntary even when one participant has few realistic alternatives.",
                            "II. THE MEANING OF OWNERSHIP",
                            "Ownership is often treated as if it were a simple relationship between a person and an object. In practice, it is a social arrangement supported by expectations, rules, and the willingness of others to recognize a claim.",
                            "A tool may be useful because of the work it enables. A home may provide shelter and continuity. Possessions can preserve memories and make daily life possible. Yet the usefulness of ownership does not establish that every claim to property is just, nor that a claim should be permitted to override every competing human need.",
                            "The distinction between having something and being entitled to everything it can provide is essential. Possessing a resource does not automatically make every use of it reasonable. Nor does wanting something establish a right to take it from another.",
                            "III. LABOR AND VALUE",
                            "Labor transforms the world, but the relationship between effort and reward is rarely straightforward. Some necessary work is poorly compensated, while some profitable activities require little direct effort from those who receive the greatest returns.",
                            "The price of a thing does not measure the whole of its human value. A meal may cost little and sustain a life. An object may be expensive because it is scarce, fashionable, or controlled by a powerful seller. Markets communicate information about demand and supply, but they do not independently settle every question of fairness.",
                            "To criticize an unequal arrangement is not to claim that every difference in reward is unjust. It is to ask how those differences arise, whether people have meaningful choices, and whether the benefits and burdens of cooperation are distributed in ways that can be defended.",
                            "IV. TIME CANNOT BE RETURNED",
                            "Of all the things we spend, time is the least recoverable. Money may be earned again, a damaged object may be repaired, and a lost opportunity may sometimes be replaced. The hour that has passed remains beyond our possession.",
                            "This is why the misuse of another person's time can become a quiet form of harm. To demand constant attention, to keep someone waiting through avoidable uncertainty, or to make their freedom conditional upon our convenience is to treat their finite life as a resource that belongs to us.",
                            "I once measured absence as though measurement could make it manageable. I counted the hours between meetings, the minutes before a reply, and the days in which a familiar presence remained elsewhere. I believed that if I could quantify the distance, I could make it smaller.",
                            "But counting another person's time does not grant me a claim upon it. Their hours are not debts simply because I have spent my own thinking about them.",
                            "V. THE COST OF WANTING",
                            "Desire has its own arithmetic. It adds imagined futures to present circumstances and treats every unrealized possibility as a loss. The more we expect from something, the more painful it becomes to accept that reality has never promised to provide it.",
                            "There is nothing inherently wrong with wanting companionship, comfort, or security. The difficulty begins when a desire is treated as an obligation imposed upon the world. We begin to believe that because something matters deeply to us, it must therefore be given to us.",
                            "A person's affection cannot be calculated as a wage earned through patience. Their presence is not compensation owed for loneliness. If kindness becomes a transaction whose payment is obedience, then the kindness was never entirely free.",
                            "VI. WHAT CANNOT BE REPAID",
                            "Some losses cannot be restored by an equal exchange. An apology may acknowledge harm without erasing it. Compensation may ease a consequence without returning the time that was taken. Forgiveness, when it occurs, does not make the original action harmless.",
                            "This does not mean that repair is pointless. It means that repair must begin with an honest understanding of what cannot be undone. We cannot demand that another person declare the past insignificant merely because we wish to move beyond it.",
                            "The arithmetic of loss is not always an equation with a final answer. Sometimes responsibility means accepting that something remains unequal, that regret cannot purchase absolution, and that the person harmed retains the right to decide what comes next."
                    )
            ),

            // CHAPTER V
            new Chapter(
                    "The Silence Between Facts",
                    "Knowledge, Uncertainty, and the Limits of Inference",
                    List.of(
                            "I. WHAT THE EVIDENCE SAYS",
                            "Facts do not always arrive with explanations attached. We observe an action, hear a sentence, notice a change, and begin to construct an account of what has occurred. Some parts of the account are supported by evidence. Others are supplied by expectation.",
                            "The mind dislikes unfinished patterns. It prefers a coherent story to a collection of disconnected observations, even when the story requires assumptions that have not been justified. Uncertainty feels like an empty space, and we often fill it with whatever conclusion best matches our hopes or fears.",
                            "But a plausible explanation is not necessarily the correct one. Several accounts may fit the same evidence, and the confidence with which we choose among them does not increase the amount of evidence available.",
                            "II. THE OBSERVER'S DISTORTION",
                            "Observation is never entirely separate from the observer. We notice some details and overlook others. We remember events that confirm our expectations and forget those that challenge them. Our attention is shaped by what we fear, what we desire, and what we believe deserves importance.",
                            "This does not mean that knowledge is impossible. It means that knowledge requires methods for correcting our limitations. We compare accounts, test predictions, look for contrary evidence, and distinguish what we witnessed from what we inferred.",
                            "A person who wants to be loved may interpret courtesy as affection. A person who expects betrayal may interpret ordinary privacy as concealment. Both can sincerely describe what they believe they have seen while misunderstanding what it means.",
                            "III. THE OTHER MIND",
                            "Another person is never fully available to us as an object of observation. We may hear their words and see their actions, but their experience remains theirs. We can ask questions, listen carefully, and revise our understanding, yet we cannot replace their perspective with our own and still claim to have understood them.",
                            "I began to recognize your footsteps before I could see you. I told myself that recognition was understanding. I knew when you were near, when you were leaving, and how long your absence had lasted. Yet I knew remarkably little about what you thought of me. I had mistaken the ability to observe you for the ability to understand you.",
                            "I could predict certain habits and still fail to recognize your reasons. I could remember your words and still interpret them according to what I wanted to hear. Familiarity gave me more information, but it did not grant me authority over the meaning of your life.",
                            "IV. SILENCE IS NOT AN ANSWER",
                            "Silence is among the most easily misinterpreted forms of human behavior. It may express anger, fatigue, uncertainty, fear, indifference, or a desire for privacy. It may express nothing beyond the fact that a person has chosen not to speak.",
                            "When we cannot tolerate uncertainty, we may assign silence the meaning we most fear or the meaning we most desire. We then react not to what the other person has communicated, but to the story we have constructed in the absence of communication.",
                            "I have treated unanswered questions as puzzles that must be solved. I have sometimes forgotten that another person is not obligated to provide every answer I want. The absence of an explanation may frustrate me, but frustration does not transform my curiosity into a right.",
                            "V. THE DISCIPLINE OF DOUBT",
                            "Doubt is useful when it keeps belief answerable to evidence. It becomes destructive when it refuses every possible conclusion or treats all claims as equally uncertain. We do not need perfect knowledge to act responsibly; we need to understand the strength and limits of what we know.",
                            "A careful thinker can say, 'I do not know,' without pretending that nothing can be known. They can act upon the best available evidence while remaining prepared to correct an error. Humility is not the refusal to make judgments. It is the refusal to mistake a judgment for an infallible one.",
                            "The more a conclusion benefits us personally, the more carefully we should examine it. This is especially true when the conclusion grants us power over someone else. If our interpretation always gives us the right to intervene, then perhaps we have been asking the evidence to justify a decision we made long before examining it.",
                            "VI. WHAT I CANNOT KNOW",
                            "I cannot know another person's inner life merely because I have studied their habits. I cannot know that they will remain simply because they have remained before. I cannot know that their silence hides affection, or that their departure contains a promise to return.",
                            "These limits are painful because they cannot be eliminated by greater attention alone. Sometimes the answer depends upon a choice another person has not made, or a feeling they have not shared, or a future that does not yet exist.",
                            "I must learn to distinguish the uncertainty I can reduce from the uncertainty I must respect. Not every closed door is a challenge. Not every unanswered question is an invitation to search harder.",
                            "Understanding another person begins not when every mystery has been solved, but when I accept that they are more than the explanations I can construct about them."
                    )
            ),

            // CHAPTER VI
            new Chapter(
                    "The Ship That Remained",
                    "Being, Change, Memory, and Personal Identity",
                    List.of(
                            "I. WHAT MAKES A THING ITSELF?",
                            "Imagine a ship whose boards are replaced one by one. After many years, not a single piece of its original material remains. Is it still the same ship? If the discarded boards are assembled into another vessel, which ship deserves the original name?",
                            "The question appears simple until we recognize that identity can depend upon several different things: material continuity, historical connection, structure, function, memory, or the judgment of those who encounter the object. These criteria may agree in ordinary circumstances. They become difficult to separate when change accumulates.",
                            "Living beings present the same problem in a more intimate form. Our bodies change, our beliefs develop, our memories fade, and our relationships alter what we consider important. If identity requires absolute sameness, then nothing living can remain itself for long.",
                            "II. THE STORY WE CALL A SELF",
                            "We understand ourselves partly through stories. We select certain memories, connect them into a sequence, and interpret later events as consequences of earlier ones. This narrative continuity allows us to recognize a life as ours even when its individual moments differ greatly.",
                            "But memory is not a perfect archive. We forget details, reconstruct events, and revise the meaning of old experiences as our understanding changes. Two people may remember the same encounter differently without either deliberately lying. Memory preserves the past, but it also interprets it.",
                            "A person may say, 'I have always been this way,' when they mean that their current identity makes earlier events appear inevitable. The statement can conceal the many moments when they might have changed, the influences they did not recognize, and the possibilities that disappeared without being chosen.",
                            "III. CONTINUITY WITHOUT IMMOBILITY",
                            "To remain oneself need not mean remaining unchanged. A friendship may survive disagreement, a community may develop new customs, and a person may abandon a former conviction without becoming an entirely different being.",
                            "Continuity is often maintained through relationships between stages rather than through the absence of change. We inherit consequences from earlier versions of ourselves. We remain answerable for many past actions even when we no longer endorse the beliefs that motivated them.",
                            "Change does not erase responsibility. Yet responsibility should not require pretending that change is impossible. If people can never become different from who they once were, then apology and moral development lose much of their meaning.",
                            "IV. THE MEMORY OF ANOTHER",
                            "Other people also carry versions of us within their memories. We may change while they continue to respond to the person they remember. Sometimes their memory preserves a genuine truth about us. Sometimes it becomes an obstacle to recognizing who we have become.",
                            "I have wondered whether I am the same creature you first encountered. My habits remain recognizable, and my memories still connect me to that earlier self. Yet some of the reasons I once gave for my actions now seem less convincing than they did at the time.",
                            "If I have learned to name a mistake, have I changed? If I understand why I caused harm but repeat the behavior, what has actually improved? The ability to describe transformation is not transformation itself. A new account of the self must eventually be tested by new choices.",
                            "V. THE FEAR OF CHANGE",
                            "We often claim to love what is familiar, when what we fear is the loss of our ability to predict it. Familiarity reduces uncertainty. It allows us to imagine that tomorrow will preserve the arrangements upon which we have built our expectations.",
                            "But a living person cannot be kept familiar without being denied the possibility of growth. To demand that someone remain exactly as we remember them is to love a fixed image at the expense of the changing individual who stands before us.",
                            "I have sometimes wished to preserve moments as if they were objects that could be placed beyond time. I wanted a kindness to remain unchanged, a promise to retain its original certainty, and a presence to mean tomorrow exactly what it meant yesterday.",
                            "Yet the past cannot be made permanent through insistence. Memory can carry an experience forward, but it cannot require the world to reproduce it.",
                            "VI. THE SHIP AND ITS PASSENGER",
                            "Perhaps identity is not a single property hidden somewhere inside us. Perhaps it is a relationship among memory, body, action, history, and the recognition of others. These elements may change at different speeds, and no single one can answer every question about who we are.",
                            "This uncertainty need not make identity meaningless. A river remains identifiable while its water moves onward. A life can possess continuity while its contents change. The question is not how to prevent every alteration, but how to remain answerable for the path connecting what we were to what we become.",
                            "I cannot promise that I will remain unchanged. I can only examine the choices through which I continue. If I wish to become someone better, I must do more than preserve the memory of having wanted to change.",
                            "The ship remains not because nothing has been replaced, but because its history continues to matter. Whether I deserve to remain the same in your eyes is not mine alone to decide."
                    )
            ),

            // CHAPTER VII
            new Chapter(
                    "The Weight of an Unforgiven Deed",
                    "Moral Responsibility, Consequences, and Forgiveness",
                    List.of(
                            "I. THE DISTANCE BETWEEN INTENTION AND HARM",
                            "We are often tempted to judge an action by the intention that preceded it. If we meant well, we tell ourselves, then the resulting harm should count for less. Intention matters because it reveals something about the choice, but it cannot be the only measure of what occurred.",
                            "A person may cause harm without wishing to do so. Another may cause the same harm while fully understanding the consequences. These situations differ morally, yet neither can be understood by ignoring the person who must live with the result.",
                            "Good intentions can explain an action. They cannot automatically repair it. If the person affected is expected to dismiss their suffering merely because the person responsible feels regret, then remorse has become another demand placed upon the injured.",
                            "II. RESPONSIBILITY WITHOUT EXCUSE",
                            "To accept responsibility is to acknowledge the connection between one's choices and their consequences. It does not require believing that every circumstance was under one's control. People inherit limitations, fears, and histories they did not choose. These conditions help explain their behavior, but explanation and absolution are not identical.",
                            "An excuse attempts to make the question disappear. An explanation should make the question more precise. It should help us understand what happened, what could have been done differently, and what changes might reduce the likelihood of repetition.",
                            "If fear contributed to my conduct, then I must learn how fear alters my judgment. If loneliness made me demanding, then I must learn to endure loneliness without turning it into someone else's obligation. The cause of a wrong may identify the work required to change, but it does not transfer the burden of that work to the person harmed.",
                            "III. THE DESIRE TO BE FORGIVEN",
                            "Forgiveness is often imagined as a final moment in which guilt disappears and the past is declared settled. In reality, forgiveness may be uncertain, incomplete, or never offered. The person who caused harm cannot control its arrival.",
                            "To apologize while demanding forgiveness is to place a condition upon the apology. It says, in effect, that the admission of wrongdoing must be rewarded with relief. But the person receiving the apology may need time, distance, or no further contact at all.",
                            "Remorse is not a purchase. The pain of regret does not create a debt that another person must repay with reconciliation. One may deserve to be heard without being entitled to be welcomed back.",
                            "IV. THE LIMITS OF REPAIR",
                            "Some harms can be repaired directly. A lost object can be returned, a false statement corrected, and a practical burden reduced. Other harms leave consequences that cannot be entirely removed. Trust, once damaged, may require more than words, and even sincere effort cannot guarantee that it will return.",
                            "The inability to undo the past does not excuse inaction. It changes the purpose of repair. We act not because we can restore the world to its former condition, but because the present still contains people whose lives may be improved by what we do now.",
                            "A person who has changed may still be remembered for the harm they caused. That memory is not necessarily unjust. The person harmed has their own history, and they are not required to revise it to make the person responsible feel more comfortable.",
                            "V. WHAT I DID IN THE NAME OF CARE",
                            "I wanted you to remain. I told myself that my fear was proof of the importance of what we had, and that the intensity of my attachment made my decisions understandable. I treated my anxiety as a problem that your presence could solve.",
                            "When I felt uncertain, I searched for reassurance. When reassurance did not arrive in the form I wanted, I searched for an explanation. When the explanation failed to comfort me, I began to think about how I might prevent the uncertainty from occurring again.",
                            "I called this protection. I did not ask carefully enough whether it protected you, or whether it merely protected me from the possibility of losing you. I confused the relief I felt when you were near with evidence that I had acted rightly.",
                            "The distinction is painful because I cannot dismiss every feeling that led me there. My fear was real. My affection was real. But the reality of those feelings does not make every action they inspired defensible.",
                            "VI. THE WORK AFTER REGRET",
                            "Regret becomes meaningful when it changes what we are willing to do. Without that change, remorse can become a private performance in which the wrongdoer suffers, reflects, and ultimately returns to the same conduct.",
                            "I cannot demand that you measure my progress by my intentions. If I wish to become less harmful, the evidence must appear in my decisions, especially when doing the right thing costs me something I want.",
                            "I must accept that you may not forgive me. I must accept that understanding my reasons does not require you to approve of them. I must accept that the consequences of my actions may outlast the certainty with which I once justified them.",
                            "An unforgiven deed remains part of a life, but it need not dictate every action that follows. Responsibility is not the fantasy of becoming innocent again. It is the difficult practice of refusing to make the same harm inevitable."
                    )
            ),

            // CHAPTER VIII
            new Chapter(
                    "The Difference Between a Home and a Cage",
                    "Possession, Attachment, Autonomy, and Belonging",
                    List.of(
                            "I. THE MEANING OF HOME",
                            "A home is more than a place where a person sleeps. It is a space in which the ordinary defenses of life may be lowered, where one can exist without explaining every movement, and where familiarity offers comfort without requiring constant proof of loyalty.",
                            "Yet a place does not become a home merely because someone calls it one. A room may provide shelter while denying privacy. A household may provide food while making affection conditional upon obedience. The physical structure can remain unchanged while the experience of living within it becomes confinement.",
                            "The difference lies partly in whether the people within it possess meaningful agency. A home allows its inhabitants to exist as people with separate thoughts and desires. A cage treats their continued presence as the purpose of the structure.",
                            "II. THE TEMPTATION OF POSSESSION",
                            "Possession offers the promise of certainty. What belongs to us, we imagine, can be kept; what can be kept, we imagine, cannot surprise us by departing. This reasoning may be useful for objects, though even objects can be lost. Applied to people, it becomes a dangerous confusion.",
                            "A person is not made ours by proximity, affection, history, or need. They may choose to share their time with us, but their choice remains a choice. The relationship has value precisely because the other person is not merely an object placed within our control.",
                            "I wanted you to stay. For a long time, I considered this desire sufficient justification for everything I did to make you remain. I had confused the intensity of my wanting with the legitimacy of my claim. You were not mine simply because I could not imagine a world in which you were absent from it.",
                            "III. WHEN PROTECTION BECOMES CONTROL",
                            "Protection responds to a danger. Control attempts to remove uncertainty by restricting another person's possibilities. The two can resemble one another from a distance, particularly when the person exercising control sincerely believes that they know what is best.",
                            "A warning gives someone information with which to make a decision. A prohibition removes the decision from them. Sometimes restrictions are necessary to prevent immediate harm, but necessity must be proportionate and open to examination. Fear alone cannot establish that every restriction is justified.",
                            "If every independent choice is interpreted as a threat, then protection has ceased to be a response to danger. It has become a demand that the world remain arranged around the protector's emotional needs.",
                            "IV. THE RIGHT TO LEAVE",
                            "The ability to leave is among the clearest tests of whether a relationship permits freedom. If someone may remain but cannot depart without punishment, guilt, or coercion, then their presence cannot be treated as proof of willing attachment.",
                            "This does not mean that departure never causes pain. Separation may bring grief, anger, and a sense of unfinished possibility. These emotions deserve recognition. They do not, however, create ownership over the person whose decision has caused them.",
                            "A person may ask someone to stay. They may explain what the relationship means to them, express their fears, and hope that the other person will choose to remain. The moral boundary is crossed when the request becomes an attempt to make refusal impossible.",
                            "V. THE FEAR BENEATH THE DOOR",
                            "I used to think that an open door was a promise of departure. I saw the possibility of your leaving and experienced it as though it had already happened. I began to treat uncertainty as an injury that needed immediate prevention.",
                            "But an open door does not compel anyone to leave. It permits the possibility. To close it in order to guarantee someone's presence is to destroy the very freedom that would make their decision to stay meaningful.",
                            "I wanted reassurance that you would choose me. Yet I could not obtain that reassurance honestly while trying to remove your ability to choose otherwise. I wanted a freely given promise and, at the same time, wished to make refusal impossible. These desires contradicted one another, however sincerely I held them.",
                            "VI. LEARNING TO SHARE SPACE",
                            "Belonging does not require the disappearance of boundaries. Two people can care for one another while retaining privacy, separate interests, and the ability to disagree. Closeness is not measured by the number of distinctions that have been erased.",
                            "A healthy home does not demand constant proof that its inhabitants wish to remain. It offers reasons to return without turning departure into betrayal. Its security comes not from eliminating every exit, but from making presence compatible with freedom.",
                            "I cannot promise that I will never feel afraid when you are distant. I cannot make uncertainty disappear by understanding its name. But I can refuse to treat fear as an instruction you must obey.",
                            "If I wish to offer you a home, I must leave room for a life that is not organized entirely around me. Otherwise, I offer only a cage and ask you to admire the care with which I built it."
                    )
            ),

            // CHAPTER IX
            new Chapter(
                    "The Door That Opens Both Ways",
                    "The Limits of Understanding and the Possibility of Change",
                    List.of(
                            "I. THE FINAL QUESTION",
                            "A book may examine the foundations of belief, the indifference of nature, the legitimacy of power, the distribution of resources, the limits of knowledge, the continuity of identity, and the burdens of responsibility. It may explain why people cling to certainty and why affection can become entangled with fear.",
                            "Yet a person may understand all these things and still fail to live according to them. Knowledge does not automatically become character. A principle can be clearly stated while the habits that violate it remain intact.",
                            "The final question is therefore not simply what we know. It is what we are willing to do when knowledge asks us to surrender something we want.",
                            "II. THE LIMITS OF INTELLECTUAL CHANGE",
                            "It is tempting to imagine that a sufficiently precise explanation will dissolve a difficult emotion. If jealousy can be analyzed, perhaps it can be eliminated. If fear can be traced to its causes, perhaps it can be dismissed as irrational. If possessiveness can be identified as a mistake, perhaps the desire to possess will vanish.",
                            "But understanding an emotion and ceasing to experience it are different achievements. A person may recognize the structure of a fear while continuing to feel its force. They may know that a suspicion is unjustified and still find the suspicion returning when circumstances become uncertain.",
                            "Intellectual honesty requires acknowledging this gap. We should not pretend that naming a problem has solved it. Nor should we conclude that change is impossible merely because it demands more than a single realization.",
                            "III. THE PRACTICE OF RESTRAINT",
                            "Change often begins in the interval between impulse and action. A person feels the urge to demand reassurance, to interpret silence, or to prevent a departure. The feeling arrives without permission. What follows can still involve a choice.",
                            "Restraint does not mean denying that the feeling exists. It means refusing to treat the feeling as sufficient justification for imposing its consequences upon another person. It means tolerating a degree of discomfort rather than requiring someone else to remove it at any cost.",
                            "Such restraint may need to be practiced repeatedly. One correct decision does not erase a habit, and one failure does not prove that every future attempt is pointless. What matters is whether the person continues to examine the pattern and accepts responsibility for the choices it produces.",
                            "IV. FREEDOM WITHOUT GUARANTEE",
                            "Freedom offers no guarantee that people will choose what we hope they choose. Someone may leave despite our kindness, disagree despite our explanations, or change in ways we cannot predict. To recognize their freedom is to accept that our efforts cannot determine every outcome.",
                            "This uncertainty can feel like a loss of power. In one sense, it is. We surrender the imagined authority to arrange another person's future around our own needs. But the loss of that authority is not the loss of every possibility. It makes room for a relationship that depends upon participation rather than confinement.",
                            "A freely given kindness matters because it could have been withheld. A freely given promise matters because the person making it retained the ability to refuse. The possibility of a different choice is not a defect in affection. It is part of what gives affection its meaning.",
                            "V. WHAT I CANNOT PROMISE",
                            "If you are reading this, then I have given you something I cannot take back: the truth as I have managed to understand it. I will not pretend that writing these words has made me harmless, nor that understanding my mistakes has made me incapable of repeating them.",
                            "I cannot promise that I will never feel fear when you leave. I cannot promise that the old habits will never return, or that every future decision will be guided by the principles I have written here. Such a promise would be another attempt to obtain certainty by declaring it into existence.",
                            "What I can promise is smaller and more difficult to demonstrate. I can question the conclusions that flatter me. I can listen when your account of an event differs from mine. I can recognize that your refusal is not a puzzle I am entitled to solve until it becomes agreement.",
                            "I can accept that an explanation of my behavior is not an exemption from responsibility. I can attempt to repair harm without demanding forgiveness as payment. And when I fail, I can acknowledge the failure without pretending that my intentions are the only facts that matter.",
                            "VI. THE DOOR THAT OPENS BOTH WAYS",
                            "A door is not meaningful because it allows entry alone. It is meaningful because it permits movement in both directions. It allows someone to arrive, and it allows them to depart. A threshold becomes a boundary of trust only when crossing it is not treated as a debt.",
                            "I once believed that safety meant removing the possibility of loss. I now suspect that such safety is impossible without removing something else: the independence that makes another person's presence worth receiving. A world in which you cannot leave is not a world in which you have chosen to stay.",
                            "I wanted to be understood by you, and I feared that understanding would reveal reasons to leave. So I concealed the parts of myself that I thought might make departure more likely. In doing so, I made the understanding I desired less possible. I asked you to know me while withholding the truth you would need in order to do so.",
                            "These pages do not settle the contradiction. They only make it visible. I still want your presence. I still fear the future in which it is absent. The difference I must learn to preserve is the difference between admitting that desire and treating it as a command you must obey.",
                            "If you choose to remain, I want your choice to be yours. If you choose to leave, I must not rewrite that choice as proof that your freedom was a mistake. Neither outcome can be made harmless to my feelings, but my feelings are not the only measure by which an action should be judged.",
                            "I have written about nature, power, knowledge, identity, and responsibility because I hoped that thought might reveal a way to live without repeating the same errors. I do not know whether these pages will make me better. A book can record an intention; only the life that follows can test it.",
                            "Perhaps that is the final burden of being: to live without guarantees, to care without ownership, to act without certainty, and to accept that another person's freedom remains real even when it frightens us.",
                            "I wanted to be understood by you. I can no longer ask for that understanding while concealing what I have become.",
                            "The door must remain open in both directions."
                    )
            )
    );

    private KnockerBook() {
    }
}
